package R1;

import com.google.android.recaptcha.internal.C2392c0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.util.List;
import qd.AbstractC4656a;

/* renamed from: R1.d0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0752d0 {

    /* renamed from: a, reason: collision with root package name */
    public int f13136a;

    /* renamed from: b, reason: collision with root package name */
    public Object f13137b;

    public AbstractC0752d0(int i10) {
        this.f13136a = i10;
    }

    public static com.google.android.recaptcha.internal.F m(int i10, int i11, byte[] bArr) {
        com.google.android.recaptcha.internal.F f6 = new com.google.android.recaptcha.internal.F(i10, i11, bArr);
        try {
            f6.i(i11);
            return f6;
        } catch (C2392c0 e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static int n(int i10) {
        return (i10 >>> 1) ^ (-(i10 & 1));
    }

    public static long o(long j10) {
        return (j10 >>> 1) ^ (-(1 & j10));
    }

    public abstract String A();

    public abstract com.google.android.recaptcha.internal.C B();

    public abstract int D();

    public abstract int E();

    public abstract int F();

    public abstract long G();

    public abstract int H();

    public abstract long I();

    public ByteBuffer a(int i10, byte[] bArr) {
        int[] b7 = b(i10, AbstractC4656a.c(bArr));
        int[] iArr = (int[]) b7.clone();
        AbstractC4656a.b(iArr);
        for (int i11 = 0; i11 < b7.length; i11++) {
            b7[i11] = b7[i11] + iArr[i11];
        }
        ByteBuffer order = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        order.asIntBuffer().put(b7, 0, 16);
        return order;
    }

    public abstract int[] b(int i10, int[] iArr);

    public abstract int c();

    public void d(m0 m0Var) {
    }

    public void e(m0 m0Var) {
    }

    public abstract H0 f(H0 h02, List list);

    public abstract io.sentry.internal.debugmeta.b g(m0 m0Var, io.sentry.internal.debugmeta.b bVar);

    public void h(byte[] bArr, ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        if (bArr.length != c()) {
            throw new GeneralSecurityException("The nonce length (in bytes) must be " + c());
        }
        int remaining = byteBuffer2.remaining();
        int i10 = remaining / 64;
        int i11 = i10 + 1;
        for (int i12 = 0; i12 < i11; i12++) {
            ByteBuffer a2 = a(this.f13136a + i12, bArr);
            if (i12 == i10) {
                Vb.c.X(byteBuffer, byteBuffer2, a2, remaining % 64);
            } else {
                Vb.c.X(byteBuffer, byteBuffer2, a2, 64);
            }
        }
    }

    public abstract int i(int i10);

    public abstract void j(int i10);

    public abstract boolean k();

    public abstract int l();

    public abstract int p();

    public abstract void q();

    public abstract double r();

    public abstract float s();

    public abstract long t();

    public abstract long u();

    public abstract int v();

    public abstract long w();

    public abstract int x();

    public abstract boolean y();

    public abstract String z();
}
