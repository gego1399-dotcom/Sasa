package h0;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: h0.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3486h implements Function2 {

    /* renamed from: b, reason: collision with root package name */
    public static final C3486h f45818b = new C3486h(0);

    /* renamed from: c, reason: collision with root package name */
    public static final C3486h f45819c = new C3486h(1);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45820a;

    public /* synthetic */ C3486h(int i10) {
        this.f45820a = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f45820a) {
            case 0:
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
                int intValue = ((Number) obj2).intValue();
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (!c3507s.N(intValue & 1, (intValue & 3) != 2)) {
                    c3507s.Q();
                }
                break;
            default:
                InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj;
                int intValue2 = ((Number) obj2).intValue();
                C3507s c3507s2 = (C3507s) interfaceC3500o2;
                if (!c3507s2.N(intValue2 & 1, (intValue2 & 3) != 2)) {
                    c3507s2.Q();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
