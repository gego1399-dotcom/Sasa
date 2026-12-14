package I9;

import com.checkout.components.rememberme.model.CustomerInfo;
import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final /* synthetic */ class m implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7690a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f7691b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CustomerInfo f7692c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f7693d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f7694e;

    public /* synthetic */ m(r rVar, CustomerInfo customerInfo, int i10, int i11, int i12) {
        this.f7690a = i12;
        this.f7691b = rVar;
        this.f7692c = customerInfo;
        this.f7693d = i10;
        this.f7694e = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f7690a;
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        ((Integer) obj2).intValue();
        switch (i10) {
            case 0:
                this.f7691b.SaveCardView(this.f7692c, interfaceC3500o, C3474b.t(this.f7693d | 1), this.f7694e);
                break;
            default:
                this.f7691b.StoredCardExplicitConsentView(this.f7692c, interfaceC3500o, C3474b.t(this.f7693d | 1), this.f7694e);
                break;
        }
        return Unit.INSTANCE;
    }
}
