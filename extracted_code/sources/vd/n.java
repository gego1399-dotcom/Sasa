package vd;

import java.util.Objects;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final Class f56813a;

    /* renamed from: b, reason: collision with root package name */
    public final Cd.a f56814b;

    public n(Class cls, Cd.a aVar) {
        this.f56813a = cls;
        this.f56814b = aVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return nVar.f56813a.equals(this.f56813a) && nVar.f56814b.equals(this.f56814b);
    }

    public final int hashCode() {
        return Objects.hash(this.f56813a, this.f56814b);
    }

    public final String toString() {
        return this.f56813a.getSimpleName() + ", object identifier: " + this.f56814b;
    }
}
