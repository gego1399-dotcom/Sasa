package Rd;

import java.util.List;

/* loaded from: classes.dex */
public final class Y extends E0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f14082a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14083b;

    /* renamed from: c, reason: collision with root package name */
    public final List f14084c;

    /* renamed from: d, reason: collision with root package name */
    public final E0 f14085d;

    /* renamed from: e, reason: collision with root package name */
    public final int f14086e;

    public Y(String str, String str2, List list, E0 e02, int i10) {
        this.f14082a = str;
        this.f14083b = str2;
        this.f14084c = list;
        this.f14085d = e02;
        this.f14086e = i10;
    }

    public final boolean equals(Object obj) {
        String str;
        E0 e02;
        if (obj == this) {
            return true;
        }
        if (obj instanceof E0) {
            Y y6 = (Y) ((E0) obj);
            E0 e03 = y6.f14085d;
            String str2 = y6.f14083b;
            if (this.f14082a.equals(y6.f14082a) && ((str = this.f14083b) != null ? str.equals(str2) : str2 == null) && this.f14084c.equals(y6.f14084c) && ((e02 = this.f14085d) != null ? e02.equals(e03) : e03 == null) && this.f14086e == y6.f14086e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f14082a.hashCode() ^ 1000003) * 1000003;
        String str = this.f14083b;
        int hashCode2 = (((hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f14084c.hashCode()) * 1000003;
        E0 e02 = this.f14085d;
        return ((hashCode2 ^ (e02 != null ? e02.hashCode() : 0)) * 1000003) ^ this.f14086e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Exception{type=");
        sb2.append(this.f14082a);
        sb2.append(", reason=");
        sb2.append(this.f14083b);
        sb2.append(", frames=");
        sb2.append(this.f14084c);
        sb2.append(", causedBy=");
        sb2.append(this.f14085d);
        sb2.append(", overflowCount=");
        return Rh.C.k(this.f14086e, "}", sb2);
    }
}
