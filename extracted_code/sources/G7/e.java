package G7;

import D.I;
import O7.g;
import P.Y;
import P9.m;
import V9.h;
import W9.o;
import Z9.f;
import android.text.TextUtils;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import androidx.lifecycle.i0;
import ca.C1599a;
import com.adjust.sdk.network.ErrorCodes;
import com.checkout.components.interfaces.uicustomisation.BorderRadius;
import com.checkout.components.interfaces.uicustomisation.designtoken.ColorTokens;
import com.checkout.components.interfaces.uicustomisation.designtoken.DefaultColors;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.interfaces.uicustomisation.font.Font;
import com.checkout.components.interfaces.uicustomisation.font.FontName;
import com.checkout.components.interfaces.uicustomisation.font.FontStyle;
import com.checkout.components.interfaces.uicustomisation.font.FontWeight;
import com.checkout.components.ui.model.CardScheme;
import com.checkout.components.ui.utils.extensions.Utils;
import com.google.android.gms.auth.api.signin.internal.i;
import com.talabat.R;
import dl.J;
import ea.AbstractC3190a;
import hh.C3598b;
import i1.InterfaceC3644G;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import n7.InterfaceC4343a;
import n7.InterfaceC4344b;
import nf.C4430a;
import o7.C4490a;
import o7.C4491b;
import rh.InterfaceC4725d;
import s7.C4785b;
import s7.C4789f;
import y7.C5324a;

/* loaded from: classes3.dex */
public final class e implements i0, InterfaceC4343a {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC4344b f5593a;

    /* renamed from: b, reason: collision with root package name */
    public C4490a f5594b;

    public e(InterfaceC4344b injector) {
        Intrinsics.d(injector, "injector");
        this.f5593a = injector;
    }

    @Override // androidx.lifecycle.i0
    public final f0 create(Class modelClass) {
        d bVar;
        ColorTokens colorTokens;
        Map<FontName, Font> fonts;
        Map<FontName, Font> fonts2;
        ColorTokens colorTokens2;
        Map<FontName, Font> fonts3;
        Map<FontName, Font> fonts4;
        ColorTokens colorTokens3;
        ColorTokens colorTokens4;
        Map<FontName, Font> fonts5;
        Map<FontName, Font> fonts6;
        D7.a aVar;
        Font font;
        ColorTokens colorTokens5;
        ColorTokens colorTokens6;
        Map<FontName, Font> fonts7;
        Map<FontName, Font> fonts8;
        Intrinsics.d(modelClass, "modelClass");
        ((p7.a) this.f5593a).a(this);
        C4490a c4490a = this.f5594b;
        if (c4490a == null) {
            Intrinsics.k("subComponentProvider");
            throw null;
        }
        C4491b c4491b = ((C4490a) c4490a.get()).f53406b;
        InterfaceC4725d interfaceC4725d = c4491b.f53427t;
        I i10 = c4491b.f53419j;
        InterfaceC4725d interfaceC4725d2 = c4491b.f53426s;
        DesignTokens designTokens = c4491b.f53410a;
        InterfaceC4725d interfaceC4725d3 = c4491b.u;
        C4430a c4430a = c4491b.f53411b;
        if (Intrinsics.areEqual(modelClass, I7.a.class)) {
            V9.e p10 = C4430a.p(new m(2), q7.c.f(c4430a, new m(2)), new m(1));
            V9.d q5 = C4430a.q(new h(), q7.b.g(c4430a, new V9.c()));
            m mVar = new m(2);
            h hVar = new h();
            m mVar2 = new m(1);
            D7.a aVar2 = (D7.a) interfaceC4725d.get();
            g gVar = (g) interfaceC4725d3.get();
            O8.a resourceProvider = (O8.a) interfaceC4725d2.get();
            Intrinsics.d(resourceProvider, "resourceProvider");
            C1599a c1599a = C1599a.f23651a;
            String a2 = resourceProvider.a(R.string.cko_card_number);
            BorderRadius borderFormRadius = designTokens != null ? designTokens.getBorderFormRadius() : null;
            ColorTokens colorTokens7 = designTokens != null ? designTokens.getColorTokens() : null;
            if (designTokens == null || (fonts8 = designTokens.getFonts()) == null) {
                aVar = aVar2;
                font = null;
            } else {
                aVar = aVar2;
                font = fonts8.get(FontName.Label);
            }
            Z9.d dVar = new Z9.d(C1599a.f(c1599a, null, a2, borderFormRadius, colorTokens7, (designTokens == null || (fonts7 = designTokens.getFonts()) == null) ? null : fonts7.get(FontName.Input), font, 443), new Z9.g((String) null, (Integer) null, new Z9.h(12, AbstractC3190a.f44009a, (FontStyle) null, (FontWeight) null, (designTokens == null || (colorTokens6 = designTokens.getColorTokens()) == null) ? DefaultColors.ERROR : colorTokens6.getColorError(), (o) null, (Integer) null, (Integer) null, ErrorCodes.PROTOCOL_EXCEPTION), 11), (Integer) CollectionsKt.b0(CardScheme.UNKNOWN.getLengths()), new Y(3, 6, 115), (Z9.b) null, 48);
            String a10 = resourceProvider.a(R.string.cko_scheme_selection_header);
            Utils utils = Utils.INSTANCE;
            bVar = new I7.a(p10, q5, mVar, hVar, mVar2, aVar, gVar, new C4785b(dVar, C1599a.h(a10, utils.secondaryColor(designTokens), utils.footnoteFont(designTokens), null, null, null, 242), new Z9.c(Integer.valueOf(R.drawable.cko_ic_info), Long.valueOf(utils.secondaryColor(designTokens)), null, null, null, 252), C1599a.e(), new C4789f(C1599a.h(resourceProvider.a(R.string.cko_scheme_selection_header), utils.primaryColor(designTokens), utils.subheadingFont(designTokens), null, null, null, 242), C1599a.h(resourceProvider.a(R.string.cko_scheme_selection_description), utils.secondaryColor(designTokens), utils.footnoteFont(designTokens), null, null, null, 242), new Z9.c(Integer.valueOf(R.drawable.cko_ic_close), Long.valueOf(utils.primaryColor(designTokens)), 14, 14, null, 240), (designTokens == null || (colorTokens5 = designTokens.getColorTokens()) == null) ? 4294967295L : colorTokens5.getColorBackground())), (O8.a) interfaceC4725d2.get(), (C5324a) c4491b.f53428v.get(), (P8.b) c4491b.f53429w.get(), c4491b.f53410a, i10, c4491b.f53420k, c4491b.f53421l, new i(c4491b.m, (g) interfaceC4725d3.get(), (O8.a) interfaceC4725d2.get()), c4491b.n);
        } else if (Intrinsics.areEqual(modelClass, J7.a.class)) {
            V9.e p11 = C4430a.p(new m(2), q7.c.f(c4430a, new m(2)), new m(1));
            V9.d q10 = C4430a.q(new h(), q7.b.g(c4430a, new V9.c()));
            D7.a aVar3 = (D7.a) interfaceC4725d.get();
            g gVar2 = (g) interfaceC4725d3.get();
            O8.a resourceProvider2 = (O8.a) interfaceC4725d2.get();
            Intrinsics.d(resourceProvider2, "resourceProvider");
            bVar = new J7.a(p11, q10, aVar3, gVar2, new Z9.d(f.a(C1599a.f(C1599a.f23651a, null, resourceProvider2.a(R.string.cko_card_security_code_placeholder), designTokens != null ? designTokens.getBorderFormRadius() : null, designTokens != null ? designTokens.getColorTokens() : null, (designTokens == null || (fonts5 = designTokens.getFonts()) == null) ? null : fonts5.get(FontName.Input), (designTokens == null || (fonts6 = designTokens.getFonts()) == null) ? null : fonts6.get(FontName.Label), 507), null, null, Z9.c.a(C1599a.i(null, null), 2131230880, (designTokens == null || (colorTokens4 = designTokens.getColorTokens()) == null) ? null : Long.valueOf(colorTokens4.getColorPrimary()), null, null, null, null, 252), 15871), new Z9.g((String) null, (Integer) null, new Z9.h(12, AbstractC3190a.f44009a, (FontStyle) null, (FontWeight) null, (designTokens == null || (colorTokens3 = designTokens.getColorTokens()) == null) ? DefaultColors.ERROR : colorTokens3.getColorError(), (o) null, (Integer) null, (Integer) null, ErrorCodes.PROTOCOL_EXCEPTION), 11), (Integer) CollectionsKt.b0(CardScheme.UNKNOWN.getCvvLength()), new Y(3, 7, 115), new Z9.b(new W9.h(0, 16, 0, 11, 0), 7), 16), (O8.a) interfaceC4725d2.get(), i10);
        } else if (Intrinsics.areEqual(modelClass, L7.a.class)) {
            V9.e p12 = C4430a.p(new m(2), q7.c.f(c4430a, new m(2)), new m(1));
            V9.d q11 = C4430a.q(new h(), q7.b.g(c4430a, new V9.c()));
            D7.a aVar4 = (D7.a) interfaceC4725d.get();
            g gVar3 = (g) interfaceC4725d3.get();
            O8.a resourceProvider3 = (O8.a) interfaceC4725d2.get();
            Locale locale = c4491b.f53421l;
            Intrinsics.d(resourceProvider3, "resourceProvider");
            Intrinsics.d(locale, "locale");
            bVar = new L7.a(p12, q11, aVar4, gVar3, new Z9.d(C1599a.f(C1599a.f23651a, j0.f.i(resourceProvider3.a(R.string.cko_card_expiry_date_placeholder_month), "/", resourceProvider3.a(R.string.cko_card_expiry_date_placeholder_year)), resourceProvider3.a(R.string.cko_card_expiry_date), designTokens != null ? designTokens.getBorderFormRadius() : null, designTokens != null ? designTokens.getColorTokens() : null, (designTokens == null || (fonts3 = designTokens.getFonts()) == null) ? null : fonts3.get(FontName.Input), (designTokens == null || (fonts4 = designTokens.getFonts()) == null) ? null : fonts4.get(FontName.Label), 506), new Z9.g((String) null, (Integer) null, new Z9.h(12, AbstractC3190a.f44009a, (FontStyle) null, (FontWeight) null, (designTokens == null || (colorTokens2 = designTokens.getColorTokens()) == null) ? DefaultColors.ERROR : colorTokens2.getColorError(), (o) null, (Integer) null, (Integer) null, ErrorCodes.PROTOCOL_EXCEPTION), 11), (Integer) 4, new Y(3, 6, 115), (InterfaceC3644G) new Jf.b(TextUtils.getLayoutDirectionFromLocale(locale) == 1), C1599a.e()), (O8.a) interfaceC4725d2.get(), i10);
        } else {
            if (!Intrinsics.areEqual(modelClass, H7.b.class)) {
                throw new IllegalArgumentException("Unknown ViewModel class: ".concat(modelClass.getName()));
            }
            V9.e p13 = C4430a.p(new m(2), q7.c.f(c4430a, new m(2)), new m(1));
            V9.d q12 = C4430a.q(new h(), q7.b.g(c4430a, new V9.c()));
            g gVar4 = (g) interfaceC4725d3.get();
            O8.a resourceProvider4 = (O8.a) interfaceC4725d2.get();
            G8.g gVar5 = c4491b.f53422o;
            Intrinsics.d(resourceProvider4, "resourceProvider");
            int U10 = androidx.room.I.U(gVar5 != null ? gVar5.f5606e : 255, 1, 255);
            bVar = new H7.b(p13, q12, gVar4, (O8.a) interfaceC4725d2.get(), new Z9.d(C1599a.f(C1599a.f23651a, null, resourceProvider4.a(R.string.cko_card_holder_name), designTokens != null ? designTokens.getBorderFormRadius() : null, designTokens != null ? designTokens.getColorTokens() : null, (designTokens == null || (fonts = designTokens.getFonts()) == null) ? null : fonts.get(FontName.Input), (designTokens == null || (fonts2 = designTokens.getFonts()) == null) ? null : fonts2.get(FontName.Label), 507), new Z9.g((String) null, (Integer) null, new Z9.h(12, AbstractC3190a.f44009a, (FontStyle) null, (FontWeight) null, (designTokens == null || (colorTokens = designTokens.getColorTokens()) == null) ? DefaultColors.ERROR : colorTokens.getColorError(), (o) null, (Integer) null, (Integer) null, ErrorCodes.PROTOCOL_EXCEPTION), 11), Integer.valueOf(U10), new Y(0, 6, 119), C1599a.e(), 16), i10);
        }
        if (bVar.f5590G.compareAndSet(false, true)) {
            J.x(g0.e(bVar), null, null, new C3598b(bVar, null, 5), 3);
        }
        return (f0) modelClass.cast(bVar);
    }
}
