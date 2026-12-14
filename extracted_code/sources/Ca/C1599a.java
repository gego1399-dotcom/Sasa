package ca;

import Ol.l;
import P.Y;
import W9.h;
import W9.n;
import W9.o;
import Z9.b;
import Z9.c;
import Z9.d;
import Z9.e;
import Z9.f;
import Z9.g;
import com.adjust.sdk.network.ErrorCodes;
import com.checkout.components.interfaces.uicustomisation.BorderRadius;
import com.checkout.components.interfaces.uicustomisation.designtoken.ColorTokens;
import com.checkout.components.interfaces.uicustomisation.designtoken.DefaultColors;
import com.checkout.components.interfaces.uicustomisation.designtoken.DefaultFonts;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.interfaces.uicustomisation.font.Font;
import com.checkout.components.interfaces.uicustomisation.font.FontFamily;
import com.checkout.components.interfaces.uicustomisation.font.FontName;
import com.checkout.components.interfaces.uicustomisation.font.FontStyle;
import com.checkout.components.interfaces.uicustomisation.font.FontWeight;
import com.checkout.components.ui.utils.extensions.Utils;
import com.talabat.R;
import ea.AbstractC3190a;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ca.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1599a {

    /* renamed from: a, reason: collision with root package name */
    public static final C1599a f23651a = new C1599a();

    public static g a(String str, DesignTokens designTokens) {
        Font subheading;
        Map<FontName, Font> fonts;
        long secondaryColor = Utils.INSTANCE.secondaryColor(designTokens);
        if (designTokens == null || (fonts = designTokens.getFonts()) == null || (subheading = fonts.get(FontName.Subheading)) == null) {
            subheading = DefaultFonts.INSTANCE.getSUBHEADING();
        }
        return h(str, secondaryColor, subheading, null, null, null, 240);
    }

    public static d c(C1599a c1599a, String str, DesignTokens designTokens, h hVar, Y y6, b bVar, int i10) {
        if ((i10 & 1) != 0) {
            str = "";
        }
        String str2 = str;
        DesignTokens designTokens2 = (i10 & 2) != 0 ? null : designTokens;
        h hVar2 = (i10 & 4) != 0 ? null : hVar;
        if ((i10 & 8) != 0) {
            y6 = Y.f11744d;
        }
        return c1599a.b(str2, designTokens2, hVar2, y6, (i10 & 16) != 0 ? new b(new h(0, 16, 16, 3, 0), 7) : bVar);
    }

    public static b e() {
        return new b(new h(0, 0, 0, 15, 0), 7);
    }

    public static f f(C1599a c1599a, String str, String str2, BorderRadius borderRadius, ColorTokens colorTokens, Font font, Font font2, int i10) {
        FontFamily fontFamily;
        FontWeight fontWeight;
        FontStyle fontStyle;
        e eVar;
        Integer letterSpacing;
        Integer lineHeight;
        String placeholderText = (i10 & 1) != 0 ? "" : str;
        String labelText = (i10 & 4) == 0 ? str2 : "";
        Y y6 = Y.f11744d;
        int i11 = 0;
        boolean z5 = (i10 & 64) == 0;
        Intrinsics.d(placeholderText, "placeholderText");
        Intrinsics.d(labelText, "labelText");
        long colorPrimary = colorTokens != null ? colorTokens.getColorPrimary() : DefaultColors.PRIMARY;
        int fontSize = font != null ? font.getFontSize() : 16;
        if (font == null || (fontFamily = font.getFontFamily()) == null) {
            fontFamily = AbstractC3190a.f44009a;
        }
        FontFamily fontFamily2 = fontFamily;
        if (font == null || (fontWeight = font.getFontWeight()) == null) {
            fontWeight = FontWeight.Normal;
        }
        FontWeight fontWeight2 = fontWeight;
        if (font == null || (fontStyle = font.getFontStyle()) == null) {
            fontStyle = FontStyle.Normal;
        }
        FontStyle fontStyle2 = fontStyle;
        int intValue = (font == null || (lineHeight = font.getLineHeight()) == null) ? 24 : lineHeight.intValue();
        if (font != null && (letterSpacing = font.getLetterSpacing()) != null) {
            i11 = letterSpacing.intValue();
        }
        Z9.h hVar = new Z9.h(fontSize, fontFamily2, fontStyle2, fontWeight2, colorPrimary, (o) null, Integer.valueOf(intValue), Integer.valueOf(i11), 224);
        Z9.h R5 = l.R(colorTokens != null ? Long.valueOf(colorTokens.getColorDisabled()) : null, font2);
        Z9.h R10 = l.R(colorTokens != null ? Long.valueOf(colorTokens.getColorDisabled()) : null, font2);
        c i12 = z5 ? i(null, null) : null;
        long colorFormBackground = colorTokens != null ? colorTokens.getColorFormBackground() : 0L;
        if (colorTokens != null) {
            eVar = new e(borderRadius == null ? new BorderRadius(4) : borderRadius, colorTokens.getColorAction(), colorTokens.getColorFormBorder(), colorTokens.getColorDisabled(), colorTokens.getColorError(), 1);
        } else {
            eVar = new e(borderRadius == null ? new BorderRadius(4) : borderRadius, 0L, 0L, 0L, 0L, 61);
        }
        Z9.h hVar2 = (9216 & 1) != 0 ? new Z9.h(0, (FontFamily) null, (FontStyle) null, (FontWeight) null, 0L, (o) null, (Integer) null, (Integer) null, 1023) : hVar;
        String str3 = (9216 & 2) != 0 ? "" : placeholderText;
        Z9.h hVar3 = (9216 & 8) != 0 ? new Z9.h(0, (FontFamily) null, (FontStyle) null, (FontWeight) null, 0L, (o) null, (Integer) null, (Integer) null, 1023) : R5;
        String str4 = (9216 & 16) != 0 ? "" : labelText;
        Z9.h hVar4 = (9216 & 64) != 0 ? new Z9.h(0, (FontFamily) null, (FontStyle) null, (FontWeight) null, 0L, (o) null, (Integer) null, (Integer) null, 1023) : R10;
        e eVar2 = (9216 & 128) != 0 ? new e(null, 0L, 0L, 0L, 0L, 63) : eVar;
        c cVar = (9216 & 512) != 0 ? null : i12;
        if ((9216 & 2048) != 0) {
            y6 = Y.f11744d;
        }
        Y y10 = y6;
        if ((9216 & 4096) != 0) {
            colorFormBackground = 0;
        }
        return new f(hVar2, str3, null, hVar3, str4, null, hVar4, eVar2, null, cVar, y10, colorFormBackground, true);
    }

    public static Z9.a g(String text, Long l10, Long l11, Long l12, BorderRadius borderRadius, Font font, h hVar, int i10) {
        h hVar2 = (i10 & 512) != 0 ? new h(20, 0, 0, 12, 0) : hVar;
        Intrinsics.d(text, "text");
        long longValue = l10 != null ? l10.longValue() : 4294967295L;
        return new Z9.a(l11 != null ? l11.longValue() : DefaultColors.ACTION, DefaultColors.DISABLED, l12 != null ? l12.longValue() : DefaultColors.SUCCESS, longValue, 0L, n.f17842b, borderRadius == null ? new BorderRadius(4) : borderRadius, h(text, l10 != null ? l10.longValue() : 4294967295L, font, null, null, null, 240), new b(hVar2, 7));
    }

    public static g h(String str, long j10, Font font, Integer num, FontWeight fontWeight, FontStyle fontStyle, int i10) {
        FontFamily fontFamily;
        FontWeight fontWeight2;
        FontStyle fontStyle2;
        Integer letterSpacing;
        Integer lineHeight;
        FontStyle fontStyle3;
        FontWeight fontWeight3;
        o oVar = o.f17845b;
        String str2 = (i10 & 1) != 0 ? "" : str;
        Integer num2 = (i10 & 16) != 0 ? null : num;
        FontWeight fontWeight4 = (i10 & 32) != 0 ? null : fontWeight;
        FontStyle fontStyle4 = (i10 & 64) != 0 ? null : fontStyle;
        if ((i10 & 128) != 0) {
            oVar = o.f17844a;
        }
        o oVar2 = oVar;
        int fontSize = font != null ? font.getFontSize() : num2 != null ? num2.intValue() : 14;
        if (font == null || (fontFamily = font.getFontFamily()) == null) {
            fontFamily = AbstractC3190a.f44009a;
        }
        FontFamily fontFamily2 = fontFamily;
        if (font == null || (fontWeight3 = font.getFontWeight()) == null) {
            if (fontWeight4 == null) {
                fontWeight4 = FontWeight.Medium;
            }
            fontWeight2 = fontWeight4;
        } else {
            fontWeight2 = fontWeight3;
        }
        if (font == null || (fontStyle3 = font.getFontStyle()) == null) {
            if (fontStyle4 == null) {
                fontStyle4 = FontStyle.Normal;
            }
            fontStyle2 = fontStyle4;
        } else {
            fontStyle2 = fontStyle3;
        }
        return new g(str2, (Integer) null, new Z9.h(fontSize, fontFamily2, fontStyle2, fontWeight2, j10, oVar2, Integer.valueOf((font == null || (lineHeight = font.getLineHeight()) == null) ? 20 : lineHeight.intValue()), Integer.valueOf((font == null || (letterSpacing = font.getLetterSpacing()) == null) ? 0 : letterSpacing.intValue()), 192), 8);
    }

    public static c i(Long l10, Integer num) {
        return new c(num, l10, 16, 30, new h(0, 10, 10, 3, 0), 224);
    }

    public d b(String text, DesignTokens designTokens, h hVar, Y keyboardOptions, b containerStyle) {
        ColorTokens colorTokens;
        Map<FontName, Font> fonts;
        Map<FontName, Font> fonts2;
        Intrinsics.d(text, "text");
        Intrinsics.d(keyboardOptions, "keyboardOptions");
        Intrinsics.d(containerStyle, "containerStyle");
        return new d(f(this, null, text, designTokens != null ? designTokens.getBorderFormRadius() : null, designTokens != null ? designTokens.getColorTokens() : null, (designTokens == null || (fonts = designTokens.getFonts()) == null) ? null : fonts.get(FontName.Input), (designTokens == null || (fonts2 = designTokens.getFonts()) == null) ? null : fonts2.get(FontName.Label), 507), new g((String) null, (Integer) null, new Z9.h(13, AbstractC3190a.f44009a, (FontStyle) null, (FontWeight) null, (designTokens == null || (colorTokens = designTokens.getColorTokens()) == null) ? DefaultColors.ERROR : colorTokens.getColorError(), (o) null, (Integer) null, (Integer) null, ErrorCodes.PROTOCOL_EXCEPTION), 11), (Integer) null, keyboardOptions, hVar != null ? new b(containerStyle.f19180a, containerStyle.f19181b, containerStyle.f19182c, hVar) : containerStyle, 20);
    }

    public d d(h hVar, String labelText, DesignTokens designTokens) {
        ColorTokens colorTokens;
        Map<FontName, Font> fonts;
        Map<FontName, Font> fonts2;
        Intrinsics.d(labelText, "labelText");
        return d.a(c(this, null, designTokens, hVar, null, null, 25), f.a(f(this, null, labelText, designTokens != null ? designTokens.getBorderFormRadius() : null, designTokens != null ? designTokens.getColorTokens() : null, (designTokens == null || (fonts = designTokens.getFonts()) == null) ? null : fonts.get(FontName.Input), (designTokens == null || (fonts2 = designTokens.getFonts()) == null) ? null : fonts2.get(FontName.Label), 507), Utils.INSTANCE.toInputFieldBorderStyle(designTokens), null, c.a(i(null, null), Integer.valueOf(R.drawable.cko_ic_dropdown), (designTokens == null || (colorTokens = designTokens.getColorTokens()) == null) ? null : Long.valueOf(colorTokens.getColorPrimary()), new h(0, 0, 0, 0), null, null, null, 224), 15743));
    }
}
