package J9;

import aa.C1138d;
import com.checkout.components.rememberme.di.DiComponent;
import com.talabat.R;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final /* synthetic */ class i implements Kj.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8327a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DiComponent f8328b;

    public /* synthetic */ i(DiComponent diComponent, int i10) {
        this.f8327a = i10;
        this.f8328b = diComponent;
    }

    @Override // Kj.p
    public final Object k(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int i10;
        int i11;
        switch (this.f8327a) {
            case 0:
                Function0 goToCountryPicker = (Function0) obj;
                Function1 goToLegalWebView = (Function1) obj2;
                Function0 onCheckoutInfoClick = (Function0) obj3;
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj4;
                int intValue = ((Integer) obj5).intValue();
                Intrinsics.d(goToCountryPicker, "goToCountryPicker");
                Intrinsics.d(goToLegalWebView, "goToLegalWebView");
                Intrinsics.d(onCheckoutInfoClick, "onCheckoutInfoClick");
                if ((intValue & 6) == 0) {
                    i10 = (((C3507s) interfaceC3500o).h(goToCountryPicker) ? 4 : 2) | intValue;
                } else {
                    i10 = intValue;
                }
                if ((intValue & 48) == 0) {
                    i10 |= ((C3507s) interfaceC3500o).h(goToLegalWebView) ? 32 : 16;
                }
                if ((intValue & 384) == 0) {
                    i10 |= ((C3507s) interfaceC3500o).h(onCheckoutInfoClick) ? 256 : 128;
                }
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(i10 & 1, (i10 & 1171) != 1170)) {
                    io.sentry.config.a.c(this.f8328b, goToCountryPicker, goToLegalWebView, onCheckoutInfoClick, null, false, c3507s, (i10 << 3) & 8176, 48);
                } else {
                    c3507s.Q();
                }
                break;
            default:
                Function0 goToCountryPicker2 = (Function0) obj;
                Function1 goToLegalWebView2 = (Function1) obj2;
                Function0 onCheckoutInfoClick2 = (Function0) obj3;
                InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj4;
                int intValue2 = ((Integer) obj5).intValue();
                Intrinsics.d(goToCountryPicker2, "goToCountryPicker");
                Intrinsics.d(goToLegalWebView2, "goToLegalWebView");
                Intrinsics.d(onCheckoutInfoClick2, "onCheckoutInfoClick");
                if ((intValue2 & 6) == 0) {
                    i11 = (((C3507s) interfaceC3500o2).h(goToCountryPicker2) ? 4 : 2) | intValue2;
                } else {
                    i11 = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    i11 |= ((C3507s) interfaceC3500o2).h(goToLegalWebView2) ? 32 : 16;
                }
                if ((intValue2 & 384) == 0) {
                    i11 |= ((C3507s) interfaceC3500o2).h(onCheckoutInfoClick2) ? 256 : 128;
                }
                C3507s c3507s2 = (C3507s) interfaceC3500o2;
                if (c3507s2.N(i11 & 1, (i11 & 1171) != 1170)) {
                    DiComponent diComponent = this.f8328b;
                    B9.c styleProvider = diComponent.styleProvider();
                    V9.h hVar = styleProvider.f1700e;
                    Lazy lazy = styleProvider.f1687E;
                    W9.p pVar = new W9.p((C1138d) styleProvider.f1699d.a((Z9.g) lazy.getValue()), Y9.d.a(V9.h.b((Z9.g) lazy.getValue()), androidx.compose.runtime.d.j(styleProvider.f1696a.a(styleProvider.f1702g ? R.string.cko_card_store_for_remember_me_tc_discreet : R.string.cko_stored_card_store_for_remember_me_terms_explicit))));
                    int i12 = i11 << 3;
                    io.sentry.config.a.c(diComponent, goToCountryPicker2, goToLegalWebView2, onCheckoutInfoClick2, pVar, false, c3507s2, (i12 & 112) | 196608 | (i12 & 896) | (i12 & 7168), 0);
                } else {
                    c3507s2.Q();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
