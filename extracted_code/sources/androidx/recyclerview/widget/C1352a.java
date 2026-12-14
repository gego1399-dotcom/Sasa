package androidx.recyclerview.widget;

/* renamed from: androidx.recyclerview.widget.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1352a {

    /* renamed from: a, reason: collision with root package name */
    public int f22206a;

    /* renamed from: b, reason: collision with root package name */
    public int f22207b;

    /* renamed from: c, reason: collision with root package name */
    public Object f22208c;

    /* renamed from: d, reason: collision with root package name */
    public int f22209d;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof C1352a)) {
                return false;
            }
            C1352a c1352a = (C1352a) obj;
            int i10 = this.f22206a;
            if (i10 != c1352a.f22206a) {
                return false;
            }
            if (i10 != 8 || Math.abs(this.f22209d - this.f22207b) != 1 || this.f22209d != c1352a.f22207b || this.f22207b != c1352a.f22209d) {
                if (this.f22209d != c1352a.f22209d || this.f22207b != c1352a.f22207b) {
                    return false;
                }
                Object obj2 = this.f22208c;
                if (obj2 != null) {
                    if (!obj2.equals(c1352a.f22208c)) {
                        return false;
                    }
                } else if (c1352a.f22208c != null) {
                    return false;
                }
            }
        }
        return true;
    }

    public final int hashCode() {
        return (((this.f22206a * 31) + this.f22207b) * 31) + this.f22209d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("[");
        int i10 = this.f22206a;
        sb2.append(i10 != 1 ? i10 != 2 ? i10 != 4 ? i10 != 8 ? "??" : "mv" : "up" : "rm" : "add");
        sb2.append(",s:");
        sb2.append(this.f22207b);
        sb2.append("c:");
        sb2.append(this.f22209d);
        sb2.append(",p:");
        sb2.append(this.f22208c);
        sb2.append("]");
        return sb2.toString();
    }
}
