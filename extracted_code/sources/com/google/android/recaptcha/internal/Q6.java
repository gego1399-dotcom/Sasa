package com.google.android.recaptcha.internal;

import java.util.Objects;

/* loaded from: classes3.dex */
public final class Q6 {

    /* renamed from: a, reason: collision with root package name */
    public final Class f31934a;

    /* renamed from: b, reason: collision with root package name */
    public final C2534s f31935b;

    public /* synthetic */ Q6(Class cls, C2534s c2534s) {
        this.f31934a = cls;
        this.f31935b = c2534s;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Q6)) {
            return false;
        }
        Q6 q62 = (Q6) obj;
        return q62.f31934a.equals(this.f31934a) && q62.f31935b.equals(this.f31935b);
    }

    public final int hashCode() {
        return Objects.hash(this.f31934a, this.f31935b);
    }

    public final String toString() {
        String simpleName = this.f31934a.getSimpleName();
        String valueOf = String.valueOf(this.f31935b);
        return Rh.C.u(new StringBuilder(simpleName.length() + 21 + valueOf.length()), simpleName, ", object identifier: ", valueOf);
    }
}
