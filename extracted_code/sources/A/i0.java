package A;

/* loaded from: classes3.dex */
public final class i0 {

    /* renamed from: a, reason: collision with root package name */
    public float f141a;

    /* renamed from: b, reason: collision with root package name */
    public float f142b;

    public h0 a(float f6) {
        double b7 = b(f6);
        double d7 = j0.f145a;
        double d8 = d7 - 1.0d;
        return new h0(f6, (float) (Math.exp((d7 / d8) * b7) * this.f141a * this.f142b), (long) (Math.exp(b7 / d8) * 1000.0d));
    }

    public double b(float f6) {
        float[] fArr = AbstractC0034c.f102a;
        return Math.log((Math.abs(f6) * 0.35f) / (this.f141a * this.f142b));
    }
}
