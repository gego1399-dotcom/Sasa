package Aj;

import java.io.Serializable;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class l implements k, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public static final l f841a = new l();

    private final Object readResolve() {
        return f841a;
    }

    @Override // Aj.k
    public final Object fold(Object obj, Function2 function2) {
        return obj;
    }

    @Override // Aj.k
    public final i get(j key) {
        Intrinsics.d(key, "key");
        return null;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // Aj.k
    public final k minusKey(j key) {
        Intrinsics.d(key, "key");
        return this;
    }

    @Override // Aj.k
    public final k plus(k context) {
        Intrinsics.d(context, "context");
        return context;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }
}
