package androidx.recyclerview.widget;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* renamed from: androidx.recyclerview.widget.t, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1389t {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f22302a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f22303b;

    /* renamed from: c, reason: collision with root package name */
    public final int[] f22304c;

    /* renamed from: d, reason: collision with root package name */
    public final r f22305d;

    /* renamed from: e, reason: collision with root package name */
    public final int f22306e;

    /* renamed from: f, reason: collision with root package name */
    public final int f22307f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f22308g;

    public C1389t(r rVar, ArrayList arrayList, int[] iArr, int[] iArr2) {
        int i10;
        C1387s c1387s;
        int i11;
        this.f22302a = arrayList;
        this.f22303b = iArr;
        this.f22304c = iArr2;
        Arrays.fill(iArr, 0);
        Arrays.fill(iArr2, 0);
        this.f22305d = rVar;
        int oldListSize = rVar.getOldListSize();
        this.f22306e = oldListSize;
        int newListSize = rVar.getNewListSize();
        this.f22307f = newListSize;
        this.f22308g = true;
        C1387s c1387s2 = arrayList.isEmpty() ? null : (C1387s) arrayList.get(0);
        if (c1387s2 == null || c1387s2.f22299a != 0 || c1387s2.f22300b != 0) {
            arrayList.add(0, new C1387s(0, 0, 0));
        }
        arrayList.add(new C1387s(oldListSize, newListSize, 0));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1387s c1387s3 = (C1387s) it.next();
            for (int i12 = 0; i12 < c1387s3.f22301c; i12++) {
                int i13 = c1387s3.f22299a + i12;
                int i14 = c1387s3.f22300b + i12;
                int i15 = rVar.areContentsTheSame(i13, i14) ? 1 : 2;
                iArr[i13] = (i14 << 4) | i15;
                iArr2[i14] = (i13 << 4) | i15;
            }
        }
        if (this.f22308g) {
            Iterator it2 = arrayList.iterator();
            int i16 = 0;
            while (it2.hasNext()) {
                C1387s c1387s4 = (C1387s) it2.next();
                while (true) {
                    i10 = c1387s4.f22299a;
                    if (i16 < i10) {
                        if (iArr[i16] == 0) {
                            int size = arrayList.size();
                            int i17 = 0;
                            int i18 = 0;
                            while (true) {
                                if (i17 < size) {
                                    c1387s = (C1387s) arrayList.get(i17);
                                    while (true) {
                                        i11 = c1387s.f22300b;
                                        if (i18 < i11) {
                                            if (iArr2[i18] == 0 && rVar.areItemsTheSame(i16, i18)) {
                                                int i19 = rVar.areContentsTheSame(i16, i18) ? 8 : 4;
                                                iArr[i16] = (i18 << 4) | i19;
                                                iArr2[i18] = i19 | (i16 << 4);
                                            } else {
                                                i18++;
                                            }
                                        }
                                    }
                                }
                                i18 = c1387s.f22301c + i11;
                                i17++;
                            }
                        }
                        i16++;
                    }
                }
                i16 = c1387s4.f22301c + i10;
            }
        }
    }

    public static C1390u b(ArrayDeque arrayDeque, int i10, boolean z5) {
        C1390u c1390u;
        Iterator it = arrayDeque.iterator();
        while (true) {
            if (!it.hasNext()) {
                c1390u = null;
                break;
            }
            c1390u = (C1390u) it.next();
            if (c1390u.f22313a == i10 && c1390u.f22315c == z5) {
                it.remove();
                break;
            }
        }
        while (it.hasNext()) {
            C1390u c1390u2 = (C1390u) it.next();
            if (z5) {
                c1390u2.f22314b--;
            } else {
                c1390u2.f22314b++;
            }
        }
        return c1390u;
    }

    public final void a(C1354b c1354b) {
        int[] iArr;
        r rVar;
        int i10;
        int i11;
        ArrayList arrayList;
        C1389t c1389t = this;
        C1366h c1366h = new C1366h(c1354b);
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList2 = c1389t.f22302a;
        boolean z5 = true;
        int size = arrayList2.size() - 1;
        int i12 = c1389t.f22306e;
        int i13 = c1389t.f22307f;
        int i14 = i12;
        while (size >= 0) {
            C1387s c1387s = (C1387s) arrayList2.get(size);
            int i15 = c1387s.f22299a;
            int i16 = c1387s.f22301c;
            int i17 = i15 + i16;
            int i18 = c1387s.f22300b;
            int i19 = i18 + i16;
            while (true) {
                iArr = c1389t.f22303b;
                rVar = c1389t.f22305d;
                boolean z6 = z5;
                i10 = 0;
                if (i14 <= i17) {
                    break;
                }
                i14--;
                int i20 = iArr[i14];
                if ((i20 & 12) != 0) {
                    arrayList = arrayList2;
                    int i21 = i20 >> 4;
                    C1390u b7 = b(arrayDeque, i21, false);
                    if (b7 != null) {
                        int i22 = (i12 - b7.f22314b) - 1;
                        c1366h.d(i14, i22);
                        if ((i20 & 4) != 0) {
                            c1366h.c(i22, z6 ? 1 : 0, rVar.getChangePayload(i14, i21));
                        }
                    } else {
                        arrayDeque.add(new C1390u(i14, (i12 - i14) - (z6 ? 1 : 0), z6));
                    }
                } else {
                    arrayList = arrayList2;
                    c1366h.b(i14, z6 ? 1 : 0);
                    i12--;
                }
                arrayList2 = arrayList;
                z5 = true;
            }
            ArrayList arrayList3 = arrayList2;
            while (i13 > i19) {
                i13--;
                int i23 = c1389t.f22304c[i13];
                if ((i23 & 12) != 0) {
                    int i24 = i23 >> 4;
                    C1390u b8 = b(arrayDeque, i24, true);
                    if (b8 == null) {
                        arrayDeque.add(new C1390u(i13, i12 - i14, false));
                        i11 = 0;
                    } else {
                        i11 = 0;
                        c1366h.d((i12 - b8.f22314b) - 1, i14);
                        if ((i23 & 4) != 0) {
                            c1366h.c(i14, 1, rVar.getChangePayload(i24, i13));
                        }
                    }
                } else {
                    i11 = i10;
                    c1366h.a(i14, 1);
                    i12++;
                }
                c1389t = this;
                i10 = i11;
            }
            int i25 = i18;
            int i26 = i15;
            while (i10 < i16) {
                if ((iArr[i26] & 15) == 2) {
                    c1366h.c(i26, 1, rVar.getChangePayload(i26, i25));
                }
                i26++;
                i25++;
                i10++;
            }
            size--;
            c1389t = this;
            z5 = true;
            i13 = i18;
            i14 = i15;
            arrayList2 = arrayList3;
        }
        c1366h.e();
    }
}
