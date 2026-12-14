package L;

import F.EnumC0338i0;
import com.google.firebase.messaging.ServiceStarter;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class D implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9403a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ F f9404b;

    public /* synthetic */ D(F f6, int i10) {
        this.f9403a = i10;
        this.f9404b = f6;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f9403a) {
            case 0:
                K.s sVar = this.f9404b.f9409p.f8675a;
                return Float.valueOf((sVar.f8751e.i() * ServiceStarter.ERROR_UNKNOWN) + sVar.f8751e.j());
            case 1:
                K.s sVar2 = this.f9404b.f9409p.f8675a;
                int i10 = sVar2.f8751e.i();
                int j10 = sVar2.f8751e.j();
                return Float.valueOf(sVar2.d() ? (i10 * ServiceStarter.ERROR_UNKNOWN) + j10 + 100 : (i10 * ServiceStarter.ERROR_UNKNOWN) + j10);
            default:
                F f6 = this.f9404b;
                K.s sVar3 = f6.f9409p.f8675a;
                int e10 = (int) (sVar3.g().f8721o == EnumC0338i0.f4684a ? sVar3.g().e() & 4294967295L : sVar3.g().e() >> 32);
                K.s sVar4 = f6.f9409p.f8675a;
                return Float.valueOf(e10 - ((-sVar4.g().f8720l) + sVar4.g().f8722p));
        }
    }
}
