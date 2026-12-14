package org.mp4parser.support;

import java.nio.ByteBuffer;

/* loaded from: classes4.dex */
public final class d {

    /* renamed from: j, reason: collision with root package name */
    public static final d f53704j = new d(1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);

    /* renamed from: k, reason: collision with root package name */
    public static final d f53705k = new d(0.0d, 1.0d, -1.0d, 0.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);

    /* renamed from: l, reason: collision with root package name */
    public static final d f53706l = new d(-1.0d, 0.0d, 0.0d, -1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);
    public static final d m = new d(0.0d, -1.0d, 1.0d, 0.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);

    /* renamed from: a, reason: collision with root package name */
    public final double f53707a;

    /* renamed from: b, reason: collision with root package name */
    public final double f53708b;

    /* renamed from: c, reason: collision with root package name */
    public final double f53709c;

    /* renamed from: d, reason: collision with root package name */
    public final double f53710d;

    /* renamed from: e, reason: collision with root package name */
    public final double f53711e;

    /* renamed from: f, reason: collision with root package name */
    public final double f53712f;

    /* renamed from: g, reason: collision with root package name */
    public final double f53713g;

    /* renamed from: h, reason: collision with root package name */
    public final double f53714h;

    /* renamed from: i, reason: collision with root package name */
    public final double f53715i;

    public d(double d7, double d8, double d10, double d11, double d12, double d13, double d14, double d15, double d16) {
        this.f53707a = d12;
        this.f53708b = d13;
        this.f53709c = d14;
        this.f53710d = d7;
        this.f53711e = d8;
        this.f53712f = d10;
        this.f53713g = d11;
        this.f53714h = d15;
        this.f53715i = d16;
    }

    public static d a(ByteBuffer byteBuffer) {
        double p10 = zm.a.p(byteBuffer);
        double p11 = zm.a.p(byteBuffer);
        double o3 = zm.a.o(byteBuffer);
        return new d(p10, p11, zm.a.p(byteBuffer), zm.a.p(byteBuffer), o3, zm.a.o(byteBuffer), zm.a.o(byteBuffer), zm.a.p(byteBuffer), zm.a.p(byteBuffer));
    }

    public final void b(ByteBuffer byteBuffer) {
        zm.a.D(byteBuffer, this.f53710d);
        zm.a.D(byteBuffer, this.f53711e);
        zm.a.C(byteBuffer, this.f53707a);
        zm.a.D(byteBuffer, this.f53712f);
        zm.a.D(byteBuffer, this.f53713g);
        zm.a.C(byteBuffer, this.f53708b);
        zm.a.D(byteBuffer, this.f53714h);
        zm.a.D(byteBuffer, this.f53715i);
        zm.a.C(byteBuffer, this.f53709c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return Double.compare(dVar.f53710d, this.f53710d) == 0 && Double.compare(dVar.f53711e, this.f53711e) == 0 && Double.compare(dVar.f53712f, this.f53712f) == 0 && Double.compare(dVar.f53713g, this.f53713g) == 0 && Double.compare(dVar.f53714h, this.f53714h) == 0 && Double.compare(dVar.f53715i, this.f53715i) == 0 && Double.compare(dVar.f53707a, this.f53707a) == 0 && Double.compare(dVar.f53708b, this.f53708b) == 0 && Double.compare(dVar.f53709c, this.f53709c) == 0;
    }

    public final int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.f53707a);
        long doubleToLongBits2 = Double.doubleToLongBits(this.f53708b);
        int i10 = (((int) (doubleToLongBits ^ (doubleToLongBits >>> 32))) * 31) + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)));
        long doubleToLongBits3 = Double.doubleToLongBits(this.f53709c);
        int i11 = (i10 * 31) + ((int) (doubleToLongBits3 ^ (doubleToLongBits3 >>> 32)));
        long doubleToLongBits4 = Double.doubleToLongBits(this.f53710d);
        int i12 = (i11 * 31) + ((int) (doubleToLongBits4 ^ (doubleToLongBits4 >>> 32)));
        long doubleToLongBits5 = Double.doubleToLongBits(this.f53711e);
        int i13 = (i12 * 31) + ((int) (doubleToLongBits5 ^ (doubleToLongBits5 >>> 32)));
        long doubleToLongBits6 = Double.doubleToLongBits(this.f53712f);
        int i14 = (i13 * 31) + ((int) (doubleToLongBits6 ^ (doubleToLongBits6 >>> 32)));
        long doubleToLongBits7 = Double.doubleToLongBits(this.f53713g);
        int i15 = (i14 * 31) + ((int) (doubleToLongBits7 ^ (doubleToLongBits7 >>> 32)));
        long doubleToLongBits8 = Double.doubleToLongBits(this.f53714h);
        int i16 = (i15 * 31) + ((int) (doubleToLongBits8 ^ (doubleToLongBits8 >>> 32)));
        long doubleToLongBits9 = Double.doubleToLongBits(this.f53715i);
        return (i16 * 31) + ((int) ((doubleToLongBits9 >>> 32) ^ doubleToLongBits9));
    }

    public final String toString() {
        if (equals(f53704j)) {
            return "Rotate 0°";
        }
        if (equals(f53705k)) {
            return "Rotate 90°";
        }
        if (equals(f53706l)) {
            return "Rotate 180°";
        }
        if (equals(m)) {
            return "Rotate 270°";
        }
        return "Matrix{u=" + this.f53707a + ", v=" + this.f53708b + ", w=" + this.f53709c + ", a=" + this.f53710d + ", b=" + this.f53711e + ", c=" + this.f53712f + ", d=" + this.f53713g + ", tx=" + this.f53714h + ", ty=" + this.f53715i + '}';
    }
}
