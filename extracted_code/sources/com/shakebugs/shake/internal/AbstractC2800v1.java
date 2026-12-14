package com.shakebugs.shake.internal;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import java.util.Locale;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.v1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC2800v1 {
    public static final void a(View view, Function1 onSafeClick) {
        Intrinsics.d(view, "<this>");
        Intrinsics.d(onSafeClick, "onSafeClick");
        view.setOnClickListener(new w6(0, new A.Y(3, onSafeClick), 1, null));
    }

    public static final String b(String str) {
        Intrinsics.d(str, "<this>");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.c(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return kotlin.text.p.k1(kotlin.text.p.k1(lowerCase, ":", "_"), " ", "_");
    }

    public static final String a(String str) {
        Intrinsics.d(str, "<this>");
        if (str.length() > 0) {
            char charAt = str.charAt(0);
            if (Character.isLowerCase(charAt)) {
                Locale locale = Locale.getDefault();
                Intrinsics.c(locale, "getDefault()");
                androidx.room.I.O1(charAt, locale);
            } else {
                String.valueOf(charAt);
            }
            Intrinsics.c(str.substring(1), "this as java.lang.String).substring(startIndex)");
        }
        return str;
    }

    public static /* synthetic */ String a(Context context, int i10, String str, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = "en";
        }
        return a(context, i10, str);
    }

    public static final String a(Context context, int i10, String locale) {
        Intrinsics.d(context, "<this>");
        Intrinsics.d(locale, "locale");
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocale(new Locale(locale));
        String string = context.createConfigurationContext(configuration).getResources().getString(i10);
        Intrinsics.c(string, "createConfigurationConte…sources.getString(strRes)");
        return string;
    }

    public static final String a(Context context) {
        Intrinsics.d(context, "<this>");
        return context.getApplicationInfo().loadLabel(context.getPackageManager()).toString();
    }
}
