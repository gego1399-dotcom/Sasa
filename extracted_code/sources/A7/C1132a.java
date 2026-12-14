package a7;

import B.F;
import B9.m;
import V9.h;
import W9.p;
import Z9.g;
import aa.C1138d;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ca.C1599a;
import com.checkout.address.di.AddressButtonComponent;
import com.checkout.address.ui.view.AddressButtonViewKt;
import com.checkout.components.interfaces.data.PrimitiveStateFlowRepository;
import com.checkout.components.interfaces.localisation.ComponentTranslationKey;
import com.checkout.components.interfaces.localisation.ContextExtensionsKt;
import com.checkout.components.interfaces.model.AddressComponentConfig;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.ui.utils.extensions.Utils;
import da.C2877a;
import da.C2878b;
import da.C2880d;
import h0.C3497m0;
import h0.C3507s;
import h0.InterfaceC3500o;
import j7.b;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: a7.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1132a {

    /* renamed from: a, reason: collision with root package name */
    public final AddressComponentConfig f19839a;

    /* renamed from: b, reason: collision with root package name */
    public final AddressButtonComponent f19840b;

    public C1132a(AddressComponentConfig config, AddressButtonComponent di2) {
        Intrinsics.d(config, "config");
        Intrinsics.d(di2, "di");
        this.f19839a = config;
        this.f19840b = di2;
    }

    public final void a(InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1927247847);
        int i11 = (c3507s.f(this) ? 4 : 2) | i10;
        if (c3507s.N(i11 & 1, (i11 & 3) != 2)) {
            Context context = (Context) c3507s.j(AndroidCompositionLocals_androidKt.f21099b);
            AddressComponentConfig addressComponentConfig = this.f19839a;
            Context context2 = ContextExtensionsKt.toConfigContext(context, addressComponentConfig.getLocale());
            C2880d c2880d = new C2880d(addressComponentConfig.getAppearance());
            Map<ComponentTranslationKey, String> translation = addressComponentConfig.getTranslation();
            Intrinsics.d(context2, "context");
            m mVar = new m(context2, translation, 3);
            DesignTokens appearance = addressComponentConfig.getAppearance();
            b bVar = new b(mVar, appearance, new C2878b(new C2877a(context2, addressComponentConfig.getTranslation()), addressComponentConfig.getAppearance(), c2880d), c2880d);
            AddressButtonComponent addressButtonComponent = this.f19840b;
            L8.a textLabelViewStyleMapper = addressButtonComponent.textLabelViewStyleMapper();
            Utils utils = Utils.INSTANCE;
            C1138d c1138d = (C1138d) textLabelViewStyleMapper.a(C1599a.h(null, utils.errorColor(appearance), utils.footnoteFont(appearance), null, null, null, 243));
            h textLabelStateMapper = addressButtonComponent.textLabelStateMapper();
            g h6 = C1599a.h(null, utils.errorColor(appearance), utils.footnoteFont(appearance), null, null, null, 243);
            textLabelStateMapper.getClass();
            AddressButtonViewKt.AddressButtonView(this.f19839a, addressButtonComponent.inputFieldStateMapper(), addressButtonComponent.inputFieldStyleMapper(), bVar, addressButtonComponent.errorMessageRepository(), new p(c1138d, h.b(h6)), c3507s, (PrimitiveStateFlowRepository.$stable << 12) | AddressComponentConfig.$stable | ((((DesignTokens.$stable | 8) | C2878b.f41871d) | C2880d.f41878b) << 9));
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new F(i10, 19, this);
        }
    }
}
