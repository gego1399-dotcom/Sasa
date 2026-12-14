package m7;

import h0.C3474b;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final /* synthetic */ class h implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51659a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f51660b;

    public /* synthetic */ h(i iVar, int i10) {
        this.f51659a = i10;
        this.f51660b = iVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        Integer num = (Integer) obj2;
        switch (this.f51659a) {
            case 0:
                int intValue = num.intValue();
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
                    this.f51660b.c(c3507s, 0);
                } else {
                    c3507s.Q();
                }
                break;
            case 1:
                int intValue2 = num.intValue();
                C3507s c3507s2 = (C3507s) interfaceC3500o;
                if (c3507s2.N(intValue2 & 1, (intValue2 & 3) != 2)) {
                    this.f51660b.b(c3507s2, 0);
                } else {
                    c3507s2.Q();
                }
                break;
            case 2:
                num.getClass();
                this.f51660b.a(interfaceC3500o, C3474b.t(1));
                break;
            case 3:
                num.getClass();
                this.f51660b.d(interfaceC3500o, C3474b.t(1));
                break;
            case 4:
                num.getClass();
                this.f51660b.b(interfaceC3500o, C3474b.t(1));
                break;
            default:
                num.getClass();
                this.f51660b.c(interfaceC3500o, C3474b.t(1));
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ h(i iVar, int i10, int i11) {
        this.f51659a = i11;
        this.f51660b = iVar;
    }
}
