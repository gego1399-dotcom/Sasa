package og;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import androidx.room.H;
import f4.C3271a;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicBoolean;
import kg.C4044d;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.k;
import mg.InterfaceC4255b;
import qg.C4663a;

/* renamed from: og.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class HandlerThreadC4522d extends HandlerThread implements InterfaceC4519a, Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final C4044d f53508a;

    /* renamed from: b, reason: collision with root package name */
    public final k f53509b;

    /* renamed from: c, reason: collision with root package name */
    public final MediaFormat f53510c;

    /* renamed from: d, reason: collision with root package name */
    public final C3271a f53511d;

    /* renamed from: e, reason: collision with root package name */
    public final String f53512e;

    /* renamed from: f, reason: collision with root package name */
    public Handler f53513f;

    /* renamed from: g, reason: collision with root package name */
    public MediaCodec f53514g;

    /* renamed from: h, reason: collision with root package name */
    public InterfaceC4255b f53515h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f53516i;

    /* renamed from: j, reason: collision with root package name */
    public float f53517j;

    /* renamed from: k, reason: collision with root package name */
    public long f53518k;

    /* renamed from: l, reason: collision with root package name */
    public int f53519l;
    public int m;
    public Semaphore n;

    /* renamed from: o, reason: collision with root package name */
    public final AtomicBoolean f53520o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerThreadC4522d(C4044d c4044d, k kVar, MediaFormat mediaFormat, C3271a c3271a, String str) {
        super("MediaCodecEncoder Thread");
        Intrinsics.d(mediaFormat, "mediaFormat");
        this.f53508a = c4044d;
        this.f53509b = kVar;
        this.f53510c = mediaFormat;
        this.f53511d = c3271a;
        this.f53512e = str;
        this.f53516i = new LinkedList();
        this.f53519l = -1;
        this.f53520o = new AtomicBoolean(false);
    }

    @Override // og.InterfaceC4519a
    public final void a() {
        Message obtainMessage;
        AtomicBoolean atomicBoolean = this.f53520o;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        Semaphore semaphore = new Semaphore(0);
        Handler handler = this.f53513f;
        if (handler != null && (obtainMessage = handler.obtainMessage(H.MAX_BIND_PARAMETER_CNT, semaphore)) != null) {
            obtainMessage.sendToTarget();
        }
        try {
            semaphore.acquire();
        } finally {
            quitSafely();
        }
    }

    @Override // og.InterfaceC4519a
    public final void b(byte[] bArr) {
        Message obtainMessage;
        if (this.f53520o.get()) {
            return;
        }
        C4521c c4521c = new C4521c();
        c4521c.f53506a = bArr;
        Handler handler = this.f53513f;
        if (handler == null || (obtainMessage = handler.obtainMessage(101, c4521c)) == null) {
            return;
        }
        obtainMessage.sendToTarget();
    }

    @Override // og.InterfaceC4519a
    public final void c() {
        start();
        Handler handler = new Handler(getLooper(), this);
        this.f53513f = handler;
        Message obtainMessage = handler.obtainMessage(100);
        if (obtainMessage != null) {
            obtainMessage.sendToTarget();
        }
    }

    public final void d(Exception ex) {
        this.f53520o.set(true);
        f();
        C3271a c3271a = this.f53511d;
        c3271a.getClass();
        Intrinsics.d(ex, "ex");
        ((C4663a) c3271a.f44542c).h(ex);
    }

    public final void e() {
        LinkedList linkedList = this.f53516i;
        MediaCodec mediaCodec = this.f53514g;
        if (mediaCodec == null) {
            return;
        }
        try {
            C4521c c4521c = (C4521c) linkedList.peekFirst();
            if (c4521c == null) {
                if (this.n != null) {
                    mediaCodec.queueInputBuffer(this.f53519l, 0, 0, (long) (this.f53518k / this.f53517j), 4);
                    this.f53519l = -1;
                    return;
                }
                return;
            }
            ByteBuffer inputBuffer = mediaCodec.getInputBuffer(this.f53519l);
            Intrinsics.checkNotNull(inputBuffer);
            int min = (int) Math.min(inputBuffer.capacity(), c4521c.f53506a.length - c4521c.f53507b);
            long j10 = (long) (this.f53518k / this.f53517j);
            inputBuffer.put(c4521c.f53506a, c4521c.f53507b, min);
            mediaCodec.queueInputBuffer(this.f53519l, 0, min, j10, 0);
            this.f53518k += min;
            int i10 = c4521c.f53507b + min;
            c4521c.f53507b = i10;
            if (i10 >= c4521c.f53506a.length) {
                linkedList.pop();
            }
            this.f53519l = -1;
        } catch (Exception e10) {
            d(e10);
        }
    }

    public final void f() {
        MediaCodec mediaCodec = this.f53514g;
        if (mediaCodec != null) {
            mediaCodec.stop();
        }
        MediaCodec mediaCodec2 = this.f53514g;
        if (mediaCodec2 != null) {
            mediaCodec2.release();
        }
        this.f53514g = null;
        InterfaceC4255b interfaceC4255b = this.f53515h;
        if (interfaceC4255b != null) {
            interfaceC4255b.stop();
        }
        InterfaceC4255b interfaceC4255b2 = this.f53515h;
        if (interfaceC4255b2 != null) {
            interfaceC4255b2.release();
        }
        this.f53515h = null;
        Semaphore semaphore = this.n;
        if (semaphore != null) {
            semaphore.release();
        }
        this.n = null;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message msg) {
        Intrinsics.d(msg, "msg");
        int i10 = msg.what;
        if (i10 == 100) {
            this.f53517j = 16.0f;
            MediaFormat mediaFormat = this.f53510c;
            float integer = 16.0f * mediaFormat.getInteger("sample-rate");
            this.f53517j = integer;
            this.f53517j = ((integer * mediaFormat.getInteger("channel-count")) * 1.0E-6f) / 8.0f;
            try {
                MediaCodec createByCodecName = MediaCodec.createByCodecName(this.f53512e);
                this.f53514g = createByCodecName;
                if (createByCodecName != null) {
                    createByCodecName.setCallback(new C4520b(this), new Handler(getLooper()));
                }
                MediaCodec mediaCodec = this.f53514g;
                if (mediaCodec != null) {
                    mediaCodec.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 1);
                }
                MediaCodec mediaCodec2 = this.f53514g;
                if (mediaCodec2 != null) {
                    mediaCodec2.start();
                }
                try {
                    this.f53515h = this.f53509b.B(this.f53508a.f50684a);
                } catch (Exception e10) {
                    d(e10);
                }
            } catch (Exception e11) {
                MediaCodec mediaCodec3 = this.f53514g;
                if (mediaCodec3 != null) {
                    mediaCodec3.release();
                }
                this.f53514g = null;
                d(e11);
            }
        } else if (i10 == 999) {
            Object obj = msg.obj;
            Intrinsics.b(obj, "null cannot be cast to non-null type java.util.concurrent.Semaphore");
            this.n = (Semaphore) obj;
            if (this.f53519l >= 0) {
                e();
                return true;
            }
        } else if (i10 == 101 && !this.f53520o.get()) {
            Object obj2 = msg.obj;
            Intrinsics.b(obj2, "null cannot be cast to non-null type com.llfbandit.record.record.encoder.MediaCodecEncoder.Sample");
            this.f53516i.add((C4521c) obj2);
            if (this.f53519l >= 0) {
                e();
            }
        }
        return true;
    }
}
