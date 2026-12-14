package I9;

import a0.C1067V;
import com.checkout.components.interfaces.model.PaymentState;
import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import o1.EnumC4473j;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final /* synthetic */ class o implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7701a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7702b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f7703c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f7704d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f7705e;

    public /* synthetic */ o(Object obj, boolean z5, Object obj2, int i10, int i11) {
        this.f7701a = i11;
        this.f7705e = obj;
        this.f7703c = z5;
        this.f7702b = obj2;
        this.f7704d = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f7701a) {
            case 0:
                ((Integer) obj2).intValue();
                int t9 = C3474b.t(this.f7704d | 1);
                ((r) this.f7705e).ImplicitConsentTermsView(this.f7703c, (Function0) this.f7702b, (InterfaceC3500o) obj, t9);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int t10 = C3474b.t(this.f7704d | 1);
                Hf.c.g((InterfaceC4837r) this.f7705e, (Function0) this.f7702b, this.f7703c, (InterfaceC3500o) obj, t10);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int t11 = C3474b.t(this.f7704d | 1);
                Zl.b.e(this.f7703c, (EnumC4473j) this.f7705e, (C1067V) this.f7702b, (InterfaceC3500o) obj, t11);
                break;
            default:
                ((Integer) obj2).intValue();
                int t12 = C3474b.t(this.f7704d | 1);
                ((k9.b) this.f7705e).e(this.f7703c, (PaymentState) this.f7702b, (InterfaceC3500o) obj, t12);
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ o(InterfaceC4837r interfaceC4837r, Function0 function0, boolean z5, int i10) {
        this.f7701a = 1;
        this.f7705e = interfaceC4837r;
        this.f7702b = function0;
        this.f7703c = z5;
        this.f7704d = i10;
    }

    public /* synthetic */ o(boolean z5, EnumC4473j enumC4473j, C1067V c1067v, int i10) {
        this.f7701a = 2;
        this.f7703c = z5;
        this.f7705e = enumC4473j;
        this.f7702b = c1067v;
        this.f7704d = i10;
    }
}
