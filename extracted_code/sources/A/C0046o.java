package A;

import B.I0;
import e0.AbstractC3121k1;
import e0.C3118j1;
import e0.EnumC3124l1;
import h0.C3474b;
import h0.C3507s;
import h0.InterfaceC3500o;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import p0.C4557b;
import q1.AbstractC4632d;
import q1.C4631c;
import t0.InterfaceC4824e;
import t0.InterfaceC4837r;

/* renamed from: A.o, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0046o extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f169c = 1;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f170d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C4557b f171e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f172f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f173g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f174h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f175i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f176j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0046o(int i10, C4557b c4557b, C4557b c4557b2, Function2 function2, Function2 function22, f0.y yVar, Function2 function23) {
        super(2);
        this.f170d = i10;
        this.f171e = c4557b;
        this.f172f = c4557b2;
        this.f173g = function2;
        this.f174h = function22;
        this.f175i = yVar;
        this.f176j = function23;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Integer num;
        Object obj3;
        Object obj4;
        Object obj5;
        int i10;
        ArrayList arrayList;
        Hi.g gVar;
        Object obj6;
        int i11;
        ArrayList arrayList2;
        Integer num2;
        int i12;
        int i13;
        int F5;
        int c2;
        Object obj7;
        Object obj8;
        int i14;
        int F8;
        int F10;
        switch (this.f169c) {
            case 0:
                ((Number) obj2).intValue();
                androidx.compose.animation.a.a((I0) this.f172f, (InterfaceC4837r) this.f173g, (Function1) this.f174h, (InterfaceC4824e) this.f176j, (Function1) this.f175i, this.f171e, (InterfaceC3500o) obj, C3474b.t(this.f170d | 1));
                return Unit.INSTANCE;
            case 1:
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    C3507s c3507s = (C3507s) interfaceC3500o;
                    if (c3507s.z()) {
                        c3507s.Q();
                        return Unit.INSTANCE;
                    }
                }
                AbstractC3121k1.b(this.f170d, this.f171e, (C4557b) this.f172f, (Function2) this.f173g, (Function2) this.f174h, (f0.y) this.f175i, (Function2) this.f176j, interfaceC3500o, 0);
                return Unit.INSTANCE;
            case 2:
                InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj;
                int intValue = ((Number) obj2).intValue();
                Q0.o0 o0Var = (Q0.o0) this.f173g;
                if ((intValue & 3) == 2) {
                    C3507s c3507s2 = (C3507s) interfaceC3500o2;
                    if (c3507s2.z()) {
                        c3507s2.Q();
                        return Unit.INSTANCE;
                    }
                }
                I.T t9 = new I.T((I.p0) this.f172f, o0Var);
                this.f171e.invoke(new I.c0(androidx.compose.foundation.layout.b.c(t9, o0Var.getLayoutDirection()), ((ArrayList) this.f174h).isEmpty() ? t9.d() : o0Var.a0(this.f170d), androidx.compose.foundation.layout.b.b(t9, o0Var.getLayoutDirection()), (((ArrayList) this.f175i).isEmpty() || (num = (Integer) this.f176j) == null) ? t9.a() : o0Var.a0(num.intValue())), interfaceC3500o2, 0);
                return Unit.INSTANCE;
            default:
                Q0.o0 o0Var2 = (Q0.o0) obj;
                long j10 = ((C4631c) obj2).f54243a;
                I.p0 p0Var = (I.p0) this.f174h;
                int h6 = C4631c.h(j10);
                int g8 = C4631c.g(j10);
                long a2 = C4631c.a(j10, 0, 0, 0, 0, 10);
                List h10 = o0Var2.h(EnumC3124l1.f43671a, this.f171e);
                ArrayList arrayList3 = new ArrayList(h10.size());
                int size = h10.size();
                for (int i15 = 0; i15 < size; i15++) {
                    arrayList3.add(((Q0.L) h10.get(i15)).L(a2));
                }
                if (arrayList3.isEmpty()) {
                    obj3 = null;
                } else {
                    obj3 = arrayList3.get(0);
                    int i16 = ((Q0.b0) obj3).f12598b;
                    int O6 = CollectionsKt.O(arrayList3);
                    if (1 <= O6) {
                        int i17 = 1;
                        while (true) {
                            Object obj9 = arrayList3.get(i17);
                            int i18 = ((Q0.b0) obj9).f12598b;
                            if (i16 < i18) {
                                i16 = i18;
                                obj3 = obj9;
                            }
                            if (i17 != O6) {
                                i17++;
                            }
                        }
                    }
                }
                Q0.b0 b0Var = (Q0.b0) obj3;
                int i19 = b0Var != null ? b0Var.f12598b : 0;
                List h11 = o0Var2.h(EnumC3124l1.f43673c, (Function2) this.f172f);
                ArrayList arrayList4 = new ArrayList(h11.size());
                int size2 = h11.size();
                int i20 = 0;
                while (i20 < size2) {
                    arrayList4.add(((Q0.L) h11.get(i20)).L(AbstractC4632d.i((-p0Var.a(o0Var2, o0Var2.getLayoutDirection())) - p0Var.b(o0Var2, o0Var2.getLayoutDirection()), -p0Var.c(o0Var2), a2)));
                    i20++;
                    h11 = h11;
                }
                if (arrayList4.isEmpty()) {
                    obj4 = null;
                } else {
                    obj4 = arrayList4.get(0);
                    int i21 = ((Q0.b0) obj4).f12598b;
                    int O10 = CollectionsKt.O(arrayList4);
                    if (1 <= O10) {
                        Object obj10 = obj4;
                        int i22 = i21;
                        int i23 = 1;
                        while (true) {
                            Object obj11 = arrayList4.get(i23);
                            int i24 = ((Q0.b0) obj11).f12598b;
                            if (i22 < i24) {
                                obj10 = obj11;
                                i22 = i24;
                            }
                            if (i23 != O10) {
                                i23++;
                            } else {
                                obj4 = obj10;
                            }
                        }
                    }
                }
                Q0.b0 b0Var2 = (Q0.b0) obj4;
                int i25 = b0Var2 != null ? b0Var2.f12598b : 0;
                if (arrayList4.isEmpty()) {
                    i10 = i25;
                    obj5 = null;
                } else {
                    obj5 = arrayList4.get(0);
                    int i26 = ((Q0.b0) obj5).f12597a;
                    int O11 = CollectionsKt.O(arrayList4);
                    if (1 <= O11) {
                        Object obj12 = obj5;
                        int i27 = i26;
                        int i28 = 1;
                        while (true) {
                            Object obj13 = arrayList4.get(i28);
                            i10 = i25;
                            int i29 = ((Q0.b0) obj13).f12597a;
                            if (i27 < i29) {
                                i27 = i29;
                                obj12 = obj13;
                            }
                            if (i28 != O11) {
                                i28++;
                                i25 = i10;
                            } else {
                                obj5 = obj12;
                            }
                        }
                    } else {
                        i10 = i25;
                    }
                }
                Q0.b0 b0Var3 = (Q0.b0) obj5;
                int i30 = b0Var3 != null ? b0Var3.f12597a : 0;
                List h12 = o0Var2.h(EnumC3124l1.f43674d, (Function2) this.f173g);
                ArrayList arrayList5 = new ArrayList(h12.size());
                int size3 = h12.size();
                int i31 = 0;
                while (i31 < size3) {
                    List list = h12;
                    ArrayList arrayList6 = arrayList4;
                    Q0.b0 L10 = ((Q0.L) h12.get(i31)).L(AbstractC4632d.i((-p0Var.a(o0Var2, o0Var2.getLayoutDirection())) - p0Var.b(o0Var2, o0Var2.getLayoutDirection()), -p0Var.c(o0Var2), a2));
                    if (L10.f12598b == 0 || L10.f12597a == 0) {
                        L10 = null;
                    }
                    if (L10 != null) {
                        arrayList5.add(L10);
                    }
                    i31++;
                    h12 = list;
                    arrayList4 = arrayList6;
                }
                ArrayList arrayList7 = arrayList4;
                boolean isEmpty = arrayList5.isEmpty();
                int i32 = this.f170d;
                if (isEmpty) {
                    arrayList = arrayList3;
                    gVar = null;
                } else {
                    if (arrayList5.isEmpty()) {
                        arrayList = arrayList3;
                        obj7 = null;
                    } else {
                        obj7 = arrayList5.get(0);
                        int i33 = ((Q0.b0) obj7).f12597a;
                        int O12 = CollectionsKt.O(arrayList5);
                        if (1 <= O12) {
                            int i34 = i33;
                            int i35 = 1;
                            while (true) {
                                Object obj14 = arrayList5.get(i35);
                                arrayList = arrayList3;
                                int i36 = ((Q0.b0) obj14).f12597a;
                                if (i34 < i36) {
                                    i34 = i36;
                                    obj7 = obj14;
                                }
                                if (i35 != O12) {
                                    i35++;
                                    arrayList3 = arrayList;
                                }
                            }
                        } else {
                            arrayList = arrayList3;
                        }
                    }
                    Intrinsics.checkNotNull(obj7);
                    int i37 = ((Q0.b0) obj7).f12597a;
                    if (arrayList5.isEmpty()) {
                        i14 = i37;
                        obj8 = null;
                    } else {
                        obj8 = arrayList5.get(0);
                        int i38 = ((Q0.b0) obj8).f12598b;
                        int O13 = CollectionsKt.O(arrayList5);
                        if (1 <= O13) {
                            Object obj15 = obj8;
                            int i39 = i38;
                            int i40 = 1;
                            while (true) {
                                Object obj16 = arrayList5.get(i40);
                                i14 = i37;
                                int i41 = ((Q0.b0) obj16).f12598b;
                                if (i39 < i41) {
                                    i39 = i41;
                                    obj15 = obj16;
                                }
                                if (i40 != O13) {
                                    i40++;
                                    i37 = i14;
                                } else {
                                    obj8 = obj15;
                                }
                            }
                        } else {
                            i14 = i37;
                        }
                    }
                    Intrinsics.checkNotNull(obj8);
                    int i42 = ((Q0.b0) obj8).f12598b;
                    if (i32 != 0) {
                        if (i32 != 2 && i32 != 3) {
                            F8 = (h6 - i14) / 2;
                        } else if (o0Var2.getLayoutDirection() == q1.t.f54259a) {
                            F10 = o0Var2.F(AbstractC3121k1.f43666a);
                            F8 = (h6 - F10) - i14;
                        } else {
                            F8 = o0Var2.F(AbstractC3121k1.f43666a);
                        }
                        gVar = new Hi.g(F8, i42, 5);
                    } else if (o0Var2.getLayoutDirection() == q1.t.f54259a) {
                        F8 = o0Var2.F(AbstractC3121k1.f43666a);
                        gVar = new Hi.g(F8, i42, 5);
                    } else {
                        F10 = o0Var2.F(AbstractC3121k1.f43666a);
                        F8 = (h6 - F10) - i14;
                        gVar = new Hi.g(F8, i42, 5);
                    }
                }
                List h13 = o0Var2.h(EnumC3124l1.f43675e, new C4557b(true, -2146438447, new C0041j(7, (Function2) this.f175i)));
                ArrayList arrayList8 = new ArrayList(h13.size());
                int size4 = h13.size();
                int i43 = 0;
                while (i43 < size4) {
                    arrayList8.add(((Q0.L) h13.get(i43)).L(a2));
                    i43++;
                    h13 = h13;
                }
                if (arrayList8.isEmpty()) {
                    arrayList2 = arrayList8;
                    i11 = i19;
                    obj6 = null;
                } else {
                    obj6 = arrayList8.get(0);
                    int i44 = ((Q0.b0) obj6).f12598b;
                    int O14 = CollectionsKt.O(arrayList8);
                    i11 = i19;
                    if (1 <= O14) {
                        int i45 = i44;
                        int i46 = 1;
                        while (true) {
                            Object obj17 = arrayList8.get(i46);
                            arrayList2 = arrayList8;
                            int i47 = ((Q0.b0) obj17).f12598b;
                            if (i45 < i47) {
                                i45 = i47;
                                obj6 = obj17;
                            }
                            if (i46 != O14) {
                                i46++;
                                arrayList8 = arrayList2;
                            }
                        }
                    } else {
                        arrayList2 = arrayList8;
                    }
                }
                Q0.b0 b0Var4 = (Q0.b0) obj6;
                Integer valueOf = b0Var4 != null ? Integer.valueOf(b0Var4.f12598b) : null;
                if (gVar != null) {
                    int i48 = gVar.f6664c;
                    if (valueOf == null || i32 == 3) {
                        F5 = o0Var2.F(AbstractC3121k1.f43666a) + i48;
                        c2 = p0Var.c(o0Var2);
                    } else {
                        F5 = valueOf.intValue() + i48;
                        c2 = o0Var2.F(AbstractC3121k1.f43666a);
                    }
                    num2 = Integer.valueOf(c2 + F5);
                } else {
                    num2 = null;
                }
                if (i10 != 0) {
                    i13 = i10 + (num2 != null ? num2.intValue() : valueOf != null ? valueOf.intValue() : p0Var.c(o0Var2));
                    i12 = h6;
                } else {
                    i12 = h6;
                    i13 = 0;
                }
                Hi.g gVar2 = gVar;
                ArrayList arrayList9 = arrayList;
                ArrayList arrayList10 = arrayList2;
                List h14 = o0Var2.h(EnumC3124l1.f43672b, new C4557b(true, -1213360416, new C0046o((I.p0) this.f174h, o0Var2, arrayList9, i11, arrayList10, valueOf, (C4557b) this.f176j)));
                ArrayList arrayList11 = new ArrayList(h14.size());
                int size5 = h14.size();
                int i49 = 0;
                while (i49 < size5) {
                    arrayList11.add(((Q0.L) h14.get(i49)).L(a2));
                    i49++;
                    i12 = i12;
                }
                int i50 = i12;
                return o0Var2.Q(i50, g8, kotlin.collections.t.f50853a, new C3118j1(arrayList11, arrayList9, arrayList7, arrayList10, gVar2, i50, i30, (I.p0) this.f174h, o0Var2, g8, i13, valueOf, arrayList5, num2));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0046o(I0 i02, InterfaceC4837r interfaceC4837r, Function1 function1, InterfaceC4824e interfaceC4824e, Function1 function12, C4557b c4557b, int i10) {
        super(2);
        this.f172f = i02;
        this.f173g = interfaceC4837r;
        this.f174h = function1;
        this.f176j = interfaceC4824e;
        this.f175i = function12;
        this.f171e = c4557b;
        this.f170d = i10;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0046o(I.p0 p0Var, Q0.o0 o0Var, ArrayList arrayList, int i10, ArrayList arrayList2, Integer num, C4557b c4557b) {
        super(2);
        this.f172f = p0Var;
        this.f173g = o0Var;
        this.f174h = arrayList;
        this.f170d = i10;
        this.f175i = arrayList2;
        this.f176j = num;
        this.f171e = c4557b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0046o(C4557b c4557b, Function2 function2, Function2 function22, int i10, I.p0 p0Var, Function2 function23, C4557b c4557b2) {
        super(2);
        this.f171e = c4557b;
        this.f172f = function2;
        this.f173g = function22;
        this.f170d = i10;
        this.f174h = p0Var;
        this.f175i = function23;
        this.f176j = c4557b2;
    }
}
