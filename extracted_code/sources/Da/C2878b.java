package da;

import W9.h;
import W9.q;
import Z9.f;
import Z9.g;
import ca.C1599a;
import com.checkout.components.interfaces.uicustomisation.BorderRadius;
import com.checkout.components.interfaces.uicustomisation.designtoken.ColorTokens;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.interfaces.uicustomisation.font.Font;
import com.checkout.components.interfaces.uicustomisation.font.FontName;
import com.checkout.components.interfaces.uicustomisation.font.FontStyle;
import com.checkout.components.interfaces.uicustomisation.font.FontWeight;
import com.checkout.components.ui.utils.extensions.Utils;
import com.talabat.R;
import java.util.Map;

/* renamed from: da.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2878b {

    /* renamed from: d, reason: collision with root package name */
    public static final int f41871d = DesignTokens.$stable | 8;

    /* renamed from: a, reason: collision with root package name */
    public final C2877a f41872a;

    /* renamed from: b, reason: collision with root package name */
    public final DesignTokens f41873b;

    /* renamed from: c, reason: collision with root package name */
    public final C2880d f41874c;

    public C2878b(C2877a c2877a, DesignTokens designTokens, C2880d c2880d) {
        this.f41872a = c2877a;
        this.f41873b = designTokens;
        this.f41874c = c2880d;
    }

    public static /* synthetic */ g b(C2878b c2878b, int i10, FontWeight fontWeight, FontStyle fontStyle, int i11) {
        return c2878b.a(i10, Utils.INSTANCE.primaryColor(c2878b.f41873b), (i11 & 4) != 0 ? null : fontWeight, (i11 & 8) != 0 ? null : fontStyle);
    }

    public final g a(int i10, long j10, FontWeight fontWeight, FontStyle fontStyle) {
        Map<FontName, Font> fonts;
        DesignTokens designTokens = this.f41873b;
        return C1599a.h(null, j10, (designTokens == null || (fonts = designTokens.getFonts()) == null) ? null : fonts.get(FontName.Label), Integer.valueOf(i10), fontWeight, fontStyle, 131);
    }

    public final W9.c c() {
        BorderRadius borderRadius;
        Map<FontName, Font> fonts;
        Map<FontName, Font> fonts2;
        ColorTokens colorTokens;
        ColorTokens colorTokens2;
        Map<FontName, Font> fonts3;
        Map<FontName, Font> fonts4;
        C1599a c1599a = C1599a.f23651a;
        C2877a c2877a = this.f41872a;
        String a2 = c2877a.a(R.string.cko_form_search);
        DesignTokens designTokens = this.f41873b;
        if (designTokens == null || (borderRadius = designTokens.getBorderFormRadius()) == null) {
            borderRadius = new BorderRadius(30);
        }
        Font font = null;
        f a10 = f.a(C1599a.f(c1599a, a2, null, borderRadius, designTokens != null ? designTokens.getColorTokens() : null, (designTokens == null || (fonts3 = designTokens.getFonts()) == null) ? null : fonts3.get(FontName.Input), (designTokens == null || (fonts4 = designTokens.getFonts()) == null) ? null : fonts4.get(FontName.Label), 510), null, Z9.c.a(new Z9.c(null, null, 16, 30, new h(0, 10, 10, 3, 0), 227), Integer.valueOf(R.drawable.cko_ic_search), (designTokens == null || (colorTokens = designTokens.getColorTokens()) == null) ? null : Long.valueOf(colorTokens.getColorPrimary()), null, null, null, null, 252), Z9.c.a(C1599a.i(null, null), Integer.valueOf(R.drawable.cko_ic_cross_close), (designTokens == null || (colorTokens2 = designTokens.getColorTokens()) == null) ? null : Long.valueOf(colorTokens2.getColorPrimary()), null, null, null, null, 252), 15615);
        q a11 = this.f41874c.a(c2877a.a(R.string.cko_address_country_select));
        FontWeight fontWeight = FontWeight.Normal;
        FontStyle fontStyle = FontStyle.Normal;
        g b7 = b(this, 16, fontWeight, fontStyle, 2);
        Utils utils = Utils.INSTANCE;
        g a12 = a(16, utils.secondaryColor(designTokens), fontWeight, fontStyle);
        g b8 = b(this, 24, null, null, 14);
        g h6 = C1599a.h(c2877a.a(R.string.cko_form_no_matches_found), utils.primaryColor(designTokens), (designTokens == null || (fonts2 = designTokens.getFonts()) == null) ? null : fonts2.get(FontName.Subheading), 24, fontWeight, null, 194);
        String a13 = c2877a.a(R.string.cko_form_try_searching_with_another_term);
        if (designTokens != null && (fonts = designTokens.getFonts()) != null) {
            font = fonts.get(FontName.Input);
        }
        return new W9.c(b7, a12, b8, a10, h6, C1599a.h(a13, utils.secondaryColor(designTokens), font, 16, fontWeight, null, 194), a11, utils.backgroundColor(designTokens), utils.actionColor(designTokens), utils.primaryColor(designTokens));
    }
}
