package D9;

import A0.M;
import G0.C0397f;
import Ol.l;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.ui.utils.extensions.Utils;
import com.talabat.R;
import e0.AbstractC3105f0;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import t0.C4834o;

/* loaded from: classes3.dex */
public final /* synthetic */ class d implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3430a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DesignTokens f3431b;

    public /* synthetic */ d(DesignTokens designTokens, int i10) {
        this.f3430a = i10;
        this.f3431b = designTokens;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f3430a;
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        int intValue = ((Integer) obj2).intValue();
        switch (i10) {
            case 0:
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
                    C0397f C9 = K0.c.C();
                    Utils utils = Utils.INSTANCE;
                    AbstractC3105f0.b(C9, null, null, utils.m15toComposeColorvNxB06k(utils.primaryColor(this.f3431b)), c3507s, 48, 4);
                } else {
                    c3507s.Q();
                }
                break;
            default:
                C3507s c3507s2 = (C3507s) interfaceC3500o;
                if (c3507s2.N(intValue & 1, (intValue & 3) != 2)) {
                    AbstractC3105f0.a(Ol.d.G(R.drawable.cko_ic_cross, c3507s2, 0), l.d0(c3507s2, R.string.cko_remember_me_close), androidx.compose.foundation.layout.c.g(C4834o.f54997a, 16), M.d(Utils.INSTANCE.primaryColor(this.f3431b)), c3507s2, 384, 0);
                } else {
                    c3507s2.Q();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
