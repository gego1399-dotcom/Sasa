package com.google.android.recaptcha.internal;

import java.util.Objects;

/* loaded from: classes3.dex */
public final class H7 extends AbstractC2541s6 {

    /* renamed from: a, reason: collision with root package name */
    public final U5 f31769a;

    /* renamed from: b, reason: collision with root package name */
    public final F7 f31770b;

    /* renamed from: c, reason: collision with root package name */
    public final U5 f31771c;

    /* renamed from: d, reason: collision with root package name */
    public final U5 f31772d;

    public H7(U5 u52, F7 f72, U5 u53, U5 u54) {
        this.f31769a = u52;
        this.f31770b = f72;
        this.f31771c = u53;
        this.f31772d = u54;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof H7)) {
            return false;
        }
        H7 h72 = (H7) obj;
        return h72.f31769a == this.f31769a && h72.f31770b == this.f31770b && h72.f31771c == this.f31771c && h72.f31772d == this.f31772d;
    }

    public final int hashCode() {
        return Objects.hash(H7.class, this.f31769a, this.f31770b, this.f31771c, this.f31772d);
    }

    public final String toString() {
        String str = this.f31772d.f32084b;
        int length = str.length();
        String str2 = this.f31771c.f32084b;
        int length2 = str2.length();
        String str3 = this.f31769a.f32084b;
        int length3 = str3.length();
        String str4 = this.f31770b.f31665a;
        StringBuilder sb2 = new StringBuilder(length + 39 + length2 + 12 + length3 + 9 + str4.length() + 1);
        A.B.z(sb2, "ECDSA Parameters (variant: ", str, ", hashType: ", str2);
        A.B.z(sb2, ", encoding: ", str3, ", curve: ", str4);
        sb2.append(")");
        return sb2.toString();
    }
}
