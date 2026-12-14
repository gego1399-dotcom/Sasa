package com.checkout.components.ui.utils.extensions;

import A.B;
import A0.M;
import O.f;
import O.g;
import Rh.C;
import Z9.e;
import android.content.Context;
import com.checkout.components.interfaces.model.contact.Country;
import com.checkout.components.interfaces.uicustomisation.BorderRadius;
import com.checkout.components.interfaces.uicustomisation.designtoken.ColorTokens;
import com.checkout.components.interfaces.uicustomisation.designtoken.DefaultBorderRadius;
import com.checkout.components.interfaces.uicustomisation.designtoken.DefaultColors;
import com.checkout.components.interfaces.uicustomisation.designtoken.DefaultFonts;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.interfaces.uicustomisation.font.Font;
import com.checkout.components.interfaces.uicustomisation.font.FontName;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.p;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\b\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\r\u001a\u00020\f*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0011\u001a\u00020\u0010*\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u0010*\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0013\u0010\u0012J\u0013\u0010\u0014\u001a\u00020\u0010*\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0014\u0010\u0012J\u0013\u0010\u0015\u001a\u00020\u0010*\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0015\u0010\u0012J\u0013\u0010\u0016\u001a\u00020\u0010*\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0016\u0010\u0012J\u0013\u0010\u0017\u001a\u00020\u0010*\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0017\u0010\u0012J\u0013\u0010\u0018\u001a\u00020\u0004*\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u0004*\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u001a\u0010\u0019J\u0013\u0010\u001b\u001a\u00020\u0004*\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u001b\u0010\u0019J\u0013\u0010\u001c\u001a\u00020\u0004*\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u001c\u0010\u0019J\u0013\u0010\u001d\u001a\u00020\u0004*\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u001d\u0010\u0019J\u0013\u0010\u001e\u001a\u00020\u0004*\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u001e\u0010\u0019J\u0013\u0010\u001f\u001a\u00020\u0004*\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u001f\u0010\u0019J\u0013\u0010 \u001a\u00020\u0004*\u0004\u0018\u00010\u000f¢\u0006\u0004\b \u0010\u0019J\u0013\u0010!\u001a\u00020\u0004*\u0004\u0018\u00010\u000f¢\u0006\u0004\b!\u0010\u0019J\u0013\u0010\"\u001a\u00020\u0004*\u0004\u0018\u00010\u000f¢\u0006\u0004\b\"\u0010\u0019J\u0013\u0010#\u001a\u00020\u0004*\u0004\u0018\u00010\u000f¢\u0006\u0004\b#\u0010\u0019J\u0013\u0010%\u001a\u00020$*\u0004\u0018\u00010\u000f¢\u0006\u0004\b%\u0010&J\u0013\u0010'\u001a\u00020$*\u0004\u0018\u00010\u000f¢\u0006\u0004\b'\u0010&J\u0013\u0010)\u001a\u00020(*\u0004\u0018\u00010\u000f¢\u0006\u0004\b)\u0010*J\u0013\u0010+\u001a\u00020(*\u0004\u0018\u00010\u000f¢\u0006\u0004\b+\u0010*J\u0013\u0010-\u001a\u00020,*\u0004\u0018\u00010\u000f¢\u0006\u0004\b-\u0010.J\u0011\u00100\u001a\u00020\n*\u00020/¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\t2\b\u00102\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b3\u00104J3\u00108\u001a\u00020\f2\u0006\u00105\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u00106\u001a\u00020\n2\n\b\u0002\u00107\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b8\u00109J\u001d\u0010<\u001a\u00020\f2\u0006\u0010:\u001a\u00020\f2\u0006\u0010;\u001a\u00020\f¢\u0006\u0004\b<\u0010=J\u0013\u0010>\u001a\u00020(*\u00020$H\u0002¢\u0006\u0004\b>\u0010?R\u0014\u0010@\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010C\u001a\u00020B8\u0002X\u0082T¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010F\u001a\u00020E8\u0002X\u0082T¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006H"}, d2 = {"Lcom/checkout/components/ui/utils/extensions/Utils;", "", "<init>", "()V", "", "LA0/u;", "toComposeColor-vNxB06k", "(J)J", "toComposeColor", "Lcom/checkout/components/interfaces/model/contact/Country;", "", "isRTL", "", "dialingCode", "(Lcom/checkout/components/interfaces/model/contact/Country;Z)Ljava/lang/String;", "Lcom/checkout/components/interfaces/uicustomisation/designtoken/DesignTokens;", "Lcom/checkout/components/interfaces/uicustomisation/font/Font;", "labelFont", "(Lcom/checkout/components/interfaces/uicustomisation/designtoken/DesignTokens;)Lcom/checkout/components/interfaces/uicustomisation/font/Font;", "headingFont", "subheadingFont", "buttonFont", "inputFont", "footnoteFont", "primaryColor", "(Lcom/checkout/components/interfaces/uicustomisation/designtoken/DesignTokens;)J", "secondaryColor", "backgroundColor", "formBackgroundColor", "borderColor", "errorColor", "actionColor", "disabledColor", "successColor", "inverseColor", "formBorderColor", "Lcom/checkout/components/interfaces/uicustomisation/BorderRadius;", "borderButtonRadius", "(Lcom/checkout/components/interfaces/uicustomisation/designtoken/DesignTokens;)Lcom/checkout/components/interfaces/uicustomisation/BorderRadius;", "borderFormRadius", "LO/f;", "toFormShape", "(Lcom/checkout/components/interfaces/uicustomisation/designtoken/DesignTokens;)LO/f;", "toButtonShape", "LZ9/e;", "toInputFieldBorderStyle", "(Lcom/checkout/components/interfaces/uicustomisation/designtoken/DesignTokens;)LZ9/e;", "Landroid/content/Context;", "isRtl", "(Landroid/content/Context;)Z", "field", "getDeviceCountry", "(Lcom/checkout/components/interfaces/model/contact/Country;)Lcom/checkout/components/interfaces/model/contact/Country;", "country", "withEmoji", "dialingCodeOverride", "buildPhoneCountryText", "(Lcom/checkout/components/interfaces/model/contact/Country;ZZLjava/lang/String;)Ljava/lang/String;", "countryCode", "number", "maskPhoneNumber", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "toRoundedCornerShape", "(Lcom/checkout/components/interfaces/uicustomisation/BorderRadius;)LO/f;", "LTR_UNICODE", "Ljava/lang/String;", "", "MASK_CHAR", "C", "", "VISIBLE_TRAILING_DIGITS", "I", "ui_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class Utils {
    public static final int $stable = 0;
    public static final Utils INSTANCE = new Utils();
    private static final String LTR_UNICODE = "\u200e";
    private static final char MASK_CHAR = '*';
    private static final int VISIBLE_TRAILING_DIGITS = 3;

    private Utils() {
    }

    public static /* synthetic */ String buildPhoneCountryText$default(Utils utils, Country country, boolean z5, boolean z6, String str, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z6 = true;
        }
        if ((i10 & 8) != 0) {
            str = null;
        }
        return utils.buildPhoneCountryText(country, z5, z6, str);
    }

    private final f toRoundedCornerShape(BorderRadius borderRadius) {
        return g.b(borderRadius.getTopStart(), borderRadius.getTopEnd(), borderRadius.getBottomEnd(), borderRadius.getBottomStart());
    }

    public final long actionColor(DesignTokens designTokens) {
        ColorTokens colorTokens;
        return (designTokens == null || (colorTokens = designTokens.getColorTokens()) == null) ? DefaultColors.ACTION : colorTokens.getColorAction();
    }

    public final long backgroundColor(DesignTokens designTokens) {
        ColorTokens colorTokens;
        if (designTokens == null || (colorTokens = designTokens.getColorTokens()) == null) {
            return 4294967295L;
        }
        return colorTokens.getColorBackground();
    }

    public final BorderRadius borderButtonRadius(DesignTokens designTokens) {
        BorderRadius borderButtonRadius;
        return (designTokens == null || (borderButtonRadius = designTokens.getBorderButtonRadius()) == null) ? DefaultBorderRadius.INSTANCE.getBUTTON() : borderButtonRadius;
    }

    public final long borderColor(DesignTokens designTokens) {
        ColorTokens colorTokens;
        return (designTokens == null || (colorTokens = designTokens.getColorTokens()) == null) ? DefaultColors.BORDER : colorTokens.getColorBorder();
    }

    public final BorderRadius borderFormRadius(DesignTokens designTokens) {
        BorderRadius borderFormRadius;
        return (designTokens == null || (borderFormRadius = designTokens.getBorderFormRadius()) == null) ? DefaultBorderRadius.INSTANCE.getFORM() : borderFormRadius;
    }

    public final String buildPhoneCountryText(Country country, boolean isRTL, boolean withEmoji, String dialingCodeOverride) {
        String dialingCode;
        Intrinsics.d(country, "country");
        StringBuilder sb2 = new StringBuilder();
        if (dialingCodeOverride == null || (dialingCode = "+".concat(dialingCodeOverride)) == null) {
            dialingCode = INSTANCE.dialingCode(country, false);
        }
        if (isRTL) {
            String[] strArr = {LTR_UNICODE, dialingCode};
            for (int i10 = 0; i10 < 2; i10++) {
                sb2.append(strArr[i10]);
            }
            if (withEmoji) {
                sb2.append(" " + country.emoji());
            }
        } else {
            if (withEmoji) {
                sb2.append(country.emoji() + " ");
            }
            sb2.append(dialingCode);
        }
        return sb2.toString();
    }

    public final Font buttonFont(DesignTokens designTokens) {
        Map<FontName, Font> fonts;
        Font font;
        return (designTokens == null || (fonts = designTokens.getFonts()) == null || (font = fonts.get(FontName.Button)) == null) ? DefaultFonts.INSTANCE.getBUTTON() : font;
    }

    public final String dialingCode(Country country, boolean z5) {
        Intrinsics.d(country, "<this>");
        return z5 ? j0.f.h(country.getDialingCode(), "+") : C.p("+", country.getDialingCode());
    }

    public final long disabledColor(DesignTokens designTokens) {
        ColorTokens colorTokens;
        return (designTokens == null || (colorTokens = designTokens.getColorTokens()) == null) ? DefaultColors.DISABLED : colorTokens.getColorDisabled();
    }

    public final long errorColor(DesignTokens designTokens) {
        ColorTokens colorTokens;
        return (designTokens == null || (colorTokens = designTokens.getColorTokens()) == null) ? DefaultColors.ERROR : colorTokens.getColorError();
    }

    public final Font footnoteFont(DesignTokens designTokens) {
        Map<FontName, Font> fonts;
        Font font;
        return (designTokens == null || (fonts = designTokens.getFonts()) == null || (font = fonts.get(FontName.Footnote)) == null) ? DefaultFonts.INSTANCE.getFOOTNOTE() : font;
    }

    public final long formBackgroundColor(DesignTokens designTokens) {
        ColorTokens colorTokens;
        if (designTokens == null || (colorTokens = designTokens.getColorTokens()) == null) {
            return 4294967295L;
        }
        return colorTokens.getColorFormBackground();
    }

    public final long formBorderColor(DesignTokens designTokens) {
        ColorTokens colorTokens;
        return (designTokens == null || (colorTokens = designTokens.getColorTokens()) == null) ? DefaultColors.FORM_BORDER : colorTokens.getColorFormBorder();
    }

    public final Country getDeviceCountry(Country field) {
        if (field != null) {
            return field;
        }
        Country.Companion companion = Country.INSTANCE;
        String country = Locale.getDefault().getCountry();
        Intrinsics.c(country, "getCountry(...)");
        Country fromIso3166Alpha2 = companion.fromIso3166Alpha2(country);
        return fromIso3166Alpha2 == null ? Country.UNITED_KINGDOM : fromIso3166Alpha2;
    }

    public final Font headingFont(DesignTokens designTokens) {
        Map<FontName, Font> fonts;
        Font font;
        return (designTokens == null || (fonts = designTokens.getFonts()) == null || (font = fonts.get(FontName.Heading)) == null) ? DefaultFonts.INSTANCE.getHEADING() : font;
    }

    public final Font inputFont(DesignTokens designTokens) {
        Map<FontName, Font> fonts;
        Font font;
        return (designTokens == null || (fonts = designTokens.getFonts()) == null || (font = fonts.get(FontName.Input)) == null) ? DefaultFonts.INSTANCE.getINPUT() : font;
    }

    public final long inverseColor(DesignTokens designTokens) {
        ColorTokens colorTokens;
        if (designTokens == null || (colorTokens = designTokens.getColorTokens()) == null) {
            return 4294967295L;
        }
        return colorTokens.getColorInverse();
    }

    public final boolean isRtl(Context context) {
        Intrinsics.d(context, "<this>");
        return context.getResources().getConfiguration().getLayoutDirection() == 1;
    }

    public final Font labelFont(DesignTokens designTokens) {
        Map<FontName, Font> fonts;
        Font font;
        return (designTokens == null || (fonts = designTokens.getFonts()) == null || (font = fonts.get(FontName.Label)) == null) ? DefaultFonts.INSTANCE.getLABEL() : font;
    }

    public final String maskPhoneNumber(String countryCode, String number) {
        Intrinsics.d(countryCode, "countryCode");
        Intrinsics.d(number, "number");
        String obj = StringsKt.g2(countryCode).toString();
        String obj2 = StringsKt.g2(number).toString();
        String i12 = p.i1(obj.length(), "*");
        if (obj2.length() == 0) {
            return i12;
        }
        String e22 = StringsKt.e2(3, obj2);
        int length = obj2.length() - 3;
        if (length < 0) {
            length = 0;
        }
        return B.n(i12, " ", p.i1(length, "*"), e22);
    }

    public final long primaryColor(DesignTokens designTokens) {
        ColorTokens colorTokens;
        return (designTokens == null || (colorTokens = designTokens.getColorTokens()) == null) ? DefaultColors.PRIMARY : colorTokens.getColorPrimary();
    }

    public final long secondaryColor(DesignTokens designTokens) {
        ColorTokens colorTokens;
        return (designTokens == null || (colorTokens = designTokens.getColorTokens()) == null) ? DefaultColors.SECONDARY : colorTokens.getColorSecondary();
    }

    public final Font subheadingFont(DesignTokens designTokens) {
        Map<FontName, Font> fonts;
        Font font;
        return (designTokens == null || (fonts = designTokens.getFonts()) == null || (font = fonts.get(FontName.Subheading)) == null) ? DefaultFonts.INSTANCE.getSUBHEADING() : font;
    }

    public final long successColor(DesignTokens designTokens) {
        ColorTokens colorTokens;
        return (designTokens == null || (colorTokens = designTokens.getColorTokens()) == null) ? DefaultColors.SUCCESS : colorTokens.getColorSuccess();
    }

    public final f toButtonShape(DesignTokens designTokens) {
        return toRoundedCornerShape(borderButtonRadius(designTokens));
    }

    /* renamed from: toComposeColor-vNxB06k, reason: not valid java name */
    public final long m15toComposeColorvNxB06k(long j10) {
        return M.d(j10);
    }

    public final f toFormShape(DesignTokens designTokens) {
        return toRoundedCornerShape(borderFormRadius(designTokens));
    }

    public final e toInputFieldBorderStyle(DesignTokens designTokens) {
        BorderRadius borderRadius;
        if (designTokens == null || (borderRadius = designTokens.getBorderFormRadius()) == null) {
            borderRadius = new BorderRadius(4);
        }
        BorderRadius borderRadius2 = borderRadius;
        ColorTokens colorTokens = designTokens != null ? designTokens.getColorTokens() : null;
        long j10 = DefaultColors.FORM_BORDER;
        long colorFormBorder = colorTokens != null ? colorTokens.getColorFormBorder() : 4287927444L;
        long colorFormBorder2 = colorTokens != null ? colorTokens.getColorFormBorder() : 4287927444L;
        if (colorTokens != null) {
            j10 = colorTokens.getColorFormBorder();
        }
        return new e(borderRadius2, colorFormBorder2, colorFormBorder, j10, colorTokens != null ? colorTokens.getColorError() : DefaultColors.ERROR, 1);
    }
}
