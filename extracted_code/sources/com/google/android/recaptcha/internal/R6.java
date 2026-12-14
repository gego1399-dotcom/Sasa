package com.google.android.recaptcha.internal;

import java.util.Objects;

/* loaded from: classes3.dex */
public final class R6 {

    /* renamed from: a, reason: collision with root package name */
    public final Class f31954a;

    /* renamed from: b, reason: collision with root package name */
    public final Class f31955b;

    public /* synthetic */ R6(Class cls, Class cls2) {
        this.f31954a = cls;
        this.f31955b = cls2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof R6)) {
            return false;
        }
        R6 r6 = (R6) obj;
        return r6.f31954a.equals(this.f31954a) && r6.f31955b.equals(this.f31955b);
    }

    public final int hashCode() {
        return Objects.hash(this.f31954a, this.f31955b);
    }

    public final String toString() {
        String simpleName = this.f31954a.getSimpleName();
        String simpleName2 = this.f31955b.getSimpleName();
        return Rh.C.u(new StringBuilder(simpleName.length() + 26 + simpleName2.length()), simpleName, " with serialization type: ", simpleName2);
    }
}
