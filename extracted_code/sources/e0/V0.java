package e0;

import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import q1.AbstractC4632d;
import q1.C4631c;
import z0.C5367e;

/* loaded from: classes3.dex */
public final class V0 implements Q0.M {

    /* renamed from: a, reason: collision with root package name */
    public final Function1 f43474a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f43475b;

    /* renamed from: c, reason: collision with root package name */
    public final float f43476c;

    /* renamed from: d, reason: collision with root package name */
    public final I.b0 f43477d;

    public V0(Function1 function1, boolean z5, float f6, I.b0 b0Var) {
        this.f43474a = function1;
        this.f43475b = z5;
        this.f43476c = f6;
        this.f43477d = b0Var;
    }

    public final int a(Q0.r rVar, List list, int i10, Function2 function2) {
        Object obj;
        int i11;
        int i12;
        Object obj2;
        int i13;
        Object obj3;
        Object obj4;
        int i14;
        Object obj5;
        int i15;
        Object obj6;
        Object obj7;
        int size = list.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i16);
            if (Intrinsics.areEqual(f0.K.d((Q0.L) obj), "Leading")) {
                break;
            }
            i16++;
        }
        Q0.L l10 = (Q0.L) obj;
        if (l10 != null) {
            i11 = i10 == Integer.MAX_VALUE ? i10 : i10 - l10.I(Integer.MAX_VALUE);
            i12 = ((Number) function2.invoke(l10, Integer.valueOf(i10))).intValue();
        } else {
            i11 = i10;
            i12 = 0;
        }
        int size2 = list.size();
        int i17 = 0;
        while (true) {
            if (i17 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i17);
            if (Intrinsics.areEqual(f0.K.d((Q0.L) obj2), "Trailing")) {
                break;
            }
            i17++;
        }
        Q0.L l11 = (Q0.L) obj2;
        if (l11 != null) {
            int I10 = l11.I(Integer.MAX_VALUE);
            if (i11 != Integer.MAX_VALUE) {
                i11 -= I10;
            }
            i13 = ((Number) function2.invoke(l11, Integer.valueOf(i10))).intValue();
        } else {
            i13 = 0;
        }
        int size3 = list.size();
        int i18 = 0;
        while (true) {
            if (i18 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i18);
            if (Intrinsics.areEqual(f0.K.d((Q0.L) obj3), "Label")) {
                break;
            }
            i18++;
        }
        Object obj8 = (Q0.L) obj3;
        int intValue = obj8 != null ? ((Number) function2.invoke(obj8, Integer.valueOf(q1.s.h(this.f43476c, i11, i10)))).intValue() : 0;
        int size4 = list.size();
        int i19 = 0;
        while (true) {
            if (i19 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i19);
            if (Intrinsics.areEqual(f0.K.d((Q0.L) obj4), "Prefix")) {
                break;
            }
            i19++;
        }
        Q0.L l12 = (Q0.L) obj4;
        if (l12 != null) {
            i14 = ((Number) function2.invoke(l12, Integer.valueOf(i11))).intValue();
            int I11 = l12.I(Integer.MAX_VALUE);
            if (i11 != Integer.MAX_VALUE) {
                i11 -= I11;
            }
        } else {
            i14 = 0;
        }
        int size5 = list.size();
        int i20 = 0;
        while (true) {
            if (i20 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list.get(i20);
            if (Intrinsics.areEqual(f0.K.d((Q0.L) obj5), "Suffix")) {
                break;
            }
            i20++;
        }
        Q0.L l13 = (Q0.L) obj5;
        if (l13 != null) {
            int intValue2 = ((Number) function2.invoke(l13, Integer.valueOf(i11))).intValue();
            int I12 = l13.I(Integer.MAX_VALUE);
            if (i11 != Integer.MAX_VALUE) {
                i11 -= I12;
            }
            i15 = intValue2;
        } else {
            i15 = 0;
        }
        int size6 = list.size();
        for (int i21 = 0; i21 < size6; i21++) {
            Object obj9 = list.get(i21);
            if (Intrinsics.areEqual(f0.K.d((Q0.L) obj9), "TextField")) {
                int intValue3 = ((Number) function2.invoke(obj9, Integer.valueOf(i11))).intValue();
                int size7 = list.size();
                int i22 = 0;
                while (true) {
                    if (i22 >= size7) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i22);
                    if (Intrinsics.areEqual(f0.K.d((Q0.L) obj6), "Hint")) {
                        break;
                    }
                    i22++;
                }
                Object obj10 = (Q0.L) obj6;
                int intValue4 = obj10 != null ? ((Number) function2.invoke(obj10, Integer.valueOf(i11))).intValue() : 0;
                int size8 = list.size();
                int i23 = 0;
                while (true) {
                    if (i23 >= size8) {
                        obj7 = null;
                        break;
                    }
                    Object obj11 = list.get(i23);
                    if (Intrinsics.areEqual(f0.K.d((Q0.L) obj11), "Supporting")) {
                        obj7 = obj11;
                        break;
                    }
                    i23++;
                }
                Object obj12 = (Q0.L) obj7;
                return T0.c(i12, i13, i14, i15, intValue3, intValue, intValue4, obj12 != null ? ((Number) function2.invoke(obj12, Integer.valueOf(i10))).intValue() : 0, this.f43476c, f0.K.f44312a, rVar.getDensity(), this.f43477d);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final int b(Q0.r rVar, List list, int i10, Function2 function2) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            Object obj7 = list.get(i11);
            if (Intrinsics.areEqual(f0.K.d((Q0.L) obj7), "TextField")) {
                int intValue = ((Number) function2.invoke(obj7, Integer.valueOf(i10))).intValue();
                int size2 = list.size();
                int i12 = 0;
                while (true) {
                    obj = null;
                    if (i12 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = list.get(i12);
                    if (Intrinsics.areEqual(f0.K.d((Q0.L) obj2), "Label")) {
                        break;
                    }
                    i12++;
                }
                Q0.L l10 = (Q0.L) obj2;
                int intValue2 = l10 != null ? ((Number) function2.invoke(l10, Integer.valueOf(i10))).intValue() : 0;
                int size3 = list.size();
                int i13 = 0;
                while (true) {
                    if (i13 >= size3) {
                        obj3 = null;
                        break;
                    }
                    obj3 = list.get(i13);
                    if (Intrinsics.areEqual(f0.K.d((Q0.L) obj3), "Trailing")) {
                        break;
                    }
                    i13++;
                }
                Q0.L l11 = (Q0.L) obj3;
                int intValue3 = l11 != null ? ((Number) function2.invoke(l11, Integer.valueOf(i10))).intValue() : 0;
                int size4 = list.size();
                int i14 = 0;
                while (true) {
                    if (i14 >= size4) {
                        obj4 = null;
                        break;
                    }
                    obj4 = list.get(i14);
                    if (Intrinsics.areEqual(f0.K.d((Q0.L) obj4), "Leading")) {
                        break;
                    }
                    i14++;
                }
                Q0.L l12 = (Q0.L) obj4;
                int intValue4 = l12 != null ? ((Number) function2.invoke(l12, Integer.valueOf(i10))).intValue() : 0;
                int size5 = list.size();
                int i15 = 0;
                while (true) {
                    if (i15 >= size5) {
                        obj5 = null;
                        break;
                    }
                    obj5 = list.get(i15);
                    if (Intrinsics.areEqual(f0.K.d((Q0.L) obj5), "Prefix")) {
                        break;
                    }
                    i15++;
                }
                Q0.L l13 = (Q0.L) obj5;
                int intValue5 = l13 != null ? ((Number) function2.invoke(l13, Integer.valueOf(i10))).intValue() : 0;
                int size6 = list.size();
                int i16 = 0;
                while (true) {
                    if (i16 >= size6) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i16);
                    if (Intrinsics.areEqual(f0.K.d((Q0.L) obj6), "Suffix")) {
                        break;
                    }
                    i16++;
                }
                Q0.L l14 = (Q0.L) obj6;
                int intValue6 = l14 != null ? ((Number) function2.invoke(l14, Integer.valueOf(i10))).intValue() : 0;
                int size7 = list.size();
                int i17 = 0;
                while (true) {
                    if (i17 >= size7) {
                        break;
                    }
                    Object obj8 = list.get(i17);
                    if (Intrinsics.areEqual(f0.K.d((Q0.L) obj8), "Hint")) {
                        obj = obj8;
                        break;
                    }
                    i17++;
                }
                Q0.L l15 = (Q0.L) obj;
                return T0.d(intValue4, intValue3, intValue5, intValue6, intValue, intValue2, l15 != null ? ((Number) function2.invoke(l15, Integer.valueOf(i10))).intValue() : 0, this.f43476c, f0.K.f44312a, rVar.getDensity(), this.f43477d);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // Q0.M
    public final int c(Q0.r rVar, List list, int i10) {
        return a(rVar, list, i10, Q.f43419p);
    }

    @Override // Q0.M
    public final int d(Q0.r rVar, List list, int i10) {
        return b(rVar, list, i10, Q.f43420q);
    }

    @Override // Q0.M
    public final int e(Q0.r rVar, List list, int i10) {
        return a(rVar, list, i10, Q.n);
    }

    @Override // Q0.M
    public final Q0.N f(Q0.O o3, List list, long j10) {
        Object obj;
        Object obj2;
        Object obj3;
        Q0.b0 b0Var;
        Q0.b0 b0Var2;
        Object obj4;
        int i10;
        Q0.b0 b0Var3;
        int i11;
        Object obj5;
        Object obj6;
        Object obj7;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        V0 v02 = this;
        List list2 = list;
        I.b0 b0Var4 = v02.f43477d;
        int F5 = o3.F(b0Var4.a());
        long a2 = C4631c.a(j10, 0, 0, 0, 0, 10);
        int size = list2.size();
        int i20 = 0;
        while (true) {
            if (i20 >= size) {
                obj = null;
                break;
            }
            obj = list2.get(i20);
            if (Intrinsics.areEqual(androidx.compose.ui.layout.a.a((Q0.L) obj), "Leading")) {
                break;
            }
            i20++;
        }
        Q0.L l10 = (Q0.L) obj;
        Q0.b0 L10 = l10 != null ? l10.L(a2) : null;
        float f6 = f0.K.f44313b;
        int i21 = L10 != null ? L10.f12597a : 0;
        int max = Math.max(0, L10 != null ? L10.f12598b : 0);
        int size2 = list2.size();
        int i22 = 0;
        while (true) {
            if (i22 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list2.get(i22);
            if (Intrinsics.areEqual(androidx.compose.ui.layout.a.a((Q0.L) obj2), "Trailing")) {
                break;
            }
            i22++;
        }
        Q0.L l11 = (Q0.L) obj2;
        Q0.b0 L11 = l11 != null ? l11.L(AbstractC4632d.j(-i21, 0, 2, a2)) : null;
        int i23 = i21 + (L11 != null ? L11.f12597a : 0);
        int max2 = Math.max(max, L11 != null ? L11.f12598b : 0);
        int size3 = list2.size();
        int i24 = 0;
        while (true) {
            if (i24 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list2.get(i24);
            if (Intrinsics.areEqual(androidx.compose.ui.layout.a.a((Q0.L) obj3), "Prefix")) {
                break;
            }
            i24++;
        }
        Q0.L l12 = (Q0.L) obj3;
        if (l12 != null) {
            b0Var = L10;
            b0Var2 = l12.L(AbstractC4632d.j(-i23, 0, 2, a2));
        } else {
            b0Var = L10;
            b0Var2 = null;
        }
        int i25 = i23 + (b0Var2 != null ? b0Var2.f12597a : 0);
        int max3 = Math.max(max2, b0Var2 != null ? b0Var2.f12598b : 0);
        int size4 = list2.size();
        int i26 = 0;
        while (true) {
            if (i26 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list2.get(i26);
            if (Intrinsics.areEqual(androidx.compose.ui.layout.a.a((Q0.L) obj4), "Suffix")) {
                break;
            }
            i26++;
        }
        Q0.L l13 = (Q0.L) obj4;
        if (l13 != null) {
            i10 = i25;
            b0Var3 = l13.L(AbstractC4632d.j(-i25, 0, 2, a2));
        } else {
            i10 = i25;
            b0Var3 = null;
        }
        int i27 = i10 + (b0Var3 != null ? b0Var3.f12597a : 0);
        int max4 = Math.max(max3, b0Var3 != null ? b0Var3.f12598b : 0);
        int F8 = o3.F(b0Var4.b(o3.getLayoutDirection())) + o3.F(b0Var4.c(o3.getLayoutDirection()));
        int i28 = -i27;
        int h6 = q1.s.h(v02.f43476c, i28 - F8, -F8);
        int i29 = -F5;
        long i30 = AbstractC4632d.i(h6, i29, a2);
        int size5 = list2.size();
        int i31 = 0;
        while (true) {
            if (i31 >= size5) {
                i11 = F5;
                obj5 = null;
                break;
            }
            obj5 = list2.get(i31);
            int i32 = i31;
            i11 = F5;
            if (Intrinsics.areEqual(androidx.compose.ui.layout.a.a((Q0.L) obj5), "Label")) {
                break;
            }
            i31 = i32 + 1;
            F5 = i11;
        }
        Q0.L l14 = (Q0.L) obj5;
        Q0.b0 L12 = l14 != null ? l14.L(i30) : null;
        v02.f43474a.invoke(new C5367e(L12 != null ? q1.s.a(L12.f12597a, L12.f12598b) : 0L));
        int size6 = list2.size();
        int i33 = 0;
        while (true) {
            if (i33 >= size6) {
                obj6 = null;
                break;
            }
            obj6 = list2.get(i33);
            int i34 = size6;
            if (Intrinsics.areEqual(androidx.compose.ui.layout.a.a((Q0.L) obj6), "Supporting")) {
                break;
            }
            i33++;
            size6 = i34;
        }
        Q0.L l15 = (Q0.L) obj6;
        int x10 = l15 != null ? l15.x(C4631c.j(j10)) : 0;
        int max5 = Math.max((L12 != null ? L12.f12598b : 0) / 2, o3.F(b0Var4.d()));
        long a10 = C4631c.a(AbstractC4632d.i(i28, (i29 - max5) - x10, j10), 0, 0, 0, 0, 11);
        int size7 = list2.size();
        int i35 = 0;
        while (i35 < size7) {
            Q0.L l16 = (Q0.L) list2.get(i35);
            int i36 = i35;
            int i37 = size7;
            if (Intrinsics.areEqual(androidx.compose.ui.layout.a.a(l16), "TextField")) {
                Q0.b0 L13 = l16.L(a10);
                long a11 = C4631c.a(a10, 0, 0, 0, 0, 14);
                int size8 = list2.size();
                int i38 = 0;
                while (true) {
                    if (i38 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list2.get(i38);
                    int i39 = size8;
                    int i40 = i38;
                    if (Intrinsics.areEqual(androidx.compose.ui.layout.a.a((Q0.L) obj7), "Hint")) {
                        break;
                    }
                    i38 = i40 + 1;
                    size8 = i39;
                }
                Q0.L l17 = (Q0.L) obj7;
                Q0.b0 L14 = l17 != null ? l17.L(a11) : null;
                int max6 = Math.max(max4, Math.max(L13.f12598b, L14 != null ? L14.f12598b : 0) + max5 + i11);
                Q0.b0 b0Var5 = b0Var;
                int i41 = b0Var != null ? b0Var5.f12597a : 0;
                int i42 = L11 != null ? L11.f12597a : 0;
                if (b0Var2 != null) {
                    i12 = b0Var2.f12597a;
                    i41 = i41;
                } else {
                    i12 = 0;
                }
                if (b0Var3 != null) {
                    i13 = i41;
                    i14 = b0Var3.f12597a;
                } else {
                    i13 = i41;
                    i14 = 0;
                }
                int i43 = L13.f12597a;
                if (L12 != null) {
                    i17 = L12.f12597a;
                    i16 = i13;
                    i15 = i43;
                } else {
                    int i44 = i13;
                    i15 = i43;
                    i16 = i44;
                    i17 = 0;
                }
                if (L14 != null) {
                    i18 = L14.f12597a;
                    i16 = i16;
                } else {
                    i18 = 0;
                }
                int d7 = T0.d(i16, i42, i12, i14, i15, i17, i18, v02.f43476c, j10, o3.getDensity(), v02.f43477d);
                int i45 = 0;
                int i46 = d7;
                Q0.b0 L15 = l15 != null ? l15.L(C4631c.a(AbstractC4632d.j(0, -max6, 1, a2), 0, d7, 0, 0, 9)) : null;
                int i47 = L15 != null ? L15.f12598b : 0;
                int i48 = b0Var5 != null ? b0Var5.f12598b : 0;
                if (L11 != null) {
                    i19 = 0;
                    i45 = L11.f12598b;
                } else {
                    i19 = 0;
                }
                Q0.b0 b0Var6 = b0Var2;
                Q0.b0 b0Var7 = L12;
                int c2 = T0.c(i48, i45, b0Var2 != null ? b0Var2.f12598b : i19, b0Var3 != null ? b0Var3.f12598b : i19, L13.f12598b, L12 != null ? L12.f12598b : i19, L14 != null ? L14.f12598b : i19, L15 != null ? L15.f12598b : i19, v02.f43476c, j10, o3.getDensity(), v02.f43477d);
                int i49 = c2 - i47;
                int size9 = list2.size();
                int i50 = i19;
                while (i50 < size9) {
                    Q0.L l18 = (Q0.L) list2.get(i50);
                    if (Intrinsics.areEqual(androidx.compose.ui.layout.a.a(l18), "Container")) {
                        Q0.b0 L16 = l18.L(AbstractC4632d.a(i46 != Integer.MAX_VALUE ? i46 : i19, i46, i49 != Integer.MAX_VALUE ? i49 : i19, i49));
                        Q0.b0 b0Var8 = L13;
                        Q0.b0 b0Var9 = L15;
                        int i51 = i46;
                        return o3.Q(i51, c2, kotlin.collections.t.f50853a, new U0(c2, i51, b0Var5, L11, b0Var6, b0Var3, b0Var8, b0Var7, L14, L16, b0Var9, v02, o3));
                    }
                    i50++;
                    i46 = i46;
                    L15 = L15;
                    L13 = L13;
                    b0Var6 = b0Var6;
                    b0Var3 = b0Var3;
                    b0Var5 = b0Var5;
                    v02 = this;
                    list2 = list;
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            i35 = i36 + 1;
            v02 = this;
            list2 = list;
            b0Var3 = b0Var3;
            size7 = i37;
            a10 = a10;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // Q0.M
    public final int j(Q0.r rVar, List list, int i10) {
        return b(rVar, list, i10, Q.f43418o);
    }
}
