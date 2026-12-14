package Pk;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final Object f12491a;

    /* renamed from: b, reason: collision with root package name */
    public final Lambda f12492b;

    /* JADX WARN: Multi-variable type inference failed */
    public g(Object obj, Function0 function0) {
        this.f12491a = obj;
        this.f12492b = (Lambda) function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && g.class == obj.getClass() && this.f12491a.equals(((g) obj).f12491a);
    }

    public final int hashCode() {
        return this.f12491a.hashCode();
    }
}
