package com.oppwa.mobile.connect.provider;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import android.webkit.WebSettings;
import com.checkout.components.wallet.BuildConfig;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.oppwa.mobile.connect.payment.PaymentParams;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes4.dex */
class d {
    public static String a(Context context) {
        int i10;
        if (Build.VERSION.SDK_INT < 30) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager != null) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                windowManager.getDefaultDisplay().getMetrics(displayMetrics);
                i10 = displayMetrics.heightPixels;
            }
            i10 = 0;
        } else {
            DisplayMetrics displayMetrics2 = new DisplayMetrics();
            Display display = context.getDisplay();
            if (display != null) {
                display.getRealMetrics(displayMetrics2);
                i10 = displayMetrics2.heightPixels;
            }
            i10 = 0;
        }
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", BuildConfig.PLATFORM_TYPE);
        int dimensionPixelSize = identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0;
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.actionBarSize});
        int dimension = (int) obtainStyledAttributes.getDimension(0, BitmapDescriptorFactory.HUE_RED);
        obtainStyledAttributes.recycle();
        int identifier2 = context.getResources().getIdentifier("navigation_bar_height", "dimen", BuildConfig.PLATFORM_TYPE);
        int dimensionPixelSize2 = ((i10 - dimensionPixelSize) - dimension) - (identifier2 > 0 ? context.getResources().getDimensionPixelSize(identifier2) : 0);
        return dimensionPixelSize2 > 0 ? Integer.toString(dimensionPixelSize2) : "0";
    }

    public static String b() {
        return "false";
    }

    public static String c() {
        return "true";
    }

    public static String d() {
        String language = Locale.getDefault().getLanguage();
        if (TextUtils.isEmpty(language)) {
            language = "en";
        }
        String country = Locale.getDefault().getCountry();
        return !TextUtils.isEmpty(country) ? j0.f.i(language, "-", country) : language;
    }

    public static String e() {
        return "32";
    }

    public static String b(Context context) {
        if (Build.VERSION.SDK_INT < 30) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager == null) {
                return "0";
            }
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            return Integer.toString(displayMetrics.widthPixels);
        }
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        Display display = context.getDisplay();
        if (display == null) {
            return "0";
        }
        display.getRealMetrics(displayMetrics2);
        return Integer.toString(displayMetrics2.widthPixels);
    }

    public static String c(Context context) {
        return WebSettings.getDefaultUserAgent(context);
    }

    public static String a() {
        return "5";
    }

    public static String a(TimeZone timeZone) {
        return Integer.toString(-((timeZone.getOffset(new Date().getTime()) / 1000) / 60));
    }

    public static void a(Context context, PaymentParams paymentParams) {
        paymentParams.addParam("customer.browser.language", d());
        paymentParams.addParam("customer.browser.javaEnabled", b());
        paymentParams.addParam("customer.browser.javascriptEnabled", c());
        paymentParams.addParam("customer.browser.userAgent", c(context));
        paymentParams.addParam("customer.browser.screenHeight", a(context));
        paymentParams.addParam("customer.browser.screenWidth", b(context));
        paymentParams.addParam("customer.browser.screenColorDepth", e());
        paymentParams.addParam("customer.browser.challengeWindow", a());
        paymentParams.addParam("customer.browser.timezone", a(TimeZone.getDefault()));
    }
}
