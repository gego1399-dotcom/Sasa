package com.incognia.internal;

import android.content.Context;
import android.provider.Settings;

/* loaded from: classes.dex */
public final class q8 {

    /* renamed from: b, reason: collision with root package name */
    public final Context f37916b;

    public q8(Context context) {
        this.f37916b = context;
    }

    public final String W(String str) {
        try {
            return Settings.Secure.getString(this.f37916b.getContentResolver(), str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public final Integer b() {
        try {
            return Integer.valueOf(Settings.Secure.getInt(this.f37916b.getContentResolver(), "accessibility_enabled"));
        } catch (Throwable unused) {
            return null;
        }
    }

    public final String f9(String str) {
        try {
            return Settings.System.getString(this.f37916b.getContentResolver(), str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public final String b(String str) {
        try {
            return Settings.Global.getString(this.f37916b.getContentResolver(), str);
        } catch (Throwable unused) {
            return null;
        }
    }
}
