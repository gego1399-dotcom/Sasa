package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class F2 extends U1 {

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f29654c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f29655d;

    /* renamed from: e, reason: collision with root package name */
    public final B.V0 f29656e;

    public F2(F2 f22) {
        super(f22.f29990a);
        ArrayList arrayList = new ArrayList(f22.f29654c.size());
        this.f29654c = arrayList;
        arrayList.addAll(f22.f29654c);
        ArrayList arrayList2 = new ArrayList(f22.f29655d.size());
        this.f29655d = arrayList2;
        arrayList2.addAll(f22.f29655d);
        this.f29656e = f22.f29656e;
    }

    @Override // com.google.android.gms.internal.measurement.U1
    public final G2 b(B.V0 v02, List list) {
        K2 k22;
        B.V0 O6 = this.f29656e.O();
        M2 m22 = (M2) O6.f1077b;
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f29654c;
            int size = arrayList.size();
            k22 = G2.f29674n0;
            if (i10 >= size) {
                break;
            }
            if (i10 < list.size()) {
                O6.R((String) arrayList.get(i10), ((M2) v02.f1077b).d(v02, (G2) list.get(i10)));
            } else {
                O6.R((String) arrayList.get(i10), k22);
            }
            i10++;
        }
        Iterator it = this.f29655d.iterator();
        while (it.hasNext()) {
            G2 g22 = (G2) it.next();
            G2 d7 = m22.d(O6, g22);
            if (d7 instanceof H2) {
                d7 = m22.d(O6, g22);
            }
            if (d7 instanceof Y0) {
                return ((Y0) d7).f30084a;
            }
        }
        return k22;
    }

    @Override // com.google.android.gms.internal.measurement.U1, com.google.android.gms.internal.measurement.G2
    public final G2 y() {
        return new F2(this);
    }

    public F2(String str, ArrayList arrayList, List list, B.V0 v02) {
        super(str);
        this.f29654c = new ArrayList();
        this.f29656e = v02;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.f29654c.add(((G2) it.next()).c());
            }
        }
        this.f29655d = new ArrayList(list);
    }
}
