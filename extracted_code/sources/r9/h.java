package R9;

import com.checkout.components.paymentmethods.core.savedcard.model.SavedCardRowItem;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final /* synthetic */ class h implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13867a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Kj.n f13868b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SavedCardRowItem f13869c;

    public /* synthetic */ h(Kj.n nVar, SavedCardRowItem savedCardRowItem, int i10) {
        this.f13867a = i10;
        this.f13868b = nVar;
        this.f13869c = savedCardRowItem;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f13867a;
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        int intValue = ((Integer) obj2).intValue();
        switch (i10) {
            case 0:
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
                    this.f13868b.invoke(this.f13869c.getId(), c3507s, 0);
                } else {
                    c3507s.Q();
                }
                break;
            case 1:
                C3507s c3507s2 = (C3507s) interfaceC3500o;
                if (c3507s2.N(intValue & 1, (intValue & 3) != 2)) {
                    this.f13868b.invoke(this.f13869c.getId(), c3507s2, 0);
                } else {
                    c3507s2.Q();
                }
                break;
            case 2:
                C3507s c3507s3 = (C3507s) interfaceC3500o;
                if (c3507s3.N(intValue & 1, (intValue & 3) != 2)) {
                    this.f13868b.invoke(this.f13869c.getId(), c3507s3, 0);
                } else {
                    c3507s3.Q();
                }
                break;
            default:
                C3507s c3507s4 = (C3507s) interfaceC3500o;
                if (c3507s4.N(intValue & 1, (intValue & 3) != 2)) {
                    this.f13868b.invoke(this.f13869c.getId(), c3507s4, 0);
                } else {
                    c3507s4.Q();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
