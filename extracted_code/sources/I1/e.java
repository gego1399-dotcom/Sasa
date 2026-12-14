package I1;

import A0.AbstractC0071o;
import A2.k;
import Fi.N;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.text.PositionedGlyphs;
import android.graphics.text.TextRunShaper;
import android.os.Build;
import android.os.Handler;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import androidx.room.I;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import y.C5278v;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final I f6923a;

    /* renamed from: b, reason: collision with root package name */
    public static final C5278v f6924b;

    /* renamed from: c, reason: collision with root package name */
    public static Paint f6925c;

    static {
        Trace.beginSection(k.c0("TypefaceCompat static init"));
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            f6923a = new i();
        } else if (i10 >= 29) {
            f6923a = new h();
        } else if (i10 >= 28) {
            f6923a = new g();
        } else {
            f6923a = new f();
        }
        f6924b = new C5278v(16);
        f6925c = null;
        Trace.endSection();
    }

    public static Typeface a(Context context, H1.d dVar, Resources resources, int i10, String str, int i11, int i12, H1.b bVar, boolean z5) {
        Typeface h02;
        Typeface build;
        FontFamily build2;
        boolean z6 = dVar instanceof H1.g;
        C5278v c5278v = f6924b;
        if (z6) {
            H1.g gVar = (H1.g) dVar;
            String c2 = gVar.c();
            if (TextUtils.isEmpty(c2) || (build = c(c2)) == null) {
                ArrayList arrayList = (ArrayList) gVar.b();
                if (arrayList.size() == 1) {
                    build = c(((O1.e) arrayList.get(0)).f11019e);
                } else {
                    if (Build.VERSION.SDK_INT >= 31) {
                        int i13 = 0;
                        while (true) {
                            if (i13 >= arrayList.size()) {
                                int i14 = 0;
                                Typeface.CustomFallbackBuilder customFallbackBuilder = null;
                                while (true) {
                                    if (i14 >= arrayList.size()) {
                                        break;
                                    }
                                    O1.e eVar = (O1.e) arrayList.get(i14);
                                    if (i14 == arrayList.size() - 1 && TextUtils.isEmpty(eVar.f11020f)) {
                                        customFallbackBuilder.setSystemFallback(eVar.f11019e);
                                        break;
                                    }
                                    String str2 = eVar.f11019e;
                                    String str3 = eVar.f11020f;
                                    Font d7 = d(c(str2));
                                    if (d7 == null) {
                                        Log.w("TypefaceCompat", "Unable identify the primary font for " + eVar.f11019e + ". Falling back to provider font.");
                                        break;
                                    }
                                    if (TextUtils.isEmpty(str3)) {
                                        build2 = AbstractC0071o.d(d7).build();
                                    } else {
                                        try {
                                            AbstractC0071o.k();
                                            AbstractC0071o.l();
                                            build2 = AbstractC0071o.d(d.a(d7).setFontVariationSettings(str3).build()).build();
                                        } catch (IOException unused) {
                                            Log.e("TypefaceCompat", "Failed to clone Font instance. Fall back to provider font.");
                                        }
                                    }
                                    if (customFallbackBuilder == null) {
                                        customFallbackBuilder = AbstractC0071o.c(build2);
                                    } else {
                                        customFallbackBuilder.addCustomFallback(build2);
                                    }
                                    i14++;
                                }
                                build = customFallbackBuilder.build();
                            } else {
                                if (c(((O1.e) arrayList.get(i13)).f11019e) == null) {
                                    break;
                                }
                                i13++;
                            }
                        }
                    }
                    build = null;
                }
            }
            if (build != null) {
                if (bVar != null) {
                    bVar.b(build);
                }
                c5278v.d(b(resources, i10, str, i11, i12), build);
                return build;
            }
            boolean z10 = !z5 ? bVar != null : gVar.a() != 0;
            int d8 = z5 ? gVar.d() : -1;
            Handler d10 = H1.b.d();
            N n = new N(4, bVar);
            List b7 = gVar.b();
            io.sentry.internal.debugmeta.b bVar2 = new io.sentry.internal.debugmeta.b(15, n, Mj.a.w(d10));
            if (z10) {
                ArrayList arrayList2 = (ArrayList) b7;
                if (arrayList2.size() > 1) {
                    throw new IllegalArgumentException("Fallbacks with blocking fetches are not supported for performance reasons");
                }
                h02 = O1.i.d(context, (O1.e) arrayList2.get(0), bVar2, i12, d8);
            } else {
                h02 = O1.i.c(context, b7, i12, bVar2);
            }
        } else {
            h02 = f6923a.h0(context, (H1.e) dVar, resources, i12);
            if (bVar != null) {
                if (h02 != null) {
                    bVar.b(h02);
                } else {
                    bVar.a(-3);
                }
            }
        }
        if (h02 != null) {
            c5278v.d(b(resources, i10, str, i11, i12), h02);
        }
        return h02;
    }

    public static String b(Resources resources, int i10, String str, int i11, int i12) {
        return resources.getResourcePackageName(i10) + '-' + str + '-' + i11 + '-' + i10 + '-' + i12;
    }

    public static Typeface c(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface create = Typeface.create(str, 0);
            Typeface create2 = Typeface.create(Typeface.DEFAULT, 0);
            if (create != null && !create.equals(create2)) {
                return create;
            }
        }
        return null;
    }

    public static Font d(Typeface typeface) {
        if (f6925c == null) {
            f6925c = new Paint();
        }
        f6925c.setTextSize(10.0f);
        f6925c.setTypeface(typeface);
        PositionedGlyphs shapeTextRun = TextRunShaper.shapeTextRun((CharSequence) " ", 0, 1, 0, 1, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, false, f6925c);
        if (shapeTextRun.glyphCount() == 0) {
            return null;
        }
        return shapeTextRun.getFont(0);
    }
}
