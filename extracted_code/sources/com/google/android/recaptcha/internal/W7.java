package com.google.android.recaptcha.internal;

import java.math.BigInteger;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class W7 extends AbstractC2541s6 {

    /* renamed from: e, reason: collision with root package name */
    public static final BigInteger f32119e = BigInteger.valueOf(65537);

    /* renamed from: a, reason: collision with root package name */
    public final int f32120a;

    /* renamed from: b, reason: collision with root package name */
    public final BigInteger f32121b;

    /* renamed from: c, reason: collision with root package name */
    public final U5 f32122c;

    /* renamed from: d, reason: collision with root package name */
    public final V7 f32123d;

    public W7(int i10, BigInteger bigInteger, U5 u52, V7 v72) {
        this.f32120a = i10;
        this.f32121b = bigInteger;
        this.f32122c = u52;
        this.f32123d = v72;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof W7)) {
            return false;
        }
        W7 w72 = (W7) obj;
        return w72.f32120a == this.f32120a && Objects.equals(w72.f32121b, this.f32121b) && w72.f32122c == this.f32122c && w72.f32123d == this.f32123d;
    }

    public final int hashCode() {
        return Objects.hash(W7.class, Integer.valueOf(this.f32120a), this.f32121b, this.f32122c, this.f32123d);
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f32122c);
        String valueOf2 = String.valueOf(this.f32123d);
        String valueOf3 = String.valueOf(this.f32121b);
        int length = valueOf.length();
        int length2 = valueOf2.length();
        int length3 = valueOf3.length();
        int i10 = this.f32120a;
        StringBuilder sb2 = new StringBuilder(length + 47 + length2 + 18 + length3 + 6 + String.valueOf(i10).length() + 13);
        A.B.z(sb2, "RSA SSA PKCS1 Parameters (variant: ", valueOf, ", hashType: ", valueOf2);
        sb2.append(", publicExponent: ");
        sb2.append(valueOf3);
        sb2.append(", and ");
        sb2.append(i10);
        sb2.append("-bit modulus)");
        return sb2.toString();
    }
}
