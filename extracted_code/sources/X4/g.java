package X4;

import O4.y;
import android.net.NetworkRequest;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: b, reason: collision with root package name */
    public static final String f18278b;

    /* renamed from: a, reason: collision with root package name */
    public final Object f18279a;

    static {
        String d7 = y.d("NetworkRequestCompat");
        Intrinsics.c(d7, "tagWithPrefix(...)");
        f18278b = d7;
    }

    public g(NetworkRequest networkRequest) {
        this.f18279a = networkRequest;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && Intrinsics.areEqual(this.f18279a, ((g) obj).f18279a);
    }

    public final int hashCode() {
        Object obj = this.f18279a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "NetworkRequestCompat(wrapped=" + this.f18279a + ')';
    }
}
