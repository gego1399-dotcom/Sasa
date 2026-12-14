package com.google.android.recaptcha.internal;

import java.math.BigInteger;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class d8 extends AbstractC2541s6 {

    /* renamed from: g, reason: collision with root package name */
    public static final BigInteger f32255g = BigInteger.valueOf(65537);

    /* renamed from: a, reason: collision with root package name */
    public final int f32256a;

    /* renamed from: b, reason: collision with root package name */
    public final BigInteger f32257b;

    /* renamed from: c, reason: collision with root package name */
    public final U5 f32258c;

    /* renamed from: d, reason: collision with root package name */
    public final c8 f32259d;

    /* renamed from: e, reason: collision with root package name */
    public final c8 f32260e;

    /* renamed from: f, reason: collision with root package name */
    public final int f32261f;

    public d8(int i10, BigInteger bigInteger, U5 u52, c8 c8Var, c8 c8Var2, int i11) {
        this.f32256a = i10;
        this.f32257b = bigInteger;
        this.f32258c = u52;
        this.f32259d = c8Var;
        this.f32260e = c8Var2;
        this.f32261f = i11;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d8)) {
            return false;
        }
        d8 d8Var = (d8) obj;
        return d8Var.f32256a == this.f32256a && Objects.equals(d8Var.f32257b, this.f32257b) && Objects.equals(d8Var.f32258c, this.f32258c) && Objects.equals(d8Var.f32259d, this.f32259d) && Objects.equals(d8Var.f32260e, this.f32260e) && d8Var.f32261f == this.f32261f;
    }

    public final int hashCode() {
        return Objects.hash(d8.class, Integer.valueOf(this.f32256a), this.f32257b, this.f32258c, this.f32259d, this.f32260e, Integer.valueOf(this.f32261f));
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f32258c);
        String valueOf2 = String.valueOf(this.f32259d);
        String valueOf3 = String.valueOf(this.f32260e);
        String valueOf4 = String.valueOf(this.f32257b);
        int length = valueOf.length();
        int length2 = valueOf2.length();
        int length3 = valueOf3.length();
        int i10 = this.f32261f;
        int length4 = String.valueOf(i10).length();
        int length5 = valueOf4.length();
        int i11 = this.f32256a;
        StringBuilder sb2 = new StringBuilder(length + 55 + length2 + 17 + length3 + 19 + length4 + 18 + length5 + 6 + String.valueOf(i11).length() + 13);
        A.B.z(sb2, "RSA SSA PSS Parameters (variant: ", valueOf, ", signature hashType: ", valueOf2);
        sb2.append(", mgf1 hashType: ");
        sb2.append(valueOf3);
        sb2.append(", saltLengthBytes: ");
        sb2.append(i10);
        sb2.append(", publicExponent: ");
        sb2.append(valueOf4);
        sb2.append(", and ");
        sb2.append(i11);
        sb2.append("-bit modulus)");
        return sb2.toString();
    }
}
