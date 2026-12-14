package ib;

/* renamed from: ib.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3736o extends AbstractC3712B {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC3715E f47089a;

    /* renamed from: b, reason: collision with root package name */
    public final EnumC3711A f47090b;

    public C3736o(C3740s c3740s, EnumC3711A enumC3711A) {
        this.f47089a = c3740s;
        this.f47090b = enumC3711A;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC3712B) {
            AbstractC3712B abstractC3712B = (AbstractC3712B) obj;
            AbstractC3715E abstractC3715E = this.f47089a;
            if (abstractC3715E != null ? abstractC3715E.equals(((C3736o) abstractC3712B).f47089a) : ((C3736o) abstractC3712B).f47089a == null) {
                EnumC3711A enumC3711A = this.f47090b;
                if (enumC3711A != null ? enumC3711A.equals(((C3736o) abstractC3712B).f47090b) : ((C3736o) abstractC3712B).f47090b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        AbstractC3715E abstractC3715E = this.f47089a;
        int hashCode = ((abstractC3715E == null ? 0 : abstractC3715E.hashCode()) ^ 1000003) * 1000003;
        EnumC3711A enumC3711A = this.f47090b;
        return (enumC3711A != null ? enumC3711A.hashCode() : 0) ^ hashCode;
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.f47089a + ", productIdOrigin=" + this.f47090b + "}";
    }
}
