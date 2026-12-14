package Yd;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.Locale;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f18718d;

    /* renamed from: e, reason: collision with root package name */
    public static final HashMap f18719e;

    /* renamed from: a, reason: collision with root package name */
    public final int f18720a;

    /* renamed from: b, reason: collision with root package name */
    public final String f18721b;

    /* renamed from: c, reason: collision with root package name */
    public final String f18722c = "";

    static {
        HashMap hashMap = new HashMap();
        f18718d = hashMap;
        Integer m = Re.j.m(hashMap, -1, "The transaction needs to be run again with current data", -2, "The server indicated that this operation failed");
        Integer m6 = Re.j.m(hashMap, -3, "This client does not have permission to perform this operation", -4, "The operation had to be aborted due to a network disconnect");
        Integer m8 = Re.j.m(hashMap, -6, "The supplied auth token has expired", -7, "The supplied auth token was invalid");
        Integer m10 = Re.j.m(hashMap, -8, "The transaction had too many retries", -9, "The transaction was overridden by a subsequent set");
        hashMap.put(-10, "The service is unavailable");
        hashMap.put(-11, "User code called from the Firebase Database runloop threw an exception:\n");
        Integer m11 = Re.j.m(hashMap, -24, "The operation could not be performed due to a network error", -25, "The write was canceled by the user.");
        hashMap.put(-999, "An unknown error occurred");
        HashMap hashMap2 = new HashMap();
        f18719e = hashMap2;
        hashMap2.put("datastale", -1);
        hashMap2.put("failure", m);
        hashMap2.put("permission_denied", -3);
        hashMap2.put("disconnected", m6);
        hashMap2.put("expired_token", -6);
        hashMap2.put("invalid_token", m8);
        hashMap2.put("maxretries", -8);
        hashMap2.put("overriddenbyset", m10);
        hashMap2.put("unavailable", -10);
        hashMap2.put("network_error", -24);
        hashMap2.put("write_canceled", m11);
    }

    public c(int i10, String str) {
        this.f18720a = i10;
        this.f18721b = str;
    }

    public static c a(Throwable th2) {
        StringWriter stringWriter = new StringWriter();
        th2.printStackTrace(new PrintWriter(stringWriter));
        return new c(-11, ((String) f18718d.get(-11)) + stringWriter.toString());
    }

    public static c b(String str, String str2) {
        Integer num = (Integer) f18719e.get(str.toLowerCase(Locale.US));
        if (num == null) {
            num = -999;
        }
        if (str2 == null) {
            str2 = (String) f18718d.get(num);
        }
        return new c(num.intValue(), str2);
    }

    public final String toString() {
        return "DatabaseError: " + this.f18721b;
    }
}
