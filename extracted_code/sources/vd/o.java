package vd;

import java.util.Objects;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final Class f56815a;

    /* renamed from: b, reason: collision with root package name */
    public final Class f56816b;

    public o(Class cls, Class cls2) {
        this.f56815a = cls;
        this.f56816b = cls2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return oVar.f56815a.equals(this.f56815a) && oVar.f56816b.equals(this.f56816b);
    }

    public final int hashCode() {
        return Objects.hash(this.f56815a, this.f56816b);
    }

    public final String toString() {
        return this.f56815a.getSimpleName() + " with serialization type: " + this.f56816b.getSimpleName();
    }
}
