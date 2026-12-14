package androidx.recyclerview.widget;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ExecutorService;

/* renamed from: androidx.recyclerview.widget.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC1356c {

    /* renamed from: b, reason: collision with root package name */
    public static ExecutorService f22218b;

    /* renamed from: a, reason: collision with root package name */
    public static final Object f22217a = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static final C1384q f22219c = new C1384q(0);

    public static C1389t a(r rVar) {
        int i10;
        C1392w c1392w;
        int i11;
        C1391v c1391v;
        int i12;
        int i13;
        C1392w c1392w2;
        C1392w c1392w3;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int oldListSize = rVar.getOldListSize();
        int newListSize = rVar.getNewListSize();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        C1391v c1391v2 = new C1391v();
        int i23 = 0;
        c1391v2.f22319a = 0;
        c1391v2.f22320b = oldListSize;
        c1391v2.f22321c = 0;
        c1391v2.f22322d = newListSize;
        arrayList2.add(c1391v2);
        int i24 = oldListSize + newListSize;
        int i25 = 1;
        int i26 = (((i24 + 1) / 2) * 2) + 1;
        int[] iArr = new int[i26];
        int i27 = i26 / 2;
        int[] iArr2 = new int[i26];
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            C1391v c1391v3 = (C1391v) arrayList2.remove(arrayList2.size() - i25);
            if (c1391v3.b() >= i25 && c1391v3.a() >= i25) {
                int a2 = ((c1391v3.a() + c1391v3.b()) + i25) / 2;
                int i28 = i25 + i27;
                iArr[i28] = c1391v3.f22319a;
                iArr2[i28] = c1391v3.f22320b;
                int i29 = i23;
                while (i29 < a2) {
                    int i30 = Math.abs(c1391v3.b() - c1391v3.a()) % 2 == i25 ? i25 : i23;
                    int b7 = c1391v3.b() - c1391v3.a();
                    int i31 = -i29;
                    int i32 = i31;
                    while (true) {
                        if (i32 > i29) {
                            i12 = i23;
                            i10 = i27;
                            i13 = a2;
                            c1392w2 = null;
                            break;
                        }
                        if (i32 == i31 || (i32 != i29 && iArr[i32 + 1 + i27] > iArr[(i32 - 1) + i27])) {
                            i18 = iArr[i32 + 1 + i27];
                            i19 = i18;
                        } else {
                            i18 = iArr[(i32 - 1) + i27];
                            i19 = i18 + 1;
                        }
                        i10 = i27;
                        int i33 = ((i19 - c1391v3.f22319a) + c1391v3.f22321c) - i32;
                        if (i29 == 0 || i19 != i18) {
                            i20 = i19;
                            i21 = i33;
                        } else {
                            i20 = i19;
                            i21 = i33 - 1;
                        }
                        int i34 = i32;
                        int i35 = i33;
                        int i36 = i20;
                        i13 = a2;
                        while (i36 < c1391v3.f22320b && i35 < c1391v3.f22322d && rVar.areItemsTheSame(i36, i35)) {
                            i36++;
                            i35++;
                        }
                        iArr[i34 + i10] = i36;
                        if (i30 != 0) {
                            int i37 = b7 - i34;
                            i22 = i30;
                            if (i37 >= i31 + 1 && i37 <= i29 - 1 && iArr2[i37 + i10] <= i36) {
                                c1392w2 = new C1392w();
                                c1392w2.f22331a = i18;
                                c1392w2.f22332b = i21;
                                c1392w2.f22333c = i36;
                                c1392w2.f22334d = i35;
                                i12 = 0;
                                c1392w2.f22335e = false;
                                break;
                            }
                        } else {
                            i22 = i30;
                        }
                        i32 = i34 + 2;
                        i23 = 0;
                        i27 = i10;
                        a2 = i13;
                        i30 = i22;
                    }
                    if (c1392w2 != null) {
                        c1392w = c1392w2;
                        break;
                    }
                    int i38 = (c1391v3.b() - c1391v3.a()) % 2 == 0 ? 1 : i12;
                    int b8 = c1391v3.b() - c1391v3.a();
                    int i39 = i31;
                    while (true) {
                        if (i39 > i29) {
                            c1392w3 = null;
                            break;
                        }
                        if (i39 == i31 || (i39 != i29 && iArr2[i39 + 1 + i10] < iArr2[(i39 - 1) + i10])) {
                            i14 = iArr2[i39 + 1 + i10];
                            i15 = i14;
                        } else {
                            i14 = iArr2[(i39 - 1) + i10];
                            i15 = i14 - 1;
                        }
                        int i40 = c1391v3.f22322d - ((c1391v3.f22320b - i15) - i39);
                        int i41 = (i29 == 0 || i15 != i14) ? i40 : i40 + 1;
                        int i42 = i38;
                        while (i15 > c1391v3.f22319a && i40 > c1391v3.f22321c) {
                            i16 = b8;
                            if (!rVar.areItemsTheSame(i15 - 1, i40 - 1)) {
                                break;
                            }
                            i15--;
                            i40--;
                            b8 = i16;
                        }
                        i16 = b8;
                        iArr2[i39 + i10] = i15;
                        if (i42 != 0 && (i17 = i16 - i39) >= i31 && i17 <= i29 && iArr[i17 + i10] >= i15) {
                            c1392w3 = new C1392w();
                            c1392w3.f22331a = i15;
                            c1392w3.f22332b = i40;
                            c1392w3.f22333c = i14;
                            c1392w3.f22334d = i41;
                            c1392w3.f22335e = true;
                            break;
                        }
                        i39 += 2;
                        i38 = i42;
                        b8 = i16;
                    }
                    if (c1392w3 != null) {
                        c1392w = c1392w3;
                        break;
                    }
                    i29++;
                    i27 = i10;
                    a2 = i13;
                    i25 = 1;
                    i23 = 0;
                }
            }
            i10 = i27;
            c1392w = null;
            if (c1392w != null) {
                if (c1392w.a() > 0) {
                    int i43 = c1392w.f22334d;
                    int i44 = c1392w.f22332b;
                    int i45 = i43 - i44;
                    int i46 = c1392w.f22333c;
                    int i47 = c1392w.f22331a;
                    int i48 = i46 - i47;
                    arrayList.add(i45 != i48 ? c1392w.f22335e ? new C1387s(i47, i44, c1392w.a()) : i45 > i48 ? new C1387s(i47, i44 + 1, c1392w.a()) : new C1387s(i47 + 1, i44, c1392w.a()) : new C1387s(i47, i44, i48));
                }
                if (arrayList3.isEmpty()) {
                    c1391v = new C1391v();
                    i11 = 1;
                } else {
                    i11 = 1;
                    c1391v = (C1391v) arrayList3.remove(arrayList3.size() - 1);
                }
                c1391v.f22319a = c1391v3.f22319a;
                c1391v.f22321c = c1391v3.f22321c;
                c1391v.f22320b = c1392w.f22331a;
                c1391v.f22322d = c1392w.f22332b;
                arrayList2.add(c1391v);
                c1391v3.f22320b = c1391v3.f22320b;
                c1391v3.f22322d = c1391v3.f22322d;
                c1391v3.f22319a = c1392w.f22333c;
                c1391v3.f22321c = c1392w.f22334d;
                arrayList2.add(c1391v3);
            } else {
                i11 = 1;
                arrayList3.add(c1391v3);
            }
            i27 = i10;
            i25 = i11;
            i23 = 0;
        }
        Collections.sort(arrayList, f22219c);
        return new C1389t(rVar, arrayList, iArr, iArr2);
    }

    public static int b(C0 c0, Y y6, View view, View view2, AbstractC1381o0 abstractC1381o0, boolean z5) {
        if (abstractC1381o0.getChildCount() == 0 || c0.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z5) {
            return Math.abs(abstractC1381o0.getPosition(view) - abstractC1381o0.getPosition(view2)) + 1;
        }
        return Math.min(y6.l(), y6.b(view2) - y6.e(view));
    }

    public static int c(C0 c0, Y y6, View view, View view2, AbstractC1381o0 abstractC1381o0, boolean z5, boolean z6) {
        if (abstractC1381o0.getChildCount() == 0 || c0.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int max = z6 ? Math.max(0, (c0.b() - Math.max(abstractC1381o0.getPosition(view), abstractC1381o0.getPosition(view2))) - 1) : Math.max(0, Math.min(abstractC1381o0.getPosition(view), abstractC1381o0.getPosition(view2)));
        if (z5) {
            return Math.round((max * (Math.abs(y6.b(view2) - y6.e(view)) / (Math.abs(abstractC1381o0.getPosition(view) - abstractC1381o0.getPosition(view2)) + 1))) + (y6.k() - y6.e(view)));
        }
        return max;
    }

    public static int d(C0 c0, Y y6, View view, View view2, AbstractC1381o0 abstractC1381o0, boolean z5) {
        if (abstractC1381o0.getChildCount() == 0 || c0.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z5) {
            return c0.b();
        }
        return (int) (((y6.b(view2) - y6.e(view)) / (Math.abs(abstractC1381o0.getPosition(view) - abstractC1381o0.getPosition(view2)) + 1)) * c0.b());
    }

    public abstract boolean areContentsTheSame(Object obj, Object obj2);

    public abstract boolean areItemsTheSame(Object obj, Object obj2);

    public abstract Object getChangePayload(Object obj, Object obj2);
}
