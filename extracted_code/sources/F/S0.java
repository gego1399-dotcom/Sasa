package F;

import Vl.InterfaceC1021l;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import s3.C4771b;
import z0.C5364b;

/* loaded from: classes3.dex */
public final class S0 implements L2.j, k3.o, k3.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4599a;

    /* renamed from: b, reason: collision with root package name */
    public long f4600b;

    /* renamed from: c, reason: collision with root package name */
    public Object f4601c;

    public /* synthetic */ S0(long j10, Object obj, int i10) {
        this.f4599a = i10;
        this.f4600b = j10;
        this.f4601c = obj;
    }

    @Override // L2.j
    public boolean A() {
        return true;
    }

    @Override // k3.p
    public k3.F B(int i10, int i11) {
        return ((k3.p) this.f4601c).B(i10, i11);
    }

    @Override // L2.j
    public long C() {
        return 0L;
    }

    @Override // L2.j
    public long D(long j10, long j11) {
        return ((k3.j) this.f4601c).f50463a;
    }

    public long E(M0.w wVar, float f6) {
        long f10 = C5364b.f(this.f4600b, C5364b.e(wVar.f10028c, wVar.f10032g));
        this.f4600b = f10;
        EnumC0338i0 enumC0338i0 = (EnumC0338i0) this.f4601c;
        if ((enumC0338i0 == null ? C5364b.c(f10) : Math.abs(L(f10))) < f6) {
            return 9205357640488583168L;
        }
        if (enumC0338i0 == null) {
            long j10 = this.f4600b;
            float intBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) / C5364b.c(j10);
            return C5364b.e(this.f4600b, C5364b.g(f6, (4294967295L & Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 & 4294967295L)) / r9)) | (Float.floatToRawIntBits(intBitsToFloat) << 32)));
        }
        float L10 = L(this.f4600b) - (Math.signum(L(this.f4600b)) * f6);
        long j11 = this.f4600b;
        EnumC0338i0 enumC0338i02 = EnumC0338i0.f4685b;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (enumC0338i0 == enumC0338i02 ? j11 & 4294967295L : j11 >> 32));
        if (enumC0338i0 == enumC0338i02) {
            return (Float.floatToRawIntBits(L10) << 32) | (4294967295L & Float.floatToRawIntBits(intBitsToFloat2));
        }
        return (Float.floatToRawIntBits(intBitsToFloat2) << 32) | (4294967295L & Float.floatToRawIntBits(L10));
    }

    public void F(int i10) {
        if (i10 < 64) {
            this.f4600b &= ~(1 << i10);
            return;
        }
        S0 s02 = (S0) this.f4601c;
        if (s02 != null) {
            s02.F(i10 - 64);
        }
    }

    public int G(int i10) {
        S0 s02 = (S0) this.f4601c;
        if (s02 == null) {
            return i10 >= 64 ? Long.bitCount(this.f4600b) : Long.bitCount(this.f4600b & ((1 << i10) - 1));
        }
        if (i10 < 64) {
            return Long.bitCount(this.f4600b & ((1 << i10) - 1));
        }
        return Long.bitCount(this.f4600b) + s02.G(i10 - 64);
    }

    public void H() {
        if (((S0) this.f4601c) == null) {
            this.f4601c = new S0();
        }
    }

    public boolean I(int i10) {
        if (i10 < 64) {
            return (this.f4600b & (1 << i10)) != 0;
        }
        H();
        return ((S0) this.f4601c).I(i10 - 64);
    }

    public t3.b J(long j10) {
        long j11;
        hd.l0 l0Var = (hd.l0) this.f4601c;
        int i10 = l0Var.f46304d;
        if (i10 < 2) {
            return null;
        }
        boolean z5 = true;
        int i11 = i10 - 1;
        long j12 = j10;
        long j13 = -1;
        long j14 = -1;
        long j15 = -1;
        long j16 = -1;
        while (i11 >= 0) {
            C4771b c4771b = (C4771b) l0Var.get(i11);
            String str = c4771b.f54736a;
            boolean z6 = (str.equals("video/mp4") || str.equals("video/quicktime")) ? z5 : false;
            if (i11 == 0) {
                j12 -= c4771b.f54738c;
                j11 = 0;
            } else {
                j11 = j12 - c4771b.f54737b;
            }
            long j17 = j12;
            j12 = j11;
            if (z6 && j12 != j17) {
                j16 = j17 - j12;
                j15 = j12;
            }
            if (i11 == 0) {
                j14 = j17;
                j13 = j12;
            }
            i11--;
            z5 = true;
        }
        if (j15 == -1 || j16 == -1 || j13 == -1 || j14 == -1) {
            return null;
        }
        return new t3.b(j13, j14, this.f4600b, j15, j16);
    }

    public void K(int i10, boolean z5) {
        if (i10 >= 64) {
            H();
            ((S0) this.f4601c).K(i10 - 64, z5);
            return;
        }
        long j10 = this.f4600b;
        boolean z6 = (Long.MIN_VALUE & j10) != 0;
        long j11 = (1 << i10) - 1;
        this.f4600b = ((j10 & (~j11)) << 1) | (j10 & j11);
        if (z5) {
            P(i10);
        } else {
            F(i10);
        }
        if (z6 || ((S0) this.f4601c) != null) {
            H();
            ((S0) this.f4601c).K(0, z6);
        }
    }

    public float L(long j10) {
        return Float.intBitsToFloat((int) (((EnumC0338i0) this.f4601c) == EnumC0338i0.f4685b ? j10 >> 32 : j10 & 4294967295L));
    }

    public Gl.r M() {
        Gl.q qVar = new Gl.q(0);
        while (true) {
            String a02 = ((InterfaceC1021l) this.f4601c).a0(this.f4600b);
            this.f4600b -= a02.length();
            if (a02.length() == 0) {
                return qVar.d();
            }
            int D12 = StringsKt.D1(a02, ':', 1, 4);
            if (D12 != -1) {
                String substring = a02.substring(0, D12);
                Intrinsics.c(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                String substring2 = a02.substring(D12 + 1);
                Intrinsics.c(substring2, "this as java.lang.String).substring(startIndex)");
                qVar.b(substring, substring2);
            } else if (a02.charAt(0) == ':') {
                String substring3 = a02.substring(1);
                Intrinsics.c(substring3, "this as java.lang.String).substring(startIndex)");
                qVar.b("", substring3);
            } else {
                qVar.b("", a02);
            }
        }
    }

    public boolean N(int i10) {
        if (i10 >= 64) {
            H();
            return ((S0) this.f4601c).N(i10 - 64);
        }
        long j10 = 1 << i10;
        long j11 = this.f4600b;
        boolean z5 = (j11 & j10) != 0;
        long j12 = j11 & (~j10);
        this.f4600b = j12;
        long j13 = j10 - 1;
        this.f4600b = (j12 & j13) | Long.rotateRight((~j13) & j12, 1);
        S0 s02 = (S0) this.f4601c;
        if (s02 != null) {
            if (s02.I(0)) {
                P(63);
            }
            ((S0) this.f4601c).N(0);
        }
        return z5;
    }

    public void O() {
        this.f4600b = 0L;
        S0 s02 = (S0) this.f4601c;
        if (s02 != null) {
            s02.O();
        }
    }

    public void P(int i10) {
        if (i10 < 64) {
            this.f4600b |= 1 << i10;
        } else {
            H();
            ((S0) this.f4601c).P(i10 - 64);
        }
    }

    public void Q() {
        this.f4600b = ((Clock) this.f4601c).elapsedRealtime();
    }

    public boolean R(long j10) {
        return this.f4600b == 0 || ((Clock) this.f4601c).elapsedRealtime() - this.f4600b > j10;
    }

    @Override // L2.j
    public long a(long j10) {
        return ((k3.j) this.f4601c).f50467e[(int) j10] - this.f4600b;
    }

    @Override // k3.o
    public void b(int i10, int i11, byte[] bArr) {
        ((k3.o) this.f4601c).b(i10, i11, bArr);
    }

    @Override // L2.j
    public long e(long j10, long j11) {
        return ((k3.j) this.f4601c).f50466d[(int) j10];
    }

    @Override // L2.j
    public long g(long j10, long j11) {
        return 0L;
    }

    @Override // k3.o
    public long getLength() {
        return ((k3.o) this.f4601c).getLength() - this.f4600b;
    }

    @Override // k3.o
    public long getPosition() {
        return ((k3.o) this.f4601c).getPosition() - this.f4600b;
    }

    @Override // L2.j
    public long h(long j10, long j11) {
        return -9223372036854775807L;
    }

    @Override // L2.j
    public M2.j i(long j10) {
        return new M2.j(null, ((k3.j) this.f4601c).f50465c[(int) j10], r1.f50464b[r7]);
    }

    @Override // k3.o
    public int j(int i10, int i11, byte[] bArr) {
        return ((k3.o) this.f4601c).j(i10, i11, bArr);
    }

    @Override // k3.o
    public boolean k(int i10, boolean z5) {
        return ((k3.o) this.f4601c).k(i10, true);
    }

    @Override // k3.o
    public boolean l(byte[] bArr, int i10, int i11, boolean z5) {
        return ((k3.o) this.f4601c).l(bArr, i10, i11, z5);
    }

    @Override // L2.j
    public long m(long j10, long j11) {
        k3.j jVar = (k3.j) this.f4601c;
        return C2.P.f(jVar.f50467e, j10 + this.f4600b, true);
    }

    @Override // k3.o
    public void p() {
        ((k3.o) this.f4601c).p();
    }

    @Override // k3.p
    public void q(k3.y yVar) {
        ((k3.p) this.f4601c).q(new k3.D(this, yVar, yVar));
    }

    @Override // k3.o
    public boolean r(byte[] bArr, int i10, int i11, boolean z5) {
        return ((k3.o) this.f4601c).r(bArr, 0, i11, z5);
    }

    @Override // z2.InterfaceC5383i
    public int read(byte[] bArr, int i10, int i11) {
        return ((k3.o) this.f4601c).read(bArr, i10, i11);
    }

    @Override // k3.o
    public void readFully(byte[] bArr, int i10, int i11) {
        ((k3.o) this.f4601c).readFully(bArr, i10, i11);
    }

    @Override // L2.j
    public long s(long j10) {
        return ((k3.j) this.f4601c).f50463a;
    }

    public String toString() {
        switch (this.f4599a) {
            case 4:
                if (((S0) this.f4601c) == null) {
                    return Long.toBinaryString(this.f4600b);
                }
                return ((S0) this.f4601c).toString() + "xx" + Long.toBinaryString(this.f4600b);
            default:
                return super.toString();
        }
    }

    @Override // k3.o
    public long u() {
        return ((k3.o) this.f4601c).u() - this.f4600b;
    }

    @Override // k3.o
    public void w(int i10) {
        ((k3.o) this.f4601c).w(i10);
    }

    @Override // k3.o
    public int x(int i10) {
        return ((k3.o) this.f4601c).x(i10);
    }

    @Override // k3.p
    public void y() {
        ((k3.p) this.f4601c).y();
    }

    @Override // k3.o
    public void z(int i10) {
        ((k3.o) this.f4601c).z(i10);
    }

    public /* synthetic */ S0(Object obj, long j10, int i10) {
        this.f4599a = i10;
        this.f4601c = obj;
        this.f4600b = j10;
    }

    public S0(Clock clock) {
        this.f4599a = 5;
        Preconditions.checkNotNull(clock);
        this.f4601c = clock;
    }

    public S0(InterfaceC1021l source) {
        this.f4599a = 2;
        Intrinsics.d(source, "source");
        this.f4601c = source;
        this.f4600b = 262144L;
    }

    public S0(k3.o oVar, long j10) {
        this.f4599a = 6;
        this.f4601c = oVar;
        P4.y.k(oVar.getPosition() >= j10);
        this.f4600b = j10;
    }

    public S0() {
        this.f4599a = 4;
        this.f4600b = 0L;
    }
}
