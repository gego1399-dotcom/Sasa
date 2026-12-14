package com.google.android.recaptcha.internal;

import java.util.Objects;

/* loaded from: classes3.dex */
public final class M7 extends AbstractC2541s6 {

    /* renamed from: a, reason: collision with root package name */
    public final U5 f31857a;

    public M7(U5 u52) {
        this.f31857a = u52;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof M7) && ((M7) obj).f31857a == this.f31857a;
    }

    public final int hashCode() {
        return Objects.hash(M7.class, this.f31857a);
    }

    public final String toString() {
        String str = this.f31857a.f32084b;
        return Rh.C.u(new StringBuilder(str.length() + 30), "Ed25519 Parameters (variant: ", str, ")");
    }
}
