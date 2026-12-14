package M7;

import O7.g;
import P9.m;
import V9.h;
import androidx.lifecycle.f0;
import androidx.lifecycle.i0;
import ca.C1599a;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.interfaces.uicustomisation.font.Font;
import com.checkout.components.ui.utils.extensions.Utils;
import com.talabat.R;
import kotlin.jvm.internal.Intrinsics;
import n7.InterfaceC4343a;
import n7.InterfaceC4344b;
import o7.C4490a;
import o7.C4491b;
import rh.InterfaceC4725d;

/* loaded from: classes3.dex */
public final class b implements i0, InterfaceC4343a {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC4344b f10210a;

    /* renamed from: b, reason: collision with root package name */
    public C4490a f10211b;

    public b(InterfaceC4344b injector) {
        Intrinsics.d(injector, "injector");
        this.f10210a = injector;
    }

    @Override // androidx.lifecycle.i0
    public final f0 create(Class modelClass) {
        Intrinsics.d(modelClass, "modelClass");
        ((p7.a) this.f10210a).a(this);
        C4490a c4490a = this.f10211b;
        if (c4490a == null) {
            Intrinsics.k("subComponentProvider");
            throw null;
        }
        C4491b c4491b = ((C4490a) c4490a.get()).f53406b;
        InterfaceC4725d interfaceC4725d = c4491b.f53426s;
        DesignTokens designTokens = c4491b.f53410a;
        O8.a resourceProvider = (O8.a) interfaceC4725d.get();
        Intrinsics.d(resourceProvider, "resourceProvider");
        String a2 = resourceProvider.a(R.string.cko_pay_button);
        Utils utils = Utils.INSTANCE;
        long actionColor = utils.actionColor(designTokens);
        long inverseColor = utils.inverseColor(designTokens);
        Font buttonFont = utils.buttonFont(designTokens);
        return new d(C1599a.g(a2, Long.valueOf(inverseColor), Long.valueOf(actionColor), Long.valueOf(utils.successColor(designTokens)), utils.borderButtonRadius(designTokens), buttonFont, null, 562), new V9.b(new m(1), new m(2)), new V9.a(new h()), (g) c4491b.u.get(), (B7.a) c4491b.f53409C.get(), (O8.a) interfaceC4725d.get(), c4491b.f53412c, c4491b.f53413d, c4491b.f53414e, c4491b.f53415f, c4491b.f53416g, c4491b.f53417h);
    }
}
