package Qd;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f12845a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final int f12846b = 64;

    /* renamed from: c, reason: collision with root package name */
    public final int f12847c;

    public e(int i10) {
        this.f12847c = i10;
    }

    public static String a(int i10, String str) {
        if (str != null) {
            str = str.trim();
            if (str.length() > i10) {
                return str.substring(0, i10);
            }
        }
        return str;
    }

    public final synchronized boolean b(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("Custom attribute key must not be null.");
        }
        String a2 = a(this.f12847c, str);
        if (this.f12845a.size() >= this.f12846b && !this.f12845a.containsKey(a2)) {
            Log.w("FirebaseCrashlytics", "Ignored entry \"" + str + "\" when adding custom keys. Maximum allowable: " + this.f12846b, null);
            return false;
        }
        String a10 = a(this.f12847c, str2);
        String str3 = (String) this.f12845a.get(a2);
        if (str3 == null ? a10 == null : str3.equals(a10)) {
            return false;
        }
        HashMap hashMap = this.f12845a;
        if (str2 == null) {
            a10 = "";
        }
        hashMap.put(a2, a10);
        return true;
    }

    public final synchronized void c(Map map) {
        try {
            int i10 = 0;
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw new IllegalArgumentException("Custom attribute key must not be null.");
                }
                String a2 = a(this.f12847c, str);
                if (this.f12845a.size() >= this.f12846b && !this.f12845a.containsKey(a2)) {
                    i10++;
                }
                String str2 = (String) entry.getValue();
                this.f12845a.put(a2, str2 == null ? "" : a(this.f12847c, str2));
            }
            if (i10 > 0) {
                Log.w("FirebaseCrashlytics", "Ignored " + i10 + " entries when adding custom keys. Maximum allowable: " + this.f12846b, null);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
