package n8;

import com.checkout.components.card.CardComponent;
import h0.C3474b;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final /* synthetic */ class h implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52209a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f52210b;

    public /* synthetic */ h(k kVar, int i10) {
        this.f52209a = 0;
        this.f52210b = kVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        Integer num = (Integer) obj2;
        switch (this.f52209a) {
            case 0:
                num.getClass();
                this.f52210b.a(interfaceC3500o, C3474b.t(1));
                break;
            case 1:
                int intValue = num.intValue();
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
                    this.f52210b.d(c3507s, 0);
                } else {
                    c3507s.Q();
                }
                break;
            case 2:
                int intValue2 = num.intValue();
                C3507s c3507s2 = (C3507s) interfaceC3500o;
                if (c3507s2.N(intValue2 & 1, (intValue2 & 3) != 2)) {
                    k kVar = this.f52210b;
                    kVar.c(54, 0, c3507s2, p0.h.d(285782056, new h(kVar, 1, (byte) 0), c3507s2), true);
                } else {
                    c3507s2.Q();
                }
                break;
            case 3:
                int intValue3 = num.intValue();
                C3507s c3507s3 = (C3507s) interfaceC3500o;
                if (c3507s3.N(intValue3 & 1, (intValue3 & 3) != 2)) {
                    this.f52210b.c(0, 3, c3507s3, null, false);
                } else {
                    c3507s3.Q();
                }
                break;
            default:
                int intValue4 = num.intValue();
                C3507s c3507s4 = (C3507s) interfaceC3500o;
                if (c3507s4.N(intValue4 & 1, (intValue4 & 3) != 2)) {
                    CardComponent b7 = this.f52210b.b();
                    if (b7 == null) {
                        c3507s4.W(673130447);
                    } else {
                        c3507s4.W(714450546);
                        b7.RenderAddCardView(c3507s4, CardComponent.$stable);
                    }
                    c3507s4.p(false);
                } else {
                    c3507s4.Q();
                }
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ h(k kVar, int i10, byte b7) {
        this.f52209a = i10;
        this.f52210b = kVar;
    }
}
