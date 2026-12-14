package com.oppwa.mobile.connect.checkout.dialog;

import android.content.Context;
import android.util.Log;
import com.oppwa.mobile.connect.utils.Logger;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/* renamed from: com.oppwa.mobile.connect.checkout.dialog.g, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
class C2697g {

    /* renamed from: a, reason: collision with root package name */
    private static final String f39177a = "com.oppwa.mobile.connect.checkout.dialog.g";

    public static int a(Context context, String str) {
        return context.getResources().getIdentifier(str.toLowerCase(), "drawable", context.getPackageName());
    }

    public static String b(Context context, String str) {
        int c2 = c(context, str);
        return c2 != 0 ? context.getString(c2) : Utils.formatPaymentBrandString(str);
    }

    public static int c(Context context, String str) {
        return context.getResources().getIdentifier(str.toLowerCase(), "string", context.getPackageName());
    }

    public static String a(Context context, int i10) {
        InputStream openRawResource = context.getResources().openRawResource(i10);
        if (openRawResource == null) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(openRawResource));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            try {
                try {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        sb2.append(readLine);
                    } catch (IOException e10) {
                        Logger.error(e10.getMessage());
                        openRawResource.close();
                    }
                } catch (Throwable th2) {
                    try {
                        openRawResource.close();
                    } catch (IOException e11) {
                        Log.e(f39177a, e11.getMessage());
                    }
                    throw th2;
                }
            } catch (IOException e12) {
                Log.e(f39177a, e12.getMessage());
            }
        }
        openRawResource.close();
        return sb2.toString();
    }
}
