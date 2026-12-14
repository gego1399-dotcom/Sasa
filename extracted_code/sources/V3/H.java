package V3;

import al.C1208a;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import vi.C5066c;

/* loaded from: classes3.dex */
public class H extends E implements Iterable, Lj.a {
    public static final /* synthetic */ int n = 0;

    /* renamed from: j, reason: collision with root package name */
    public final y.V f16591j;

    /* renamed from: k, reason: collision with root package name */
    public int f16592k;

    /* renamed from: l, reason: collision with root package name */
    public String f16593l;
    public String m;

    public H(K k10) {
        super(k10);
        this.f16591j = new y.V(0);
    }

    @Override // V3.E
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof H) || !super.equals(obj)) {
            return false;
        }
        y.V v10 = this.f16591j;
        int f6 = v10.f();
        H h6 = (H) obj;
        y.V v11 = h6.f16591j;
        if (f6 != v11.f() || this.f16592k != h6.f16592k) {
            return false;
        }
        Iterator it = ((C1208a) al.m.a2(new R1.Y(7, v10))).iterator();
        while (it.hasNext()) {
            E e10 = (E) it.next();
            if (!Intrinsics.areEqual(e10, v11.c(e10.f16579f))) {
                return false;
            }
        }
        return true;
    }

    @Override // V3.E
    public final int hashCode() {
        int i10 = this.f16592k;
        y.V v10 = this.f16591j;
        int f6 = v10.f();
        for (int i11 = 0; i11 < f6; i11++) {
            i10 = (((i10 * 31) + v10.d(i11)) * 31) + ((E) v10.g(i11)).hashCode();
        }
        return i10;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new G(this);
    }

    @Override // V3.E
    public final C n(C5066c c5066c) {
        return w(c5066c, false, this);
    }

    public final E s(String route, boolean z5) {
        Object obj;
        H h6;
        Intrinsics.d(route, "route");
        y.V v10 = this.f16591j;
        Intrinsics.d(v10, "<this>");
        Iterator it = ((C1208a) al.m.a2(new R1.Y(7, v10))).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            E e10 = (E) obj;
            if (kotlin.text.p.e1(e10.f16580g, route, false) || e10.r(route) != null) {
                break;
            }
        }
        E e11 = (E) obj;
        if (e11 != null) {
            return e11;
        }
        if (!z5 || (h6 = this.f16575b) == null) {
            return null;
        }
        Intrinsics.checkNotNull(h6);
        if (StringsKt.G1(route)) {
            return null;
        }
        return h6.s(route, true);
    }

    public final E t(int i10, H h6, boolean z5, E e10) {
        y.V v10 = this.f16591j;
        E e11 = (E) v10.c(i10);
        if (e10 != null) {
            if (Intrinsics.areEqual(e11, e10) && Intrinsics.areEqual(e11.f16575b, e10.f16575b)) {
                return e11;
            }
            e11 = null;
        } else if (e11 != null) {
            return e11;
        }
        if (z5) {
            Iterator it = ((C1208a) al.m.a2(new R1.Y(7, v10))).iterator();
            while (true) {
                if (!it.hasNext()) {
                    e11 = null;
                    break;
                }
                E e12 = (E) it.next();
                e11 = (!(e12 instanceof H) || Intrinsics.areEqual(e12, h6)) ? null : ((H) e12).t(i10, this, true, e10);
                if (e11 != null) {
                    break;
                }
            }
        }
        if (e11 != null) {
            return e11;
        }
        H h10 = this.f16575b;
        if (h10 == null || Intrinsics.areEqual(h10, h6)) {
            return null;
        }
        H h11 = this.f16575b;
        Intrinsics.checkNotNull(h11);
        return h11.t(i10, this, z5, e10);
    }

    @Override // V3.E
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        String str = this.m;
        E s6 = (str == null || StringsKt.G1(str)) ? null : s(str, true);
        if (s6 == null) {
            s6 = t(this.f16592k, this, false, null);
        }
        sb2.append(" startDestination=");
        if (s6 == null) {
            String str2 = this.m;
            if (str2 != null) {
                sb2.append(str2);
            } else {
                String str3 = this.f16593l;
                if (str3 != null) {
                    sb2.append(str3);
                } else {
                    sb2.append("0x" + Integer.toHexString(this.f16592k));
                }
            }
        } else {
            sb2.append("{");
            sb2.append(s6.toString());
            sb2.append("}");
        }
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "sb.toString()");
        return sb3;
    }

    public final C w(C5066c c5066c, boolean z5, H lastVisited) {
        C c2;
        Intrinsics.d(lastVisited, "lastVisited");
        C n3 = super.n(c5066c);
        ArrayList arrayList = new ArrayList();
        G g8 = new G(this);
        while (true) {
            if (!g8.hasNext()) {
                break;
            }
            E e10 = (E) g8.next();
            c2 = Intrinsics.areEqual(e10, lastVisited) ? null : e10.n(c5066c);
            if (c2 != null) {
                arrayList.add(c2);
            }
        }
        C c4 = (C) CollectionsKt.a0(arrayList);
        H h6 = this.f16575b;
        if (h6 != null && z5 && !Intrinsics.areEqual(h6, lastVisited)) {
            c2 = h6.w(c5066c, true, this);
        }
        return (C) CollectionsKt.a0(CollectionsKt.Y(n3, c4, c2));
    }

    public final C x(String str, boolean z5, H lastVisited) {
        C c2;
        Intrinsics.d(lastVisited, "lastVisited");
        C r5 = r(str);
        ArrayList arrayList = new ArrayList();
        G g8 = new G(this);
        while (true) {
            if (!g8.hasNext()) {
                break;
            }
            E e10 = (E) g8.next();
            c2 = Intrinsics.areEqual(e10, lastVisited) ? null : e10 instanceof H ? ((H) e10).x(str, false, this) : e10.r(str);
            if (c2 != null) {
                arrayList.add(c2);
            }
        }
        C c4 = (C) CollectionsKt.a0(arrayList);
        H h6 = this.f16575b;
        if (h6 != null && z5 && !Intrinsics.areEqual(h6, lastVisited)) {
            c2 = h6.x(str, true, this);
        }
        return (C) CollectionsKt.a0(CollectionsKt.Y(r5, c4, c2));
    }

    public final void y(String str) {
        int hashCode;
        if (str == null) {
            hashCode = 0;
        } else {
            if (Intrinsics.areEqual(str, this.f16580g)) {
                throw new IllegalArgumentException(("Start destination " + str + " cannot use the same route as the graph " + this).toString());
            }
            if (StringsKt.G1(str)) {
                throw new IllegalArgumentException("Cannot have an empty start destination route");
            }
            hashCode = "android-app://androidx.navigation/".concat(str).hashCode();
        }
        this.f16592k = hashCode;
        this.m = str;
    }
}
