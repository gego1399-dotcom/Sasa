package ib;

/* renamed from: ib.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3744w extends AbstractC3720J {

    /* renamed from: a, reason: collision with root package name */
    public final EnumC3719I f47113a;

    /* renamed from: b, reason: collision with root package name */
    public final EnumC3718H f47114b;

    public C3744w(EnumC3719I enumC3719I, EnumC3718H enumC3718H) {
        this.f47113a = enumC3719I;
        this.f47114b = enumC3718H;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC3720J) {
            AbstractC3720J abstractC3720J = (AbstractC3720J) obj;
            EnumC3719I enumC3719I = this.f47113a;
            if (enumC3719I != null ? enumC3719I.equals(((C3744w) abstractC3720J).f47113a) : ((C3744w) abstractC3720J).f47113a == null) {
                EnumC3718H enumC3718H = this.f47114b;
                if (enumC3718H != null ? enumC3718H.equals(((C3744w) abstractC3720J).f47114b) : ((C3744w) abstractC3720J).f47114b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        EnumC3719I enumC3719I = this.f47113a;
        int hashCode = ((enumC3719I == null ? 0 : enumC3719I.hashCode()) ^ 1000003) * 1000003;
        EnumC3718H enumC3718H = this.f47114b;
        return (enumC3718H != null ? enumC3718H.hashCode() : 0) ^ hashCode;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f47113a + ", mobileSubtype=" + this.f47114b + "}";
    }
}
