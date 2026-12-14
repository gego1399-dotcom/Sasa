package q1;

import r1.AbstractC4685b;
import r1.InterfaceC4684a;

/* renamed from: q1.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public interface InterfaceC4633e {
    default int F(float f6) {
        float i02 = i0(f6);
        if (Float.isInfinite(i02)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(i02);
    }

    default float G(long j10) {
        if (!x.a(v.b(j10), 4294967296L)) {
            m.b("Only Sp can convert to Px");
        }
        return i0(m(j10));
    }

    default float a0(int i10) {
        return i10 / getDensity();
    }

    default float b0(float f6) {
        return f6 / getDensity();
    }

    float f0();

    float getDensity();

    default float i0(float f6) {
        return getDensity() * f6;
    }

    default long k(float f6) {
        float[] fArr = AbstractC4685b.f54509a;
        if (f0() < 1.03f) {
            return w.l(f6 / f0(), 4294967296L);
        }
        InterfaceC4684a a2 = AbstractC4685b.a(f0());
        return w.l(a2 != null ? a2.a(f6) : f6 / f0(), 4294967296L);
    }

    default long l(long j10) {
        if (j10 != 9205357640488583168L) {
            return j.b(b0(Float.intBitsToFloat((int) (j10 >> 32))), b0(Float.intBitsToFloat((int) (j10 & 4294967295L))));
        }
        return 9205357640488583168L;
    }

    default float m(long j10) {
        float c2;
        float f02;
        if (!x.a(v.b(j10), 4294967296L)) {
            m.b("Only Sp can convert to Px");
        }
        float[] fArr = AbstractC4685b.f54509a;
        if (f0() >= 1.03f) {
            InterfaceC4684a a2 = AbstractC4685b.a(f0());
            c2 = v.c(j10);
            if (a2 != null) {
                return a2.b(c2);
            }
            f02 = f0();
        } else {
            c2 = v.c(j10);
            f02 = f0();
        }
        return f02 * c2;
    }

    default long r0(long j10) {
        if (j10 == 9205357640488583168L) {
            return 9205357640488583168L;
        }
        float i02 = i0(l.b(j10));
        float i03 = i0(l.a(j10));
        return (Float.floatToRawIntBits(i03) & 4294967295L) | (Float.floatToRawIntBits(i02) << 32);
    }

    default long s(float f6) {
        return k(b0(f6));
    }
}
