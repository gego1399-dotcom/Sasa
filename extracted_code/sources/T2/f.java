package T2;

import I2.L;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;

/* loaded from: classes3.dex */
public final class f extends MediaCodec.Callback {

    /* renamed from: b, reason: collision with root package name */
    public final HandlerThread f15526b;

    /* renamed from: c, reason: collision with root package name */
    public Handler f15527c;

    /* renamed from: h, reason: collision with root package name */
    public MediaFormat f15532h;

    /* renamed from: i, reason: collision with root package name */
    public MediaFormat f15533i;

    /* renamed from: j, reason: collision with root package name */
    public MediaCodec.CodecException f15534j;

    /* renamed from: k, reason: collision with root package name */
    public MediaCodec.CryptoException f15535k;

    /* renamed from: l, reason: collision with root package name */
    public long f15536l;
    public boolean m;
    public IllegalStateException n;

    /* renamed from: o, reason: collision with root package name */
    public P2.u f15537o;

    /* renamed from: a, reason: collision with root package name */
    public final Object f15525a = new Object();

    /* renamed from: d, reason: collision with root package name */
    public final Ac.h f15528d = new Ac.h();

    /* renamed from: e, reason: collision with root package name */
    public final Ac.h f15529e = new Ac.h();

    /* renamed from: f, reason: collision with root package name */
    public final ArrayDeque f15530f = new ArrayDeque();

    /* renamed from: g, reason: collision with root package name */
    public final ArrayDeque f15531g = new ArrayDeque();

    public f(HandlerThread handlerThread) {
        this.f15526b = handlerThread;
    }

    public final void a() {
        ArrayDeque arrayDeque = this.f15531g;
        if (!arrayDeque.isEmpty()) {
            this.f15533i = (MediaFormat) arrayDeque.getLast();
        }
        Ac.h hVar = this.f15528d;
        hVar.f747c = hVar.f746b;
        Ac.h hVar2 = this.f15529e;
        hVar2.f747c = hVar2.f746b;
        this.f15530f.clear();
        arrayDeque.clear();
    }

    public final void b() {
        IllegalStateException illegalStateException = this.n;
        if (illegalStateException != null) {
            this.n = null;
            throw illegalStateException;
        }
        MediaCodec.CodecException codecException = this.f15534j;
        if (codecException != null) {
            this.f15534j = null;
            throw codecException;
        }
        MediaCodec.CryptoException cryptoException = this.f15535k;
        if (cryptoException == null) {
            return;
        }
        this.f15535k = null;
        throw cryptoException;
    }

    @Override // android.media.MediaCodec.Callback
    public final void onCryptoError(MediaCodec mediaCodec, MediaCodec.CryptoException cryptoException) {
        synchronized (this.f15525a) {
            this.f15535k = cryptoException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f15525a) {
            this.f15534j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onInputBufferAvailable(MediaCodec mediaCodec, int i10) {
        L l10;
        synchronized (this.f15525a) {
            this.f15528d.c(i10);
            P2.u uVar = this.f15537o;
            if (uVar != null && (l10 = ((s) uVar.f12196b).f15582I) != null) {
                l10.b();
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i10, MediaCodec.BufferInfo bufferInfo) {
        L l10;
        synchronized (this.f15525a) {
            try {
                MediaFormat mediaFormat = this.f15533i;
                if (mediaFormat != null) {
                    this.f15529e.c(-2);
                    this.f15531g.add(mediaFormat);
                    this.f15533i = null;
                }
                this.f15529e.c(i10);
                this.f15530f.add(bufferInfo);
                P2.u uVar = this.f15537o;
                if (uVar != null && (l10 = ((s) uVar.f12196b).f15582I) != null) {
                    l10.b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f15525a) {
            this.f15529e.c(-2);
            this.f15531g.add(mediaFormat);
            this.f15533i = null;
        }
    }
}
