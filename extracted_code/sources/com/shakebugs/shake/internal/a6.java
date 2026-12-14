package com.shakebugs.shake.internal;

import android.content.Context;
import java.util.Map;

/* loaded from: classes4.dex */
public abstract class a6 {
    public static int a(Context context, String str, int i10) {
        return context.getSharedPreferences("ShakeSharedPreferences", 0).getInt(str, i10);
    }

    public static void b(Context context, String str, int i10) {
        context.getSharedPreferences("ShakeSharedPreferences", 0).edit().putInt(str, i10).apply();
    }

    public static long c(Context context, String str) {
        return context.getSharedPreferences("ShakeSharedPreferences", 0).getLong(str, -1L);
    }

    public static String d(Context context, String str) {
        return context.getSharedPreferences("ShakeSharedPreferences", 0).getString(str, "");
    }

    public static void e(Context context, String str) {
        context.getSharedPreferences("ShakeSharedPreferences", 0).edit().remove(str).apply();
    }

    public static void a(Context context, String str, boolean z5) {
        context.getSharedPreferences("ShakeSharedPreferences", 0).edit().putBoolean(str, z5).apply();
    }

    public static float b(Context context, String str) {
        try {
            return context.getSharedPreferences("ShakeSharedPreferences", 0).getFloat(str, -1.0f);
        } catch (ClassCastException unused) {
            return b(a(context).get(str));
        }
    }

    public static boolean a(Context context, String str) {
        return context.getSharedPreferences("ShakeSharedPreferences", 0).getBoolean(str, false);
    }

    private static float b(Object obj) {
        if (obj instanceof Float) {
            return ((Float) obj).floatValue();
        }
        if (obj instanceof Number) {
            return ((Number) obj).floatValue();
        }
        if (obj instanceof String) {
            try {
                return (float) Double.parseDouble((String) obj);
            } catch (NumberFormatException unused) {
            }
        }
        throw a(obj);
    }

    public static void a(Context context, String str, String str2) {
        context.getSharedPreferences("ShakeSharedPreferences", 0).edit().putString(str, str2).apply();
    }

    public static void a(Context context, String str, float f6) {
        context.getSharedPreferences("ShakeSharedPreferences", 0).edit().putFloat(str, f6).apply();
    }

    public static void a(Context context, String str, long j10) {
        context.getSharedPreferences("ShakeSharedPreferences", 0).edit().putLong(str, j10).apply();
    }

    private static Map a(Context context) {
        return context.getSharedPreferences("ShakeSharedPreferences", 0).getAll();
    }

    private static ClassCastException a(Object obj) {
        return new ClassCastException(obj + " cannot be casted to float");
    }
}
