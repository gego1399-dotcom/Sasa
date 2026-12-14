package z2;

import android.util.SparseBooleanArray;

/* loaded from: classes.dex */
public final class I {

    /* renamed from: a, reason: collision with root package name */
    public final C5386l f58772a;

    static {
        new SparseBooleanArray();
        P4.y.x(!false);
        C2.P.L(0);
    }

    public I(C5386l c5386l) {
        this.f58772a = c5386l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof I) {
            return this.f58772a.equals(((I) obj).f58772a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f58772a.f58900a.hashCode();
    }
}
