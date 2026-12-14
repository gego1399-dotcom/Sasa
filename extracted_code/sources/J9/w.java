package J9;

import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.kmp.rememberme.shared.CheckoutKMPRememberMe;
import com.checkout.components.rememberme.di.DiComponent;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final /* synthetic */ class w implements Kj.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8413a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DiComponent f8414b;

    public /* synthetic */ w(DiComponent diComponent, int i10) {
        this.f8413a = i10;
        this.f8414b = diComponent;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f8413a) {
            case 0:
                Function0 onCheckoutInfoClick = (Function0) obj;
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj2;
                int intValue = ((Integer) obj3).intValue();
                Intrinsics.d(onCheckoutInfoClick, "onCheckoutInfoClick");
                if ((intValue & 6) == 0) {
                    intValue |= ((C3507s) interfaceC3500o).h(onCheckoutInfoClick) ? 4 : 2;
                }
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 19) != 18)) {
                    DiComponent diComponent = this.f8414b;
                    F9.c config = diComponent.config();
                    kotlin.jvm.internal.j.h(config != null ? config.f5008e : true, diComponent.kmpRememberMe(), diComponent.designTokens(), diComponent.styleProvider().e(), onCheckoutInfoClick, c3507s, (CheckoutKMPRememberMe.$stable << 3) | (DesignTokens.$stable << 6) | ((intValue << 12) & 57344));
                } else {
                    c3507s.Q();
                }
                break;
            default:
                Function0 onCheckoutInfoClick2 = (Function0) obj;
                InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                Intrinsics.d(onCheckoutInfoClick2, "onCheckoutInfoClick");
                if ((intValue2 & 6) == 0) {
                    intValue2 |= ((C3507s) interfaceC3500o2).h(onCheckoutInfoClick2) ? 4 : 2;
                }
                C3507s c3507s2 = (C3507s) interfaceC3500o2;
                if (c3507s2.N(intValue2 & 1, (intValue2 & 19) != 18)) {
                    float f6 = 0;
                    DiComponent diComponent2 = this.f8414b;
                    F9.c config2 = diComponent2.config();
                    kotlin.jvm.internal.j.f(f6, config2 != null ? config2.f5008e : true, diComponent2.kmpRememberMe(), diComponent2.designTokens(), diComponent2.styleProvider().e(), onCheckoutInfoClick2, c3507s2, (CheckoutKMPRememberMe.$stable << 6) | 6 | (DesignTokens.$stable << 9) | ((intValue2 << 15) & 458752));
                } else {
                    c3507s2.Q();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
