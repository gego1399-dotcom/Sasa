package U;

import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final class j implements Kj.p {

    /* renamed from: b, reason: collision with root package name */
    public static final j f15935b = new j(0);

    /* renamed from: c, reason: collision with root package name */
    public static final j f15936c = new j(1);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15937a;

    public /* synthetic */ j(int i10) {
        this.f15937a = i10;
    }

    @Override // Kj.p
    public final Object k(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int i10;
        int i11;
        switch (this.f15937a) {
            case 0:
                S.g gVar = (S.g) obj;
                W.e eVar = (W.e) obj2;
                Function0 function0 = (Function0) obj3;
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj4;
                int intValue = ((Number) obj5).intValue();
                if ((intValue & 6) == 0) {
                    i10 = ((intValue & 8) == 0 ? ((C3507s) interfaceC3500o).f(gVar) : ((C3507s) interfaceC3500o).h(gVar) ? 4 : 2) | intValue;
                } else {
                    i10 = intValue;
                }
                if ((intValue & 48) == 0) {
                    i10 |= (intValue & 64) == 0 ? ((C3507s) interfaceC3500o).f(eVar) : ((C3507s) interfaceC3500o).h(eVar) ? 32 : 16;
                }
                if ((intValue & 384) == 0) {
                    i10 |= ((C3507s) interfaceC3500o).h(function0) ? 256 : 128;
                }
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(i10 & 1, (i10 & 1171) != 1170)) {
                    o.c(gVar, eVar, function0, c3507s, i10 & 1022);
                } else {
                    c3507s.Q();
                }
                break;
            default:
                S.g gVar2 = (S.g) obj;
                W.e eVar2 = (W.e) obj2;
                Function0 function02 = (Function0) obj3;
                InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj4;
                int intValue2 = ((Number) obj5).intValue();
                if ((intValue2 & 6) == 0) {
                    i11 = ((intValue2 & 8) == 0 ? ((C3507s) interfaceC3500o2).f(gVar2) : ((C3507s) interfaceC3500o2).h(gVar2) ? 4 : 2) | intValue2;
                } else {
                    i11 = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    i11 |= (intValue2 & 64) == 0 ? ((C3507s) interfaceC3500o2).f(eVar2) : ((C3507s) interfaceC3500o2).h(eVar2) ? 32 : 16;
                }
                if ((intValue2 & 384) == 0) {
                    i11 |= ((C3507s) interfaceC3500o2).h(function02) ? 256 : 128;
                }
                C3507s c3507s2 = (C3507s) interfaceC3500o2;
                if (c3507s2.N(i11 & 1, (i11 & 1171) != 1170)) {
                    o.c(gVar2, eVar2, function02, c3507s2, i11 & 1022);
                } else {
                    c3507s2.Q();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
