package I9;

import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final /* synthetic */ class l implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7687a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f7688b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f7689c;

    public /* synthetic */ l(r rVar, int i10, int i11) {
        this.f7687a = i11;
        this.f7688b = rVar;
        this.f7689c = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f7687a;
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        ((Integer) obj2).intValue();
        switch (i10) {
            case 0:
                this.f7688b.StoredCardListConsentFooterView(interfaceC3500o, C3474b.t(this.f7689c | 1));
                break;
            default:
                this.f7688b.StoredCardConsentFooterView(interfaceC3500o, C3474b.t(this.f7689c | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
