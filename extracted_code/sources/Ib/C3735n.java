package ib;

/* renamed from: ib.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3735n extends AbstractC3747z {

    /* renamed from: a, reason: collision with root package name */
    public final EnumC3746y f47087a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC3722a f47088b;

    public C3735n(EnumC3746y enumC3746y, C3733l c3733l) {
        this.f47087a = enumC3746y;
        this.f47088b = c3733l;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC3747z) {
            AbstractC3747z abstractC3747z = (AbstractC3747z) obj;
            EnumC3746y enumC3746y = this.f47087a;
            if (enumC3746y != null ? enumC3746y.equals(((C3735n) abstractC3747z).f47087a) : ((C3735n) abstractC3747z).f47087a == null) {
                AbstractC3722a abstractC3722a = this.f47088b;
                if (abstractC3722a != null ? abstractC3722a.equals(((C3735n) abstractC3747z).f47088b) : ((C3735n) abstractC3747z).f47088b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        EnumC3746y enumC3746y = this.f47087a;
        int hashCode = ((enumC3746y == null ? 0 : enumC3746y.hashCode()) ^ 1000003) * 1000003;
        AbstractC3722a abstractC3722a = this.f47088b;
        return (abstractC3722a != null ? abstractC3722a.hashCode() : 0) ^ hashCode;
    }

    public final String toString() {
        return "ClientInfo{clientType=" + this.f47087a + ", androidClientInfo=" + this.f47088b + "}";
    }
}
