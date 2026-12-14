package com.google.android.recaptcha.internal;

/* loaded from: classes3.dex */
public abstract class Y4 {
    public abstract C2594y5 a();

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Y4) {
            return a().equals(((Y4) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return a().toString();
    }
}
