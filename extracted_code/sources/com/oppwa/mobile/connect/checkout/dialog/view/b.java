package com.oppwa.mobile.connect.checkout.dialog.view;

import android.content.Context;
import android.graphics.Typeface;
import java.util.HashMap;

/* loaded from: classes4.dex */
class b {

    /* renamed from: a, reason: collision with root package name */
    private static final HashMap<String, Typeface> f39259a = new HashMap<>();

    private static Typeface a(Context context, String str) {
        if (str == null) {
            return null;
        }
        try {
            Typeface createFromAsset = Typeface.createFromAsset(context.getAssets(), "fonts/" + str + ".ttf");
            f39259a.put(str, createFromAsset);
            return createFromAsset;
        } catch (Exception unused) {
            return null;
        }
    }

    public static Typeface b(Context context, String str) {
        HashMap<String, Typeface> hashMap = f39259a;
        return hashMap.containsKey(str) ? hashMap.get(str) : a(context, str);
    }
}
