package T2;

import C2.C0213f;
import C2.P;
import Na.I;
import android.media.MediaCodec;
import android.os.Bundle;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class e implements m {

    /* renamed from: g, reason: collision with root package name */
    public static final ArrayDeque f15517g = new ArrayDeque();

    /* renamed from: h, reason: collision with root package name */
    public static final Object f15518h = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final MediaCodec f15519a;

    /* renamed from: b, reason: collision with root package name */
    public final HandlerThread f15520b;

    /* renamed from: c, reason: collision with root package name */
    public I f15521c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicReference f15522d;

    /* renamed from: e, reason: collision with root package name */
    public final C0213f f15523e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f15524f;

    public e(MediaCodec mediaCodec, HandlerThread handlerThread) {
        C0213f c0213f = new C0213f();
        this.f15519a = mediaCodec;
        this.f15520b = handlerThread;
        this.f15523e = c0213f;
        this.f15522d = new AtomicReference();
    }

    public static d d() {
        ArrayDeque arrayDeque = f15517g;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new d();
                }
                return (d) arrayDeque.removeFirst();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // T2.m
    public final void a(int i10, H2.b bVar, long j10, int i11) {
        p();
        d d7 = d();
        d7.f15512a = i10;
        d7.f15513b = 0;
        d7.f15515d = j10;
        d7.f15516e = i11;
        MediaCodec.CryptoInfo cryptoInfo = d7.f15514c;
        cryptoInfo.numSubSamples = bVar.f6097f;
        int[] iArr = bVar.f6095d;
        int[] iArr2 = cryptoInfo.numBytesOfClearData;
        if (iArr != null) {
            if (iArr2 == null || iArr2.length < iArr.length) {
                iArr2 = Arrays.copyOf(iArr, iArr.length);
            } else {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            }
        }
        cryptoInfo.numBytesOfClearData = iArr2;
        int[] iArr3 = bVar.f6096e;
        int[] iArr4 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr3 != null) {
            if (iArr4 == null || iArr4.length < iArr3.length) {
                iArr4 = Arrays.copyOf(iArr3, iArr3.length);
            } else {
                System.arraycopy(iArr3, 0, iArr4, 0, iArr3.length);
            }
        }
        cryptoInfo.numBytesOfEncryptedData = iArr4;
        byte[] bArr = bVar.f6093b;
        byte[] bArr2 = cryptoInfo.key;
        if (bArr != null) {
            if (bArr2 == null || bArr2.length < bArr.length) {
                bArr2 = Arrays.copyOf(bArr, bArr.length);
            } else {
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            }
        }
        bArr2.getClass();
        cryptoInfo.key = bArr2;
        byte[] bArr3 = bVar.f6092a;
        byte[] bArr4 = cryptoInfo.iv;
        if (bArr3 != null) {
            if (bArr4 == null || bArr4.length < bArr3.length) {
                bArr4 = Arrays.copyOf(bArr3, bArr3.length);
            } else {
                System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
            }
        }
        bArr4.getClass();
        cryptoInfo.iv = bArr4;
        cryptoInfo.mode = bVar.f6094c;
        cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(bVar.f6098g, bVar.f6099h));
        I i12 = this.f15521c;
        String str = P.f2293a;
        i12.obtainMessage(2, d7).sendToTarget();
    }

    @Override // T2.m
    public final void b(Bundle bundle) {
        p();
        I i10 = this.f15521c;
        String str = P.f2293a;
        i10.obtainMessage(4, bundle).sendToTarget();
    }

    @Override // T2.m
    public final void c(int i10, int i11, int i12, long j10) {
        p();
        d d7 = d();
        d7.f15512a = i10;
        d7.f15513b = i11;
        d7.f15515d = j10;
        d7.f15516e = i12;
        I i13 = this.f15521c;
        String str = P.f2293a;
        i13.obtainMessage(1, d7).sendToTarget();
    }

    @Override // T2.m
    public final void flush() {
        if (this.f15524f) {
            try {
                I i10 = this.f15521c;
                i10.getClass();
                i10.removeCallbacksAndMessages(null);
                C0213f c0213f = this.f15523e;
                synchronized (c0213f) {
                    c0213f.f2336b = false;
                }
                I i11 = this.f15521c;
                i11.getClass();
                i11.obtainMessage(3).sendToTarget();
                c0213f.a();
            } catch (InterruptedException e10) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e10);
            }
        }
    }

    @Override // T2.m
    public final void p() {
        RuntimeException runtimeException = (RuntimeException) this.f15522d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    @Override // T2.m
    public final void shutdown() {
        if (this.f15524f) {
            flush();
            this.f15520b.quit();
        }
        this.f15524f = false;
    }

    @Override // T2.m
    public final void start() {
        if (this.f15524f) {
            return;
        }
        HandlerThread handlerThread = this.f15520b;
        handlerThread.start();
        this.f15521c = new I(this, handlerThread.getLooper());
        this.f15524f = true;
    }
}
