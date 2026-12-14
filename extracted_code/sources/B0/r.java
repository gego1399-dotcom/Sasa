package B0;

import A.AbstractC0032a;

/* loaded from: classes3.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final double f1398a;

    /* renamed from: b, reason: collision with root package name */
    public final double f1399b;

    /* renamed from: c, reason: collision with root package name */
    public final double f1400c;

    /* renamed from: d, reason: collision with root package name */
    public final double f1401d;

    /* renamed from: e, reason: collision with root package name */
    public final double f1402e;

    /* renamed from: f, reason: collision with root package name */
    public final double f1403f;

    /* renamed from: g, reason: collision with root package name */
    public final double f1404g;

    public /* synthetic */ r(double d7, double d8, double d10, double d11, double d12) {
        this(d7, d8, d10, d11, d12, 0.0d, 0.0d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Double.compare(this.f1398a, rVar.f1398a) == 0 && Double.compare(this.f1399b, rVar.f1399b) == 0 && Double.compare(this.f1400c, rVar.f1400c) == 0 && Double.compare(this.f1401d, rVar.f1401d) == 0 && Double.compare(this.f1402e, rVar.f1402e) == 0 && Double.compare(this.f1403f, rVar.f1403f) == 0 && Double.compare(this.f1404g, rVar.f1404g) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f1404g) + AbstractC0032a.b(this.f1403f, AbstractC0032a.b(this.f1402e, AbstractC0032a.b(this.f1401d, AbstractC0032a.b(this.f1400c, AbstractC0032a.b(this.f1399b, Double.hashCode(this.f1398a) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "TransferParameters(gamma=" + this.f1398a + ", a=" + this.f1399b + ", b=" + this.f1400c + ", c=" + this.f1401d + ", d=" + this.f1402e + ", e=" + this.f1403f + ", f=" + this.f1404g + ')';
    }

    public r(double d7, double d8, double d10, double d11, double d12, double d13, double d14) {
        this.f1398a = d7;
        this.f1399b = d8;
        this.f1400c = d10;
        this.f1401d = d11;
        this.f1402e = d12;
        this.f1403f = d13;
        this.f1404g = d14;
        if (Double.isNaN(d8) || Double.isNaN(d10) || Double.isNaN(d11) || Double.isNaN(d12) || Double.isNaN(d13) || Double.isNaN(d14) || Double.isNaN(d7)) {
            throw new IllegalArgumentException("Parameters cannot be NaN");
        }
        if (d7 == -2.0d || d7 == -3.0d) {
            return;
        }
        if (d12 < 0.0d || d12 > 1.0d) {
            throw new IllegalArgumentException("Parameter d must be in the range [0..1], was " + d12);
        }
        if (d12 == 0.0d && (d8 == 0.0d || d7 == 0.0d)) {
            throw new IllegalArgumentException("Parameter a or g is zero, the transfer function is constant");
        }
        if (d12 >= 1.0d && d11 == 0.0d) {
            throw new IllegalArgumentException("Parameter c is zero, the transfer function is constant");
        }
        if ((d8 == 0.0d || d7 == 0.0d) && d11 == 0.0d) {
            throw new IllegalArgumentException("Parameter a or g is zero, and c is zero, the transfer function is constant");
        }
        if (d11 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be increasing");
        }
        if (d8 < 0.0d || d7 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be positive or increasing");
        }
    }
}
