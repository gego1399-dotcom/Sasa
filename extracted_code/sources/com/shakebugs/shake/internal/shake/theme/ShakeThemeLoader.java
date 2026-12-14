package com.shakebugs.shake.internal.shake.theme;

import H1.l;
import android.content.Context;
import android.graphics.Typeface;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.shakebugs.shake.R;
import com.shakebugs.shake.internal.AbstractC2792t0;
import com.shakebugs.shake.theme.ShakeTheme;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\r\u001a\u00020\u000bJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\b\u0010\u0011\u001a\u0004\u0018\u00010\bJ\b\u0010\u0012\u001a\u0004\u0018\u00010\bJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0014\u001a\u00020\u0007H\u0002J\u0006\u0010\u0015\u001a\u00020\u000bJ\u0006\u0010\u0016\u001a\u00020\u000bJ\u0006\u0010\u0017\u001a\u00020\u000bJ\u0006\u0010\u0018\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0005\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b`\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/shakebugs/shake/internal/shake/theme/ShakeThemeLoader;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "fontCache", "Ljava/util/HashMap;", "", "Landroid/graphics/Typeface;", "Lkotlin/collections/HashMap;", "getAccentColor", "", "getAccentTextColor", "getBackgroundColor", "getBorderRadius", "", "getElevation", "getFontFamilyBold", "getFontFamilyMedium", "getFontFromAssets", "font", "getOutlineColor", "getSecondaryBackgroundColor", "getSecondaryTextColor", "getTextColor", "shake_productionRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ShakeThemeLoader {
    private final Context context;
    private final HashMap<String, Typeface> fontCache;

    public ShakeThemeLoader(Context context) {
        Intrinsics.d(context, "context");
        this.context = context;
        this.fontCache = new HashMap<>();
    }

    private final Typeface getFontFromAssets(String font) {
        Typeface typeface = this.fontCache.get(font);
        if (typeface != null) {
            return typeface;
        }
        Typeface newTypeface = Typeface.createFromAsset(this.context.getAssets(), font);
        HashMap<String, Typeface> hashMap = this.fontCache;
        Intrinsics.c(newTypeface, "newTypeface");
        hashMap.put(font, newTypeface);
        return newTypeface;
    }

    public final int getAccentColor() {
        try {
            ShakeTheme theme = AbstractC2792t0.e().getTheme();
            if (theme != null) {
                if (theme.getAccentColorValue() == null) {
                    return this.context.getColor(theme.getAccentColor());
                }
                Integer accentColorValue = theme.getAccentColorValue();
                if (accentColorValue != null) {
                    return accentColorValue.intValue();
                }
                return 0;
            }
        } catch (Exception unused) {
        }
        return this.context.getColor(R.color.shake_sdk_accent_color);
    }

    public final int getAccentTextColor() {
        try {
            ShakeTheme theme = AbstractC2792t0.e().getTheme();
            if (theme != null) {
                if (theme.getAccentTextColorValue() == null) {
                    return this.context.getColor(theme.getAccentTextColor());
                }
                Integer accentTextColorValue = theme.getAccentTextColorValue();
                if (accentTextColorValue != null) {
                    return accentTextColorValue.intValue();
                }
                return 0;
            }
        } catch (Exception unused) {
        }
        return this.context.getColor(R.color.shake_sdk_accent_text_color);
    }

    public final int getBackgroundColor() {
        try {
            ShakeTheme theme = AbstractC2792t0.e().getTheme();
            if (theme != null) {
                if (theme.getBackgroundColorValue() == null) {
                    return this.context.getColor(theme.getBackgroundColor());
                }
                Integer backgroundColorValue = theme.getBackgroundColorValue();
                if (backgroundColorValue != null) {
                    return backgroundColorValue.intValue();
                }
                return 0;
            }
        } catch (Exception unused) {
        }
        return this.context.getColor(R.color.shake_sdk_primary_color);
    }

    public final float getBorderRadius() {
        try {
            ShakeTheme theme = AbstractC2792t0.e().getTheme();
            if (theme != null) {
                if (theme.getBorderRadiusValue() == null) {
                    return this.context.getResources().getDimension(theme.getBorderRadius());
                }
                Float borderRadiusValue = theme.getBorderRadiusValue();
                return borderRadiusValue != null ? borderRadiusValue.floatValue() : BitmapDescriptorFactory.HUE_RED;
            }
        } catch (Exception unused) {
        }
        return this.context.getResources().getDimension(R.dimen.shake_sdk_border_radius);
    }

    public final float getElevation() {
        try {
            ShakeTheme theme = AbstractC2792t0.e().getTheme();
            if (theme != null) {
                if (theme.getElevationValue() == null) {
                    return this.context.getResources().getDimension(theme.getElevation());
                }
                Float elevationValue = theme.getElevationValue();
                return elevationValue != null ? elevationValue.floatValue() : BitmapDescriptorFactory.HUE_RED;
            }
        } catch (Exception unused) {
        }
        return this.context.getResources().getDimension(R.dimen.shake_sdk_card_elevation);
    }

    public final Typeface getFontFamilyBold() {
        try {
            ShakeTheme theme = AbstractC2792t0.e().getTheme();
            if (theme != null) {
                if (theme.getFontFamilyBoldValue() == null) {
                    return l.b(this.context, theme.getFontFamilyBold());
                }
                String fontFamilyBoldValue = theme.getFontFamilyBoldValue();
                if (fontFamilyBoldValue == null) {
                    fontFamilyBoldValue = "";
                }
                return getFontFromAssets(fontFamilyBoldValue);
            }
        } catch (Exception unused) {
        }
        return l.b(this.context, R.font.shake_sdk_roobert_bold);
    }

    public final Typeface getFontFamilyMedium() {
        try {
            ShakeTheme theme = AbstractC2792t0.e().getTheme();
            if (theme != null) {
                if (theme.getFontFamilyMediumValue() == null) {
                    return l.b(this.context, theme.getFontFamilyMedium());
                }
                String fontFamilyMediumValue = theme.getFontFamilyMediumValue();
                if (fontFamilyMediumValue == null) {
                    fontFamilyMediumValue = "";
                }
                return getFontFromAssets(fontFamilyMediumValue);
            }
        } catch (Exception unused) {
        }
        return l.b(this.context, R.font.shake_sdk_roobert_medium);
    }

    public final int getOutlineColor() {
        try {
            ShakeTheme theme = AbstractC2792t0.e().getTheme();
            if (theme != null) {
                if (theme.getOutlineColorValue() == null) {
                    return this.context.getColor(theme.getOutlineColor());
                }
                Integer outlineColorValue = theme.getOutlineColorValue();
                if (outlineColorValue != null) {
                    return outlineColorValue.intValue();
                }
                return 0;
            }
        } catch (Exception unused) {
        }
        return this.context.getColor(R.color.shake_sdk_outline_color);
    }

    public final int getSecondaryBackgroundColor() {
        try {
            ShakeTheme theme = AbstractC2792t0.e().getTheme();
            if (theme != null) {
                if (theme.getSecondaryBackgroundColorValue() == null) {
                    return this.context.getColor(theme.getSecondaryBackgroundColor());
                }
                Integer secondaryBackgroundColorValue = theme.getSecondaryBackgroundColorValue();
                if (secondaryBackgroundColorValue != null) {
                    return secondaryBackgroundColorValue.intValue();
                }
                return 0;
            }
        } catch (Exception unused) {
        }
        return this.context.getColor(R.color.shake_sdk_secondary_color);
    }

    public final int getSecondaryTextColor() {
        try {
            ShakeTheme theme = AbstractC2792t0.e().getTheme();
            if (theme != null) {
                if (theme.getSecondaryTextColorValue() == null) {
                    return this.context.getColor(theme.getSecondaryTextColor());
                }
                Integer secondaryTextColorValue = theme.getSecondaryTextColorValue();
                if (secondaryTextColorValue != null) {
                    return secondaryTextColorValue.intValue();
                }
                return 0;
            }
        } catch (Exception unused) {
        }
        return this.context.getColor(R.color.shake_sdk_secondary_text_color);
    }

    public final int getTextColor() {
        try {
            ShakeTheme theme = AbstractC2792t0.e().getTheme();
            if (theme != null) {
                if (theme.getTextColorValue() == null) {
                    return this.context.getColor(theme.getTextColor());
                }
                Integer textColorValue = theme.getTextColorValue();
                if (textColorValue != null) {
                    return textColorValue.intValue();
                }
                return 0;
            }
        } catch (Exception unused) {
        }
        return this.context.getColor(R.color.shake_sdk_primary_text_color);
    }
}
