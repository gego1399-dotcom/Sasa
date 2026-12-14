package da;

import W9.q;
import ca.C1599a;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.interfaces.uicustomisation.font.Font;
import com.checkout.components.interfaces.uicustomisation.font.FontName;
import com.checkout.components.interfaces.uicustomisation.font.FontWeight;
import com.checkout.components.ui.utils.extensions.Utils;
import java.util.Map;

/* renamed from: da.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2880d {

    /* renamed from: b, reason: collision with root package name */
    public static final int f41878b = DesignTokens.$stable;

    /* renamed from: a, reason: collision with root package name */
    public final DesignTokens f41879a;

    public C2880d(DesignTokens designTokens) {
        this.f41879a = designTokens;
    }

    public final q a(String str) {
        Map<FontName, Font> fonts;
        DesignTokens designTokens = this.f41879a;
        Font font = (designTokens == null || (fonts = designTokens.getFonts()) == null) ? null : fonts.get(FontName.Heading);
        Utils utils = Utils.INSTANCE;
        return new q(C1599a.h(str, utils.primaryColor(designTokens), font, 28, FontWeight.SemiBold, null, 194), utils.backgroundColor(designTokens), utils.backgroundColor(designTokens), utils.primaryColor(designTokens), utils.primaryColor(designTokens));
    }
}
