package df;

import af.C1151a;
import cf.C1602a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final C1151a f42470a;

    /* renamed from: b, reason: collision with root package name */
    public final int f42471b;

    /* renamed from: c, reason: collision with root package name */
    public LinkedHashSet f42472c;

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f42473d;

    public b(C1151a c1151a) {
        this.f42470a = c1151a;
        this.f42471b = 0;
    }

    public final void a(double d7, double d8, InterfaceC2964a interfaceC2964a) {
        int i10;
        ArrayList arrayList = this.f42473d;
        C1151a c1151a = this.f42470a;
        if (arrayList != null) {
            double d10 = c1151a.f19939f;
            double d11 = c1151a.f19938e;
            if (d8 < d10) {
                if (d7 < d11) {
                    Intrinsics.checkNotNull(arrayList);
                    ((b) arrayList.get(0)).a(d7, d8, interfaceC2964a);
                    return;
                } else {
                    Intrinsics.checkNotNull(arrayList);
                    ((b) arrayList.get(1)).a(d7, d8, interfaceC2964a);
                    return;
                }
            }
            if (d7 < d11) {
                Intrinsics.checkNotNull(arrayList);
                ((b) arrayList.get(2)).a(d7, d8, interfaceC2964a);
                return;
            } else {
                Intrinsics.checkNotNull(arrayList);
                ((b) arrayList.get(3)).a(d7, d8, interfaceC2964a);
                return;
            }
        }
        if (this.f42472c == null) {
            this.f42472c = new LinkedHashSet();
        }
        LinkedHashSet linkedHashSet = this.f42472c;
        Intrinsics.checkNotNull(linkedHashSet);
        linkedHashSet.add(interfaceC2964a);
        LinkedHashSet linkedHashSet2 = this.f42472c;
        Intrinsics.checkNotNull(linkedHashSet2);
        if (linkedHashSet2.size() <= 50 || (i10 = this.f42471b) >= 40) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(4);
        this.f42473d = arrayList2;
        Intrinsics.checkNotNull(arrayList2);
        int i11 = i10 + 1;
        arrayList2.add(new b(new C1151a(c1151a.f19934a, c1151a.f19938e, c1151a.f19936c, c1151a.f19939f), i11));
        ArrayList arrayList3 = this.f42473d;
        Intrinsics.checkNotNull(arrayList3);
        arrayList3.add(new b(new C1151a(c1151a.f19938e, c1151a.f19935b, c1151a.f19936c, c1151a.f19939f), i11));
        ArrayList arrayList4 = this.f42473d;
        Intrinsics.checkNotNull(arrayList4);
        arrayList4.add(new b(new C1151a(c1151a.f19934a, c1151a.f19938e, c1151a.f19939f, c1151a.f19937d), i11));
        ArrayList arrayList5 = this.f42473d;
        Intrinsics.checkNotNull(arrayList5);
        arrayList5.add(new b(new C1151a(c1151a.f19938e, c1151a.f19935b, c1151a.f19939f, c1151a.f19937d), i11));
        LinkedHashSet<InterfaceC2964a> linkedHashSet3 = this.f42472c;
        this.f42472c = null;
        if (linkedHashSet3 != null) {
            for (InterfaceC2964a interfaceC2964a2 : linkedHashSet3) {
                a(interfaceC2964a2.a().f23730a, interfaceC2964a2.a().f23731b, interfaceC2964a2);
            }
        }
    }

    public final boolean b(double d7, double d8, Xe.a aVar) {
        ArrayList arrayList = this.f42473d;
        if (arrayList == null) {
            LinkedHashSet linkedHashSet = this.f42472c;
            if (linkedHashSet == null) {
                return false;
            }
            Intrinsics.checkNotNull(linkedHashSet);
            return linkedHashSet.remove(aVar);
        }
        C1151a c1151a = this.f42470a;
        double d10 = c1151a.f19939f;
        double d11 = c1151a.f19938e;
        if (d8 < d10) {
            if (d7 < d11) {
                Intrinsics.checkNotNull(arrayList);
                return ((b) arrayList.get(0)).b(d7, d8, aVar);
            }
            Intrinsics.checkNotNull(arrayList);
            return ((b) arrayList.get(1)).b(d7, d8, aVar);
        }
        if (d7 < d11) {
            Intrinsics.checkNotNull(arrayList);
            return ((b) arrayList.get(2)).b(d7, d8, aVar);
        }
        Intrinsics.checkNotNull(arrayList);
        return ((b) arrayList.get(3)).b(d7, d8, aVar);
    }

    public final void c(C1151a c1151a, ArrayList arrayList) {
        C1151a c1151a2 = this.f42470a;
        if (c1151a2.b(c1151a)) {
            ArrayList arrayList2 = this.f42473d;
            if (arrayList2 != null) {
                Intrinsics.checkNotNull(arrayList2);
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((b) it.next()).c(c1151a, arrayList);
                }
                return;
            }
            LinkedHashSet<InterfaceC2964a> linkedHashSet = this.f42472c;
            if (linkedHashSet != null) {
                if (c1151a2.f19934a >= c1151a.f19934a && c1151a2.f19935b <= c1151a.f19935b && c1151a2.f19936c >= c1151a.f19936c && c1151a2.f19937d <= c1151a.f19937d) {
                    Intrinsics.checkNotNull(linkedHashSet);
                    arrayList.addAll(linkedHashSet);
                    return;
                }
                Intrinsics.checkNotNull(linkedHashSet);
                for (InterfaceC2964a interfaceC2964a : linkedHashSet) {
                    C1602a point = interfaceC2964a.a();
                    Intrinsics.d(point, "point");
                    if (c1151a.a(point.f23730a, point.f23731b)) {
                        arrayList.add(interfaceC2964a);
                    }
                }
            }
        }
    }

    public b(C1151a c1151a, int i10) {
        this.f42470a = c1151a;
        this.f42471b = i10;
    }
}
