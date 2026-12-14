package G7;

import A.AbstractC0032a;
import I.AbstractC0467j;
import I.g0;
import I.i0;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import h0.C3474b;
import h0.C3507s;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import q0.C4619b;
import q0.InterfaceC4623f;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4834o;
import t0.InterfaceC4837r;
import za.i;

/* loaded from: classes3.dex */
public final /* synthetic */ class c implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5582a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function2 f5583b;

    public /* synthetic */ c(int i10, Function2 function2) {
        this.f5582a = i10;
        this.f5583b = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC4623f interfaceC4623f;
        switch (this.f5582a) {
            case 0:
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
                int intValue = ((Integer) obj2).intValue();
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
                    i0 a2 = g0.a(AbstractC0467j.f6825a, C4822c.f54981k, c3507s, 48);
                    int hashCode = Long.hashCode(c3507s.f45926T);
                    InterfaceC3489i0 l10 = c3507s.l();
                    InterfaceC4837r c2 = AbstractC4820a.c(c3507s, C4834o.f54997a);
                    InterfaceC0877l.f14859d0.getClass();
                    C0874j c0874j = C0876k.f14845b;
                    c3507s.Z();
                    if (c3507s.f45925S) {
                        c3507s.k(c0874j);
                    } else {
                        c3507s.j0();
                    }
                    C3474b.q(c3507s, a2, C0876k.f14849f);
                    C3474b.q(c3507s, l10, C0876k.f14848e);
                    C0872i c0872i = C0876k.f14850g;
                    if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                        AbstractC0032a.k(hashCode, c3507s, hashCode, c0872i);
                    }
                    C3474b.q(c3507s, c2, C0876k.f14847d);
                    Function2 function2 = this.f5583b;
                    if (function2 == null) {
                        c3507s.W(1059072404);
                    } else {
                        c3507s.W(-935667699);
                        function2.invoke(c3507s, 0);
                    }
                    c3507s.p(false);
                    i.b(null, c3507s, 0);
                    c3507s.p(true);
                } else {
                    c3507s.Q();
                }
                return Unit.INSTANCE;
            case 1:
                InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj;
                int intValue2 = ((Integer) obj2).intValue();
                C3507s c3507s2 = (C3507s) interfaceC3500o2;
                if (c3507s2.N(intValue2 & 1, (intValue2 & 3) != 2)) {
                    this.f5583b.invoke(c3507s2, 0);
                } else {
                    c3507s2.Q();
                }
                return Unit.INSTANCE;
            default:
                C4619b c4619b = (C4619b) obj;
                List list = (List) this.f5583b.invoke(c4619b, obj2);
                List list2 = list;
                int size = list2.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Object obj3 = list.get(i10);
                    if (obj3 != null && (interfaceC4623f = c4619b.f54223b) != null && !interfaceC4623f.d(obj3)) {
                        throw new IllegalArgumentException(("item at index " + i10 + " can't be saved: " + obj3).toString());
                    }
                }
                if (list2.isEmpty()) {
                    return null;
                }
                return new ArrayList(list2);
        }
    }
}
