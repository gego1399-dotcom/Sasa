package Rd;

import java.util.List;

/* loaded from: classes.dex */
public final class T extends K0 {

    /* renamed from: a, reason: collision with root package name */
    public final I0 f14054a;

    /* renamed from: b, reason: collision with root package name */
    public final List f14055b;

    /* renamed from: c, reason: collision with root package name */
    public final List f14056c;

    /* renamed from: d, reason: collision with root package name */
    public final Boolean f14057d;

    /* renamed from: e, reason: collision with root package name */
    public final J0 f14058e;

    /* renamed from: f, reason: collision with root package name */
    public final List f14059f;

    /* renamed from: g, reason: collision with root package name */
    public final int f14060g;

    public T(I0 i02, List list, List list2, Boolean bool, J0 j02, List list3, int i10) {
        this.f14054a = i02;
        this.f14055b = list;
        this.f14056c = list2;
        this.f14057d = bool;
        this.f14058e = j02;
        this.f14059f = list3;
        this.f14060g = i10;
    }

    public final boolean equals(Object obj) {
        List list;
        List list2;
        Boolean bool;
        J0 j02;
        List list3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof K0) {
            T t9 = (T) ((K0) obj);
            List list4 = t9.f14059f;
            J0 j03 = t9.f14058e;
            Boolean bool2 = t9.f14057d;
            List list5 = t9.f14056c;
            List list6 = t9.f14055b;
            if (this.f14054a.equals(t9.f14054a) && ((list = this.f14055b) != null ? list.equals(list6) : list6 == null) && ((list2 = this.f14056c) != null ? list2.equals(list5) : list5 == null) && ((bool = this.f14057d) != null ? bool.equals(bool2) : bool2 == null) && ((j02 = this.f14058e) != null ? j02.equals(j03) : j03 == null) && ((list3 = this.f14059f) != null ? list3.equals(list4) : list4 == null) && this.f14060g == t9.f14060g) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f14054a.hashCode() ^ 1000003) * 1000003;
        List list = this.f14055b;
        int hashCode2 = (hashCode ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List list2 = this.f14056c;
        int hashCode3 = (hashCode2 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        Boolean bool = this.f14057d;
        int hashCode4 = (hashCode3 ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        J0 j02 = this.f14058e;
        int hashCode5 = (hashCode4 ^ (j02 == null ? 0 : j02.hashCode())) * 1000003;
        List list3 = this.f14059f;
        return ((hashCode5 ^ (list3 != null ? list3.hashCode() : 0)) * 1000003) ^ this.f14060g;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Application{execution=");
        sb2.append(this.f14054a);
        sb2.append(", customAttributes=");
        sb2.append(this.f14055b);
        sb2.append(", internalKeys=");
        sb2.append(this.f14056c);
        sb2.append(", background=");
        sb2.append(this.f14057d);
        sb2.append(", currentProcessDetails=");
        sb2.append(this.f14058e);
        sb2.append(", appProcessDetails=");
        sb2.append(this.f14059f);
        sb2.append(", uiOrientation=");
        return Rh.C.k(this.f14060g, "}", sb2);
    }
}
