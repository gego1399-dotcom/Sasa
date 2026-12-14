package D9;

import P.AbstractC0659e;
import W9.p;
import com.checkout.address.AddressComponent;
import com.checkout.components.kmp.rememberme.shared.CheckoutKMPRememberMe;
import com.checkout.components.wallet.WalletComponent;
import com.checkout.components.wallet.ui.WalletComponentViewRenderer;
import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import n8.C4345a;
import n8.k;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final /* synthetic */ class g implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3441a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3442b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3443c;

    public /* synthetic */ g(int i10, int i11, Object obj) {
        this.f3441a = i11;
        this.f3443c = obj;
        this.f3442b = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Unit a2;
        Unit AuthenticationView$lambda$4;
        Unit a10;
        Unit a11;
        switch (this.f3441a) {
            case 0:
                ((Integer) obj2).intValue();
                Zl.b.g((p) this.f3443c, (InterfaceC3500o) obj, C3474b.t(this.f3442b | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                AbstractC0659e.b((InterfaceC4837r) this.f3443c, (InterfaceC3500o) obj, C3474b.t(1), this.f3442b);
                break;
            case 2:
                ((Integer) obj2).intValue();
                ((S7.b) this.f3443c).Render((InterfaceC3500o) obj, C3474b.t(this.f3442b | 1));
                break;
            case 3:
                int intValue = ((Integer) obj2).intValue();
                a2 = AddressComponent.a((AddressComponent) this.f3443c, this.f3442b, (InterfaceC3500o) obj, intValue);
                break;
            case 4:
                int intValue2 = ((Integer) obj2).intValue();
                AuthenticationView$lambda$4 = CheckoutKMPRememberMe.AuthenticationView$lambda$4((CheckoutKMPRememberMe) this.f3443c, this.f3442b, (InterfaceC3500o) obj, intValue2);
                break;
            case 5:
                int intValue3 = ((Integer) obj2).intValue();
                a10 = WalletComponent.a((WalletComponent) this.f3443c, this.f3442b, (InterfaceC3500o) obj, intValue3);
                break;
            case 6:
                int intValue4 = ((Integer) obj2).intValue();
                a11 = WalletComponentViewRenderer.a((WalletComponentViewRenderer) this.f3443c, this.f3442b, (InterfaceC3500o) obj, intValue4);
                break;
            case 7:
                ((Integer) obj2).intValue();
                ((C4345a) this.f3443c).Render((InterfaceC3500o) obj, C3474b.t(this.f3442b | 1));
                break;
            default:
                ((Integer) obj2).intValue();
                ((k) this.f3443c).d((InterfaceC3500o) obj, C3474b.t(this.f3442b | 1));
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ g(InterfaceC4837r interfaceC4837r, int i10, int i11) {
        this.f3441a = 1;
        this.f3443c = interfaceC4837r;
        this.f3442b = i11;
    }
}
