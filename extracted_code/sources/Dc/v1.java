package dc;

import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class v1 extends WeakReference {

    /* renamed from: a, reason: collision with root package name */
    public final int f42282a;

    public v1(Exception exc) {
        super(exc, null);
        this.f42282a = System.identityHashCode(exc);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == v1.class) {
            if (this == obj) {
                return true;
            }
            v1 v1Var = (v1) obj;
            if (this.f42282a == v1Var.f42282a && get() == v1Var.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f42282a;
    }
}
