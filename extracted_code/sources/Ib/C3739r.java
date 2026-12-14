package ib;

/* renamed from: ib.r, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3739r extends AbstractC3714D {

    /* renamed from: a, reason: collision with root package name */
    public final Integer f47094a;

    public C3739r(Integer num) {
        this.f47094a = num;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC3714D)) {
            return false;
        }
        Integer num = this.f47094a;
        C3739r c3739r = (C3739r) ((AbstractC3714D) obj);
        return num == null ? c3739r.f47094a == null : num.equals(c3739r.f47094a);
    }

    public final int hashCode() {
        Integer num = this.f47094a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return "ExternalPRequestContext{originAssociatedProductId=" + this.f47094a + "}";
    }
}
