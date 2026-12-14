package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: com.google.android.gms.internal.measurement.r0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2284r0 implements Iterable, G2, C2 {

    /* renamed from: a, reason: collision with root package name */
    public final TreeMap f30393a;

    /* renamed from: b, reason: collision with root package name */
    public final TreeMap f30394b;

    public C2284r0() {
        this.f30393a = new TreeMap();
        this.f30394b = new TreeMap();
    }

    public final Iterator A() {
        return this.f30393a.keySet().iterator();
    }

    public final int B() {
        TreeMap treeMap = this.f30393a;
        if (treeMap.isEmpty()) {
            return 0;
        }
        return ((Integer) treeMap.lastKey()).intValue() + 1;
    }

    public final G2 D(int i10) {
        G2 g22;
        if (i10 < B()) {
            return (!F(i10) || (g22 = (G2) this.f30393a.get(Integer.valueOf(i10))) == null) ? G2.f29674n0 : g22;
        }
        throw new IndexOutOfBoundsException("Attempting to get element outside of current array");
    }

    public final void E(int i10, G2 g22) {
        if (i10 > 32468) {
            throw new IllegalStateException("Array too large");
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException(A.B.j(i10, "Out of bounds index: ", new StringBuilder(String.valueOf(i10).length() + 21)));
        }
        TreeMap treeMap = this.f30393a;
        if (g22 == null) {
            treeMap.remove(Integer.valueOf(i10));
        } else {
            treeMap.put(Integer.valueOf(i10), g22);
        }
    }

    public final boolean F(int i10) {
        if (i10 >= 0) {
            TreeMap treeMap = this.f30393a;
            if (i10 <= ((Integer) treeMap.lastKey()).intValue()) {
                return treeMap.containsKey(Integer.valueOf(i10));
            }
        }
        throw new IndexOutOfBoundsException(A.B.j(i10, "Out of bounds index: ", new StringBuilder(String.valueOf(i10).length() + 21)));
    }

    public final void G(int i10) {
        TreeMap treeMap = this.f30393a;
        int intValue = ((Integer) treeMap.lastKey()).intValue();
        if (i10 > intValue || i10 < 0) {
            return;
        }
        treeMap.remove(Integer.valueOf(i10));
        if (i10 == intValue) {
            int i11 = i10 - 1;
            Integer valueOf = Integer.valueOf(i11);
            if (treeMap.containsKey(valueOf) || i11 < 0) {
                return;
            }
            treeMap.put(valueOf, G2.f29674n0);
            return;
        }
        while (true) {
            i10++;
            if (i10 > ((Integer) treeMap.lastKey()).intValue()) {
                return;
            }
            Integer valueOf2 = Integer.valueOf(i10);
            G2 g22 = (G2) treeMap.get(valueOf2);
            if (g22 != null) {
                treeMap.put(Integer.valueOf(i10 - 1), g22);
                treeMap.remove(valueOf2);
            }
        }
    }

    public final String H(String str) {
        String str2;
        StringBuilder sb2 = new StringBuilder();
        if (!this.f30393a.isEmpty()) {
            int i10 = 0;
            while (true) {
                str2 = str == null ? "" : str;
                if (i10 >= B()) {
                    break;
                }
                G2 D10 = D(i10);
                sb2.append(str2);
                if (!(D10 instanceof K2) && !(D10 instanceof E2)) {
                    sb2.append(D10.c());
                }
                i10++;
            }
            sb2.delete(0, str2.length());
        }
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final Boolean a() {
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final String c() {
        return H(",");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2284r0)) {
            return false;
        }
        C2284r0 c2284r0 = (C2284r0) obj;
        if (B() != c2284r0.B()) {
            return false;
        }
        TreeMap treeMap = this.f30393a;
        if (treeMap.isEmpty()) {
            return c2284r0.f30393a.isEmpty();
        }
        for (int intValue = ((Integer) treeMap.firstKey()).intValue(); intValue <= ((Integer) treeMap.lastKey()).intValue(); intValue++) {
            if (!D(intValue).equals(c2284r0.D(intValue))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final Double f() {
        TreeMap treeMap = this.f30393a;
        return treeMap.size() == 1 ? D(0).f() : treeMap.size() <= 0 ? Double.valueOf(0.0d) : Double.valueOf(Double.NaN);
    }

    public final int hashCode() {
        return this.f30393a.hashCode() * 31;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new I2(2, this);
    }

    @Override // com.google.android.gms.internal.measurement.C2
    public final G2 r(String str) {
        G2 g22;
        return "length".equals(str) ? new C2305t1(Double.valueOf(B())) : (!x(str) || (g22 = (G2) this.f30394b.get(str)) == null) ? G2.f29674n0 : g22;
    }

    @Override // com.google.android.gms.internal.measurement.C2
    public final void s(String str, G2 g22) {
        TreeMap treeMap = this.f30394b;
        if (g22 == null) {
            treeMap.remove(str);
        } else {
            treeMap.put(str, g22);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x02e5, code lost:
    
        if (Cm.l.P(r7, r2, (com.google.android.gms.internal.measurement.F2) r0, java.lang.Boolean.FALSE, java.lang.Boolean.TRUE).B() == r7.B()) goto L169;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x05e9  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x061d  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0746  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0754  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x07bd  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0825  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x083d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01f7  */
    @Override // com.google.android.gms.internal.measurement.G2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.internal.measurement.G2 t(java.lang.String r38, B.V0 r39, java.util.ArrayList r40) {
        /*
            Method dump skipped, instructions count: 2200
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C2284r0.t(java.lang.String, B.V0, java.util.ArrayList):com.google.android.gms.internal.measurement.G2");
    }

    public final String toString() {
        return H(",");
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final Iterator w() {
        return new L(this, this.f30393a.keySet().iterator(), this.f30394b.keySet().iterator());
    }

    @Override // com.google.android.gms.internal.measurement.C2
    public final boolean x(String str) {
        return "length".equals(str) || this.f30394b.containsKey(str);
    }

    @Override // com.google.android.gms.internal.measurement.G2
    public final G2 y() {
        C2284r0 c2284r0 = new C2284r0();
        for (Map.Entry entry : this.f30393a.entrySet()) {
            boolean z5 = entry.getValue() instanceof C2;
            TreeMap treeMap = c2284r0.f30393a;
            if (z5) {
                treeMap.put((Integer) entry.getKey(), (G2) entry.getValue());
            } else {
                treeMap.put((Integer) entry.getKey(), ((G2) entry.getValue()).y());
            }
        }
        return c2284r0;
    }

    public final List z() {
        ArrayList arrayList = new ArrayList(B());
        for (int i10 = 0; i10 < B(); i10++) {
            arrayList.add(D(i10));
        }
        return arrayList;
    }

    public C2284r0(List list) {
        this();
        if (list != null) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                E(i10, (G2) list.get(i10));
            }
        }
    }
}
