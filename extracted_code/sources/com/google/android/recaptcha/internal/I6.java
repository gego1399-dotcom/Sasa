package com.google.android.recaptcha.internal;

import java.util.Objects;

/* loaded from: classes3.dex */
public final class I6 {

    /* renamed from: a, reason: collision with root package name */
    public final Class f31780a;

    /* renamed from: b, reason: collision with root package name */
    public final Class f31781b;

    public /* synthetic */ I6(Class cls, Class cls2) {
        this.f31780a = cls;
        this.f31781b = cls2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof I6)) {
            return false;
        }
        I6 i62 = (I6) obj;
        return i62.f31780a.equals(this.f31780a) && i62.f31781b.equals(this.f31781b);
    }

    public final int hashCode() {
        return Objects.hash(this.f31780a, this.f31781b);
    }

    public final String toString() {
        String simpleName = this.f31780a.getSimpleName();
        String simpleName2 = this.f31781b.getSimpleName();
        return Rh.C.u(new StringBuilder(simpleName.length() + 22 + simpleName2.length()), simpleName, " with primitive type: ", simpleName2);
    }
}
