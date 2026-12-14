package u1;

import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class k extends Lambda implements Function2 {

    /* renamed from: d, reason: collision with root package name */
    public static final k f55329d;

    /* renamed from: e, reason: collision with root package name */
    public static final k f55330e;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f55331c;

    static {
        int i10 = 2;
        f55329d = new k(i10, 0);
        f55330e = new k(i10, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(int i10, int i11) {
        super(i10);
        this.f55331c = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f55331c) {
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
