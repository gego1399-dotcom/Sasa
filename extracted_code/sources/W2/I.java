package W2;

import C2.P;
import F2.AbstractC0370c;
import android.net.Uri;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public final class I extends AbstractC0370c implements InterfaceC1028e {

    /* renamed from: e, reason: collision with root package name */
    public final LinkedBlockingQueue f17301e;

    /* renamed from: f, reason: collision with root package name */
    public final long f17302f;

    /* renamed from: g, reason: collision with root package name */
    public byte[] f17303g;

    /* renamed from: h, reason: collision with root package name */
    public int f17304h;

    public I() {
        super(true);
        this.f17302f = 8000L;
        this.f17301e = new LinkedBlockingQueue();
        this.f17303g = new byte[0];
        this.f17304h = -1;
    }

    @Override // W2.InterfaceC1028e
    public final String c() {
        P4.y.x(this.f17304h != -1);
        int i10 = this.f17304h;
        int i11 = this.f17304h + 1;
        String str = P.f2293a;
        Locale locale = Locale.US;
        return j0.f.g(i10, "RTP/AVP/TCP;unicast;interleaved=", i11, "-");
    }

    @Override // F2.InterfaceC0375h
    public final void close() {
    }

    @Override // F2.InterfaceC0375h
    public final long d(F2.l lVar) {
        this.f17304h = lVar.f4842a.getPort();
        return -1L;
    }

    @Override // W2.InterfaceC1028e
    public final int f() {
        return this.f17304h;
    }

    @Override // F2.InterfaceC0375h
    public final Uri getUri() {
        return null;
    }

    @Override // z2.InterfaceC5383i
    public final int read(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        int min = Math.min(i11, this.f17303g.length);
        System.arraycopy(this.f17303g, 0, bArr, i10, min);
        byte[] bArr2 = this.f17303g;
        this.f17303g = Arrays.copyOfRange(bArr2, min, bArr2.length);
        if (min == i11) {
            return min;
        }
        try {
            byte[] bArr3 = (byte[]) this.f17301e.poll(this.f17302f, TimeUnit.MILLISECONDS);
            if (bArr3 == null) {
                return -1;
            }
            int min2 = Math.min(i11 - min, bArr3.length);
            System.arraycopy(bArr3, 0, bArr, i10 + min, min2);
            if (min2 < bArr3.length) {
                this.f17303g = Arrays.copyOfRange(bArr3, min2, bArr3.length);
            }
            return min + min2;
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return -1;
        }
    }

    @Override // W2.InterfaceC1028e
    public final boolean t() {
        return false;
    }

    @Override // W2.InterfaceC1028e
    public final I v() {
        return this;
    }
}
