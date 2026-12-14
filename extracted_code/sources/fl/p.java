package fl;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: b, reason: collision with root package name */
    public static final o f44840b = new o();

    /* renamed from: a, reason: collision with root package name */
    public final Object f44841a;

    public static final Object a(Object obj) {
        if (obj instanceof o) {
            return null;
        }
        return obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            return Intrinsics.areEqual(this.f44841a, ((p) obj).f44841a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f44841a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.f44841a;
        if (obj instanceof n) {
            return ((n) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
