package ib;

/* renamed from: ib.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3740s extends AbstractC3715E {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC3714D f47095a;

    public C3740s(C3739r c3739r) {
        this.f47095a = c3739r;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC3715E)) {
            return false;
        }
        AbstractC3714D abstractC3714D = this.f47095a;
        C3740s c3740s = (C3740s) ((AbstractC3715E) obj);
        return abstractC3714D == null ? c3740s.f47095a == null : abstractC3714D.equals(c3740s.f47095a);
    }

    public final int hashCode() {
        AbstractC3714D abstractC3714D = this.f47095a;
        return (abstractC3714D == null ? 0 : abstractC3714D.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return "ExternalPrivacyContext{prequest=" + this.f47095a + "}";
    }
}
