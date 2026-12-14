package R9;

import a.AbstractC1046a;
import aa.C1138d;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.kmp.rememberme.shared.CheckoutKMPRememberMe;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import t0.C4834o;

/* loaded from: classes3.dex */
public final /* synthetic */ class f implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13839a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f13840b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13841c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f13842d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f13843e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f13844f;

    public /* synthetic */ f(String str, Integer num, Z9.h hVar, boolean z5, V9.g gVar) {
        this.f13841c = str;
        this.f13842d = num;
        this.f13843e = hVar;
        this.f13840b = z5;
        this.f13844f = gVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f13839a) {
            case 0:
                CheckoutKMPRememberMe checkoutKMPRememberMe = (CheckoutKMPRememberMe) this.f13841c;
                DesignTokens designTokens = (DesignTokens) this.f13842d;
                W9.p pVar = (W9.p) this.f13843e;
                Function0 function0 = (Function0) this.f13844f;
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
                int intValue = ((Integer) obj2).intValue();
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
                    float f6 = 16;
                    AbstractC1046a.e(this.f13840b, checkoutKMPRememberMe, designTokens, pVar, function0, androidx.compose.foundation.layout.b.h(C4834o.f54997a, 24, f6, f6, f6), c3507s, (CheckoutKMPRememberMe.$stable << 3) | 196608 | (DesignTokens.$stable << 6));
                } else {
                    c3507s.Q();
                }
                break;
            default:
                String str = (String) this.f13841c;
                Integer num = (Integer) this.f13842d;
                Z9.h hVar = (Z9.h) this.f13843e;
                V9.g gVar = (V9.g) this.f13844f;
                InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj;
                int intValue2 = ((Integer) obj2).intValue();
                C3507s c3507s2 = (C3507s) interfaceC3500o2;
                if (c3507s2.N(intValue2 & 1, (intValue2 & 3) != 2)) {
                    Ol.d.c((C1138d) gVar.f16920a.a(new Z9.g(str, num, hVar, this.f13840b)), new Y9.d(androidx.compose.runtime.d.j(str), androidx.compose.runtime.d.j(num), androidx.compose.runtime.d.j(Boolean.TRUE)), c3507s2, 0);
                } else {
                    c3507s2.Q();
                }
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ f(boolean z5, CheckoutKMPRememberMe checkoutKMPRememberMe, DesignTokens designTokens, W9.p pVar, Function0 function0) {
        this.f13840b = z5;
        this.f13841c = checkoutKMPRememberMe;
        this.f13842d = designTokens;
        this.f13843e = pVar;
        this.f13844f = function0;
    }
}
