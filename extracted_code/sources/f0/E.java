package f0;

import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class E extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f44281c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f44282d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function2 f44283e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ E(int i10, long j10, Function2 function2) {
        super(2);
        this.f44281c = i10;
        this.f44282d = j10;
        this.f44283e = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f44281c) {
            case 0:
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    C3507s c3507s = (C3507s) interfaceC3500o;
                    if (c3507s.z()) {
                        c3507s.Q();
                        break;
                    }
                }
                K.c(this.f44282d, this.f44283e, interfaceC3500o, 0);
            default:
                InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    C3507s c3507s2 = (C3507s) interfaceC3500o2;
                    if (c3507s2.z()) {
                        c3507s2.Q();
                        break;
                    }
                }
                K.c(this.f44282d, this.f44283e, interfaceC3500o2, 0);
        }
        return Unit.INSTANCE;
    }
}
