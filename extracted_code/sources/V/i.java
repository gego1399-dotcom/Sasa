package v;

import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseArray;
import de.C2959j;
import ib.C3738q;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final Intent f56528a;

    /* renamed from: b, reason: collision with root package name */
    public final C3738q f56529b;

    /* renamed from: c, reason: collision with root package name */
    public ArrayList f56530c;

    /* renamed from: d, reason: collision with root package name */
    public ActivityOptions f56531d;

    /* renamed from: e, reason: collision with root package name */
    public SparseArray f56532e;

    /* renamed from: f, reason: collision with root package name */
    public Bundle f56533f;

    /* renamed from: g, reason: collision with root package name */
    public int f56534g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f56535h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f56536i;

    public i() {
        this.f56528a = new Intent("android.intent.action.VIEW");
        this.f56529b = new C3738q();
        this.f56534g = 0;
        this.f56535h = true;
    }

    public final j a() {
        Intent intent = this.f56528a;
        if (!intent.hasExtra("android.support.customtabs.extra.SESSION")) {
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", null);
            intent.putExtras(bundle);
        }
        ArrayList<? extends Parcelable> arrayList = this.f56530c;
        if (arrayList != null) {
            intent.putParcelableArrayListExtra("android.support.customtabs.extra.MENU_ITEMS", arrayList);
        }
        intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.f56535h);
        Integer num = this.f56529b.f47093a;
        Bundle bundle2 = new Bundle();
        if (num != null) {
            bundle2.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", num.intValue());
        }
        intent.putExtras(bundle2);
        Bundle bundle3 = this.f56533f;
        if (bundle3 != null) {
            intent.putExtras(bundle3);
        }
        if (this.f56532e != null) {
            Bundle bundle4 = new Bundle();
            bundle4.putSparseParcelableArray("androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS", this.f56532e);
            intent.putExtras(bundle4);
        }
        intent.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", this.f56534g);
        int i10 = Build.VERSION.SDK_INT;
        LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
        String languageTag = adjustedDefault.size() > 0 ? adjustedDefault.get(0).toLanguageTag() : null;
        if (!TextUtils.isEmpty(languageTag)) {
            Bundle bundleExtra = intent.hasExtra("com.android.browser.headers") ? intent.getBundleExtra("com.android.browser.headers") : new Bundle();
            if (!bundleExtra.containsKey("Accept-Language")) {
                bundleExtra.putString("Accept-Language", languageTag);
                intent.putExtra("com.android.browser.headers", bundleExtra);
            }
        }
        if (i10 >= 34) {
            if (this.f56531d == null) {
                this.f56531d = ActivityOptions.makeBasic();
            }
            Qf.b.v(this.f56531d, this.f56536i);
        }
        if (i10 >= 36) {
            if (this.f56531d == null) {
                this.f56531d = ActivityOptions.makeBasic();
            }
            S1.d.f(this.f56531d, !intent.getBooleanExtra("androidx.browser.customtabs.extra.DISABLE_BACKGROUND_INTERACTION", false));
        }
        ActivityOptions activityOptions = this.f56531d;
        return new j(intent, activityOptions != null ? activityOptions.toBundle() : null);
    }

    public final void b(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("Invalid value for the initialWidthPx argument");
        }
        this.f56528a.putExtra("androidx.browser.customtabs.extra.ACTIVITY_SIDE_SHEET_BREAKPOINT_DP", i10);
    }

    public final void c(int i10) {
        if (i10 < 0 || i10 > 3) {
            throw new IllegalArgumentException("Invalid value for the decorationType argument");
        }
        this.f56528a.putExtra("androidx.browser.customtabs.extra.ACTIVITY_SIDE_SHEET_DECORATION_TYPE", i10);
    }

    public final void d(boolean z5) {
        this.f56528a.putExtra("androidx.browser.customtabs.extra.ACTIVITY_SIDE_SHEET_ENABLE_MAXIMIZATION", z5);
    }

    public final void e(int i10) {
        if (i10 < 0 || i10 > 2) {
            throw new IllegalArgumentException("Invalid value for the sideSheetPosition argument");
        }
        this.f56528a.putExtra("androidx.browser.customtabs.extra.ACTIVITY_SIDE_SHEET_POSITION", i10);
    }

    public final void f(int i10) {
        if (i10 < 0 || i10 > 2) {
            throw new IllegalArgumentException("Invalid value for the roundedCornersPosition./ argument");
        }
        this.f56528a.putExtra("androidx.browser.customtabs.extra.ACTIVITY_SIDE_SHEET_ROUNDED_CORNERS_POSITION", i10);
    }

    public final void g(boolean z5) {
        this.f56528a.putExtra("androidx.browser.customtabs.extra.DISABLE_BACKGROUND_INTERACTION", !z5);
    }

    public final void h(boolean z5) {
        this.f56528a.putExtra("org.chromium.chrome.browser.customtabs.EXTRA_DISABLE_STAR_BUTTON", !z5);
    }

    public final void i(Bitmap bitmap) {
        this.f56528a.putExtra("android.support.customtabs.extra.CLOSE_BUTTON_ICON", bitmap);
    }

    public final void j(int i10) {
        if (i10 < 0 || i10 > 2) {
            throw new IllegalArgumentException("Invalid value for the position argument");
        }
        this.f56528a.putExtra("androidx.browser.customtabs.extra.CLOSE_BUTTON_POSITION", i10);
    }

    public final void k(int i10) {
        if (i10 < 0 || i10 > 2) {
            throw new IllegalArgumentException("Invalid value for the colorScheme argument");
        }
        this.f56528a.putExtra("androidx.browser.customtabs.extra.COLOR_SCHEME", i10);
    }

    public final void l(int i10, C2959j c2959j) {
        if (i10 < 0 || i10 > 2 || i10 == 0) {
            throw new IllegalArgumentException(j0.f.f(i10, "Invalid colorScheme: "));
        }
        if (this.f56532e == null) {
            this.f56532e = new SparseArray();
        }
        this.f56532e.put(i10, c2959j.L());
    }

    public final void m(C2959j c2959j) {
        this.f56533f = c2959j.L();
    }

    public final void n(boolean z5) {
        this.f56528a.putExtra("org.chromium.chrome.browser.customtabs.EXTRA_DISABLE_DOWNLOAD_BUTTON", !z5);
    }

    public final void o(Context context, int i10, int i11) {
        this.f56528a.putExtra("android.support.customtabs.extra.EXIT_ANIMATION_BUNDLE", ActivityOptions.makeCustomAnimation(context, i10, i11).toBundle());
    }

    public final void p(int i10) {
        q(i10, 0);
    }

    public final void q(int i10, int i11) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("Invalid value for the initialHeightPx argument");
        }
        if (i11 < 0 || i11 > 2) {
            throw new IllegalArgumentException("Invalid value for the activityHeightResizeBehavior argument");
        }
        Intent intent = this.f56528a;
        intent.putExtra("androidx.browser.customtabs.extra.INITIAL_ACTIVITY_HEIGHT_PX", i10);
        intent.putExtra("androidx.browser.customtabs.extra.ACTIVITY_HEIGHT_RESIZE_BEHAVIOR", i11);
    }

    public final void r(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("Invalid value for the initialWidthPx argument");
        }
        this.f56528a.putExtra("androidx.browser.customtabs.extra.INITIAL_ACTIVITY_WIDTH_PX", i10);
    }

    public final void s(boolean z5) {
        this.f56535h = z5;
    }

    public final void t(boolean z5) {
        this.f56536i = z5;
    }

    public final void u(int i10) {
        if (i10 < 0 || i10 > 2) {
            throw new IllegalArgumentException("Invalid value for the shareState argument");
        }
        this.f56534g = i10;
        Intent intent = this.f56528a;
        if (i10 == 1) {
            intent.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", true);
        } else if (i10 == 2) {
            intent.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", false);
        } else {
            intent.removeExtra("android.support.customtabs.extra.SHARE_MENU_ITEM");
        }
    }

    public final void v(boolean z5) {
        this.f56528a.putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", z5 ? 1 : 0);
    }

    public final void w(Context context, int i10, int i11) {
        this.f56531d = ActivityOptions.makeCustomAnimation(context, i10, i11);
    }

    public final void x(int i10) {
        if (i10 < 0 || i10 > 16) {
            throw new IllegalArgumentException("Invalid value for the cornerRadiusDp argument");
        }
        this.f56528a.putExtra("androidx.browser.customtabs.extra.TOOLBAR_CORNER_RADIUS_DP", i10);
    }

    public final void y(boolean z5) {
        this.f56528a.putExtra("android.support.customtabs.extra.ENABLE_URLBAR_HIDING", z5);
    }

    public i(o oVar) {
        Intent intent = new Intent("android.intent.action.VIEW");
        this.f56528a = intent;
        this.f56529b = new C3738q();
        this.f56534g = 0;
        this.f56535h = true;
        if (oVar != null) {
            intent.setPackage(oVar.f56548d.getPackageName());
            g gVar = oVar.f56547c;
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", gVar);
            intent.putExtras(bundle);
        }
    }
}
