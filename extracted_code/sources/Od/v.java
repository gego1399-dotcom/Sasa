package Od;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: g, reason: collision with root package name */
    public static final Pattern f11381g = Pattern.compile("[^\\p{Alnum}]");

    /* renamed from: h, reason: collision with root package name */
    public static final String f11382h = Pattern.quote("/");

    /* renamed from: a, reason: collision with root package name */
    public final w f11383a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f11384b;

    /* renamed from: c, reason: collision with root package name */
    public final String f11385c;

    /* renamed from: d, reason: collision with root package name */
    public final ze.d f11386d;

    /* renamed from: e, reason: collision with root package name */
    public final Ih.d f11387e;

    /* renamed from: f, reason: collision with root package name */
    public c f11388f;

    public v(Context context, String str, ze.d dVar, Ih.d dVar2) {
        if (context == null) {
            throw new IllegalArgumentException("appContext must not be null");
        }
        if (str == null) {
            throw new IllegalArgumentException("appIdentifier must not be null");
        }
        this.f11384b = context;
        this.f11385c = str;
        this.f11386d = dVar;
        this.f11387e = dVar2;
        this.f11383a = new w(0);
    }

    public final synchronized String a(SharedPreferences sharedPreferences, String str) {
        String lowerCase;
        lowerCase = f11381g.matcher(UUID.randomUUID().toString()).replaceAll("").toLowerCase(Locale.US);
        Log.isLoggable("FirebaseCrashlytics", 2);
        sharedPreferences.edit().putString("crashlytics.installation.id", lowerCase).putString("firebase.installation.id", str).apply();
        return lowerCase;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(1:3)|4|(7:16|17|7|8|9|10|11)|6|7|8|9|10|11) */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x005a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x005b, code lost:
    
        android.util.Log.w("FirebaseCrashlytics", "Error getting Firebase installation id.", r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Od.u b(boolean r9) {
        /*
            r8 = this;
            Pd.c r0 = new Pd.c
            r6 = 0
            r7 = 2
            r1 = 0
            Pd.d r2 = Pd.e.f12445d
            java.lang.Class<Pd.d> r3 = Pd.d.class
            java.lang.String r4 = "isNotMainThread"
            java.lang.String r5 = "isNotMainThread()Z"
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            java.lang.String r1 = "FirebaseCrashlytics"
            if (r0 != 0) goto L29
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.getName()
            r0 = 3
            android.util.Log.isLoggable(r1, r0)
        L29:
            r2 = 10000(0x2710, double:4.9407E-320)
            ze.d r4 = r8.f11386d
            r5 = 0
            if (r9 == 0) goto L49
            r9 = r4
            ze.c r9 = (ze.c) r9     // Catch: java.lang.Exception -> L42
            tc.q r9 = r9.d()     // Catch: java.lang.Exception -> L42
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Exception -> L42
            java.lang.Object r9 = androidx.room.I.K(r9, r2, r0)     // Catch: java.lang.Exception -> L42
            ze.a r9 = (ze.C5419a) r9     // Catch: java.lang.Exception -> L42
            java.lang.String r9 = r9.f59155a     // Catch: java.lang.Exception -> L42
            goto L4a
        L42:
            r0 = move-exception
            r9 = r0
            java.lang.String r0 = "Error getting Firebase authentication token."
            android.util.Log.w(r1, r0, r9)
        L49:
            r9 = r5
        L4a:
            ze.c r4 = (ze.c) r4     // Catch: java.lang.Exception -> L5a
            tc.q r0 = r4.c()     // Catch: java.lang.Exception -> L5a
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Exception -> L5a
            java.lang.Object r0 = androidx.room.I.K(r0, r2, r4)     // Catch: java.lang.Exception -> L5a
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L5a
            r5 = r0
            goto L60
        L5a:
            r0 = move-exception
            java.lang.String r2 = "Error getting Firebase installation id."
            android.util.Log.w(r1, r2, r0)
        L60:
            Od.u r0 = new Od.u
            r0.<init>(r5, r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Od.v.b(boolean):Od.u");
    }

    public final synchronized c c() {
        String str;
        c cVar = this.f11388f;
        if (cVar != null && (cVar.f11296b != null || !this.f11387e.h())) {
            return this.f11388f;
        }
        Log.isLoggable("FirebaseCrashlytics", 2);
        SharedPreferences sharedPreferences = this.f11384b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        Log.isLoggable("FirebaseCrashlytics", 2);
        if (this.f11387e.h()) {
            u b7 = b(false);
            Log.isLoggable("FirebaseCrashlytics", 2);
            if (b7.f11379a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                b7 = new u(str, null);
            }
            if (Objects.equals(b7.f11379a, string)) {
                this.f11388f = new c(sharedPreferences.getString("crashlytics.installation.id", null), b7.f11379a, b7.f11380b);
            } else {
                this.f11388f = new c(a(sharedPreferences, b7.f11379a), b7.f11379a, b7.f11380b);
            }
        } else if (string == null || !string.startsWith("SYN_")) {
            this.f11388f = new c(a(sharedPreferences, "SYN_" + UUID.randomUUID().toString()), null, null);
        } else {
            this.f11388f = new c(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        }
        Objects.toString(this.f11388f);
        Log.isLoggable("FirebaseCrashlytics", 2);
        return this.f11388f;
    }

    public final String d() {
        String str;
        w wVar = this.f11383a;
        Context context = this.f11384b;
        synchronized (wVar) {
            try {
                if (wVar.f11390b == null) {
                    String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                    if (installerPackageName == null) {
                        installerPackageName = "";
                    }
                    wVar.f11390b = installerPackageName;
                }
                str = "".equals(wVar.f11390b) ? null : wVar.f11390b;
            } finally {
            }
        }
        return str;
    }
}
