package S0;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import mg.InterfaceC4255b;
import t0.AbstractC4836q;
import t0.InterfaceC4835p;

/* renamed from: S0.f0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0867f0 implements InterfaceC4255b {

    /* renamed from: a, reason: collision with root package name */
    public boolean f14804a;

    /* renamed from: b, reason: collision with root package name */
    public int f14805b;

    /* renamed from: c, reason: collision with root package name */
    public Object f14806c;

    /* renamed from: d, reason: collision with root package name */
    public Object f14807d;

    /* renamed from: e, reason: collision with root package name */
    public Object f14808e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f14809f;

    public C0867f0(int i10, String path, boolean z5) {
        Intrinsics.d(path, "path");
        this.f14806c = path;
        this.f14804a = z5;
        this.f14805b = i10;
        this.f14808e = new AtomicBoolean(false);
        this.f14809f = new AtomicBoolean(false);
    }

    @Override // mg.InterfaceC4255b
    public boolean a() {
        return false;
    }

    public boolean c(int i10, int i11) {
        j0.e eVar = (j0.e) this.f14807d;
        int i12 = this.f14805b;
        InterfaceC4835p interfaceC4835p = (InterfaceC4835p) eVar.f49735a[i10 + i12];
        InterfaceC4835p interfaceC4835p2 = (InterfaceC4835p) ((j0.e) this.f14808e).f49735a[i12 + i11];
        return Intrinsics.areEqual(interfaceC4835p, interfaceC4835p2) || interfaceC4835p.getClass() == interfaceC4835p2.getClass();
    }

    @Override // mg.InterfaceC4255b
    public boolean d() {
        return this.f14804a;
    }

    @Override // mg.InterfaceC4255b
    public void e(int i10, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        MediaMuxer mediaMuxer;
        Intrinsics.d(bufferInfo, "bufferInfo");
        if (!((AtomicBoolean) this.f14808e).get() || ((AtomicBoolean) this.f14809f).get() || (mediaMuxer = (MediaMuxer) this.f14807d) == null) {
            return;
        }
        mediaMuxer.writeSampleData(i10, byteBuffer, bufferInfo);
    }

    @Override // mg.InterfaceC4255b
    public int f(MediaFormat mediaFormat) {
        Intrinsics.d(mediaFormat, "mediaFormat");
        if (((AtomicBoolean) this.f14808e).get() || ((AtomicBoolean) this.f14809f).get()) {
            return -1;
        }
        MediaMuxer mediaMuxer = new MediaMuxer((String) this.f14806c, this.f14805b);
        this.f14807d = mediaMuxer;
        Intrinsics.checkNotNull(mediaMuxer);
        return mediaMuxer.addTrack(mediaFormat);
    }

    @Override // mg.InterfaceC4255b
    public byte[] g(int i10, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        super.g(i10, byteBuffer, bufferInfo);
        throw null;
    }

    @Override // mg.InterfaceC4255b
    public void release() {
        stop();
        MediaMuxer mediaMuxer = (MediaMuxer) this.f14807d;
        if (mediaMuxer != null) {
            mediaMuxer.release();
        }
        this.f14807d = null;
    }

    @Override // mg.InterfaceC4255b
    public void start() {
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.f14808e;
        if (atomicBoolean.get() || ((AtomicBoolean) this.f14809f).get()) {
            return;
        }
        atomicBoolean.set(true);
        MediaMuxer mediaMuxer = (MediaMuxer) this.f14807d;
        if (mediaMuxer != null) {
            mediaMuxer.start();
        }
    }

    @Override // mg.InterfaceC4255b
    public void stop() {
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.f14809f;
        AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.f14808e;
        if (!atomicBoolean2.get() || atomicBoolean.get()) {
            return;
        }
        atomicBoolean2.set(false);
        atomicBoolean.set(true);
        MediaMuxer mediaMuxer = (MediaMuxer) this.f14807d;
        if (mediaMuxer != null) {
            mediaMuxer.stop();
        }
    }

    public C0867f0(C0871h0 c0871h0, AbstractC4836q abstractC4836q, int i10, j0.e eVar, j0.e eVar2, boolean z5) {
        this.f14809f = c0871h0;
        this.f14806c = abstractC4836q;
        this.f14805b = i10;
        this.f14807d = eVar;
        this.f14808e = eVar2;
        this.f14804a = z5;
    }
}
