package I9;

import com.checkout.components.rememberme.model.CustomerInfo;
import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final /* synthetic */ class k implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7682a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f7683b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CustomerInfo f7684c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f7685d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f7686e;

    public /* synthetic */ k(r rVar, CustomerInfo customerInfo, boolean z5, int i10, int i11) {
        this.f7682a = i11;
        this.f7683b = rVar;
        this.f7684c = customerInfo;
        this.f7685d = z5;
        this.f7686e = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f7682a;
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        ((Integer) obj2).intValue();
        switch (i10) {
            case 0:
                this.f7683b.b(this.f7684c, this.f7685d, interfaceC3500o, C3474b.t(this.f7686e | 1));
                break;
            default:
                this.f7683b.StoredCardExplicitConsentView(this.f7684c, this.f7685d, interfaceC3500o, C3474b.t(this.f7686e | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
