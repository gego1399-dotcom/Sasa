package Rd;

import java.util.List;

/* loaded from: classes.dex */
public final class U extends I0 {

    /* renamed from: a, reason: collision with root package name */
    public final List f14061a;

    /* renamed from: b, reason: collision with root package name */
    public final E0 f14062b;

    /* renamed from: c, reason: collision with root package name */
    public final w0 f14063c;

    /* renamed from: d, reason: collision with root package name */
    public final F0 f14064d;

    /* renamed from: e, reason: collision with root package name */
    public final List f14065e;

    public U(List list, Y y6, w0 w0Var, C0790a0 c0790a0, List list2) {
        this.f14061a = list;
        this.f14062b = y6;
        this.f14063c = w0Var;
        this.f14064d = c0790a0;
        this.f14065e = list2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof I0) {
            I0 i02 = (I0) obj;
            List list = this.f14061a;
            if (list != null ? list.equals(((U) i02).f14061a) : ((U) i02).f14061a == null) {
                E0 e02 = this.f14062b;
                if (e02 != null ? e02.equals(((U) i02).f14062b) : ((U) i02).f14062b == null) {
                    w0 w0Var = this.f14063c;
                    if (w0Var != null ? w0Var.equals(((U) i02).f14063c) : ((U) i02).f14063c == null) {
                        U u = (U) i02;
                        if (this.f14064d.equals(u.f14064d) && this.f14065e.equals(u.f14065e)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        List list = this.f14061a;
        int hashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        E0 e02 = this.f14062b;
        int hashCode2 = (hashCode ^ (e02 == null ? 0 : e02.hashCode())) * 1000003;
        w0 w0Var = this.f14063c;
        return (((((w0Var != null ? w0Var.hashCode() : 0) ^ hashCode2) * 1000003) ^ this.f14064d.hashCode()) * 1000003) ^ this.f14065e.hashCode();
    }

    public final String toString() {
        return "Execution{threads=" + this.f14061a + ", exception=" + this.f14062b + ", appExitInfo=" + this.f14063c + ", signal=" + this.f14064d + ", binaries=" + this.f14065e + "}";
    }
}
