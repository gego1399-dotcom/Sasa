package I1;

import O1.k;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import androidx.room.I;
import com.adjust.sdk.Constants;
import java.io.IOException;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public class h extends I {
    public static Font a2(FontFamily fontFamily, int i10) {
        FontStyle fontStyle = new FontStyle((i10 & 1) != 0 ? 700 : Constants.MINIMAL_ERROR_STATUS_CODE, (i10 & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int d22 = d2(fontStyle, font.getStyle());
        for (int i11 = 1; i11 < fontFamily.getSize(); i11++) {
            Font font2 = fontFamily.getFont(i11);
            int d23 = d2(fontStyle, font2.getStyle());
            if (d23 < d22) {
                font = font2;
                d22 = d23;
            }
        }
        return font;
    }

    public static int d2(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    public final FontFamily b2(k[] kVarArr, ContentResolver contentResolver) {
        Font font;
        String str;
        ParcelFileDescriptor openFileDescriptor;
        FontFamily.Builder builder = null;
        for (k kVar : kVarArr) {
            if (Objects.equals(kVar.f11037a.getScheme(), "systemfont")) {
                font = c2(kVar);
            } else {
                try {
                    Uri uri = kVar.f11037a;
                    str = kVar.f11041e;
                    openFileDescriptor = contentResolver.openFileDescriptor(uri, "r", null);
                } catch (IOException e10) {
                    Log.w("TypefaceCompatApi29Impl", "Font load failed", e10);
                }
                if (openFileDescriptor == null) {
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                    }
                    font = null;
                } else {
                    try {
                        Font.Builder ttcIndex = new Font.Builder(openFileDescriptor).setWeight(kVar.f11039c).setSlant(kVar.f11040d ? 1 : 0).setTtcIndex(kVar.f11038b);
                        if (!TextUtils.isEmpty(str)) {
                            ttcIndex.setFontVariationSettings(str);
                        }
                        font = ttcIndex.build();
                        openFileDescriptor.close();
                    } catch (Throwable th2) {
                        try {
                            openFileDescriptor.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                }
            }
            if (font != null) {
                if (builder == null) {
                    builder = new FontFamily.Builder(font);
                } else {
                    builder.addFont(font);
                }
            }
        }
        if (builder == null) {
            return null;
        }
        return builder.build();
    }

    public Font c2(k kVar) {
        throw new UnsupportedOperationException("Getting font from Typeface is not supported before API31");
    }

    @Override // androidx.room.I
    public final Typeface h0(Context context, H1.e eVar, Resources resources, int i10) {
        try {
            FontFamily.Builder builder = null;
            for (H1.f fVar : eVar.a()) {
                try {
                    Font build = new Font.Builder(resources, fVar.a()).setWeight(fVar.d()).setSlant(fVar.e() ? 1 : 0).setTtcIndex(fVar.b()).setFontVariationSettings(fVar.c()).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(build);
                    } else {
                        builder.addFont(build);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily build2 = builder.build();
            return new Typeface.CustomFallbackBuilder(build2).setStyle(a2(build2, i10).getStyle()).build();
        } catch (Exception e10) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e10);
            return null;
        }
    }

    @Override // androidx.room.I
    public final Typeface i0(Context context, k[] kVarArr, int i10) {
        try {
            FontFamily b22 = b2(kVarArr, context.getContentResolver());
            if (b22 == null) {
                return null;
            }
            return new Typeface.CustomFallbackBuilder(b22).setStyle(a2(b22, i10).getStyle()).build();
        } catch (Exception e10) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e10);
            return null;
        }
    }

    @Override // androidx.room.I
    public final Typeface k0(Context context, List list, int i10) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily b22 = b2((k[]) list.get(0), contentResolver);
            if (b22 == null) {
                return null;
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(b22);
            for (int i11 = 1; i11 < list.size(); i11++) {
                FontFamily b23 = b2((k[]) list.get(i11), contentResolver);
                if (b23 != null) {
                    customFallbackBuilder.addCustomFallback(b23);
                }
            }
            return customFallbackBuilder.setStyle(a2(b22, i10).getStyle()).build();
        } catch (Exception e10) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e10);
            return null;
        }
    }

    @Override // androidx.room.I
    public final Typeface l0(Context context, Resources resources, int i10, String str, int i11) {
        try {
            Font build = new Font.Builder(resources, i10).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(build).build()).setStyle(build.getStyle()).build();
        } catch (Exception e10) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e10);
            return null;
        }
    }
}
