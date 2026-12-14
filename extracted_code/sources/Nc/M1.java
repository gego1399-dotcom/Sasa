package nc;

import com.google.android.gms.internal.measurement.C2338w4;
import com.google.android.gms.internal.measurement.C2348x4;
import com.google.android.gms.internal.measurement.C4;
import com.google.android.gms.internal.measurement.D4;
import com.google.android.gms.internal.measurement.P4;
import com.google.android.gms.internal.measurement.Q4;
import com.google.android.gms.internal.measurement.R4;
import com.google.android.gms.internal.measurement.S4;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import y.C5259b;
import y.C5263f;

/* loaded from: classes3.dex */
public final class M1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f52385a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f52386b;

    /* renamed from: c, reason: collision with root package name */
    public final Q4 f52387c;

    /* renamed from: d, reason: collision with root package name */
    public final BitSet f52388d;

    /* renamed from: e, reason: collision with root package name */
    public final BitSet f52389e;

    /* renamed from: f, reason: collision with root package name */
    public final C5263f f52390f;

    /* renamed from: g, reason: collision with root package name */
    public final C5263f f52391g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C4371c f52392h;

    public M1(C4371c c4371c, String str, Q4 q42, BitSet bitSet, BitSet bitSet2, C5263f c5263f, C5263f c5263f2) {
        this.f52392h = c4371c;
        this.f52385a = str;
        this.f52388d = bitSet;
        this.f52389e = bitSet2;
        this.f52390f = c5263f;
        this.f52391g = new C5263f(0);
        Iterator it = ((C5259b) c5263f2.keySet()).iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            ArrayList arrayList = new ArrayList();
            arrayList.add((Long) c5263f2.get(num));
            this.f52391g.put(num, arrayList);
        }
        this.f52386b = false;
        this.f52387c = q42;
    }

    public final void a(V3.F f6) {
        int d7 = f6.d();
        if (((Boolean) f6.f16584c) != null) {
            this.f52389e.set(d7, true);
        }
        Boolean bool = (Boolean) f6.f16585d;
        if (bool != null) {
            this.f52388d.set(d7, bool.booleanValue());
        }
        if (((Long) f6.f16586e) != null) {
            Integer valueOf = Integer.valueOf(d7);
            C5263f c5263f = this.f52390f;
            Long l10 = (Long) c5263f.get(valueOf);
            long longValue = ((Long) f6.f16586e).longValue() / 1000;
            if (l10 == null || longValue > l10.longValue()) {
                c5263f.put(valueOf, Long.valueOf(longValue));
            }
        }
        if (((Long) f6.f16587f) != null) {
            Integer valueOf2 = Integer.valueOf(d7);
            C5263f c5263f2 = this.f52391g;
            List list = (List) c5263f2.get(valueOf2);
            if (list == null) {
                list = new ArrayList();
                c5263f2.put(valueOf2, list);
            }
            if (f6.e()) {
                list.clear();
            }
            com.google.android.gms.internal.measurement.H1.a();
            C4390i0 c4390i0 = (C4390i0) this.f52392h.f50144b;
            C4380f c4380f = c4390i0.f52671e;
            C4425y c4425y = AbstractC4427z.f52904F0;
            String str = this.f52385a;
            if (c4380f.M(str, c4425y) && f6.f()) {
                list.clear();
            }
            com.google.android.gms.internal.measurement.H1.a();
            if (!c4390i0.f52671e.M(str, c4425y)) {
                list.add(Long.valueOf(((Long) f6.f16587f).longValue() / 1000));
                return;
            }
            Long valueOf3 = Long.valueOf(((Long) f6.f16587f).longValue() / 1000);
            if (list.contains(valueOf3)) {
                return;
            }
            list.add(valueOf3);
        }
    }

    public final C2348x4 b(int i10) {
        ArrayList arrayList;
        List list;
        C2338w4 z5 = C2348x4.z();
        z5.c();
        ((C2348x4) z5.f30299b).A(i10);
        z5.c();
        ((C2348x4) z5.f30299b).D(this.f52386b);
        Q4 q42 = this.f52387c;
        if (q42 != null) {
            z5.c();
            ((C2348x4) z5.f30299b).C(q42);
        }
        P4 A9 = Q4.A();
        ArrayList h02 = H1.h0(this.f52388d);
        A9.c();
        ((Q4) A9.f30299b).E(h02);
        ArrayList h03 = H1.h0(this.f52389e);
        A9.c();
        ((Q4) A9.f30299b).C(h03);
        C5263f c5263f = this.f52390f;
        if (c5263f == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(c5263f.f57902c);
            Iterator it = ((C5259b) c5263f.keySet()).iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                int intValue = num.intValue();
                Long l10 = (Long) c5263f.get(num);
                if (l10 != null) {
                    C4 w6 = D4.w();
                    w6.c();
                    ((D4) w6.f30299b).x(intValue);
                    long longValue = l10.longValue();
                    w6.c();
                    ((D4) w6.f30299b).y(longValue);
                    arrayList2.add((D4) w6.f());
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            A9.c();
            ((Q4) A9.f30299b).G(arrayList);
        }
        C5263f c5263f2 = this.f52391g;
        if (c5263f2 == null) {
            list = Collections.EMPTY_LIST;
        } else {
            ArrayList arrayList3 = new ArrayList(c5263f2.f57902c);
            Iterator it2 = ((C5259b) c5263f2.keySet()).iterator();
            while (it2.hasNext()) {
                Integer num2 = (Integer) it2.next();
                R4 x10 = S4.x();
                int intValue2 = num2.intValue();
                x10.c();
                ((S4) x10.f30299b).y(intValue2);
                List list2 = (List) c5263f2.get(num2);
                if (list2 != null) {
                    Collections.sort(list2);
                    x10.c();
                    ((S4) x10.f30299b).z(list2);
                }
                arrayList3.add((S4) x10.f());
            }
            list = arrayList3;
        }
        A9.c();
        ((Q4) A9.f30299b).I(list);
        z5.c();
        ((C2348x4) z5.f30299b).B((Q4) A9.f());
        return (C2348x4) z5.f();
    }

    public M1(C4371c c4371c, String str) {
        this.f52392h = c4371c;
        this.f52385a = str;
        this.f52386b = true;
        this.f52388d = new BitSet();
        this.f52389e = new BitSet();
        this.f52390f = new C5263f(0);
        this.f52391g = new C5263f(0);
    }
}
