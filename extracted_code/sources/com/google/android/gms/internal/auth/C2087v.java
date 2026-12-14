package com.google.android.gms.internal.auth;

import T0.n1;
import android.content.ContentResolver;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Binder;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import y.C5261d;
import y.C5263f;

/* renamed from: com.google.android.gms.internal.auth.v, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2087v {

    /* renamed from: g, reason: collision with root package name */
    public static final C5263f f29458g = new C5263f(0);

    /* renamed from: h, reason: collision with root package name */
    public static final String[] f29459h = {"key", AppMeasurementSdk.ConditionalUserProperty.VALUE};

    /* renamed from: a, reason: collision with root package name */
    public final ContentResolver f29460a;

    /* renamed from: b, reason: collision with root package name */
    public final Uri f29461b;

    /* renamed from: c, reason: collision with root package name */
    public final n1 f29462c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f29463d;

    /* renamed from: e, reason: collision with root package name */
    public volatile Map f29464e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f29465f;

    public C2087v(ContentResolver contentResolver, Uri uri) {
        n1 n1Var = new n1(this);
        this.f29462c = n1Var;
        this.f29463d = new Object();
        this.f29465f = new ArrayList();
        contentResolver.getClass();
        uri.getClass();
        this.f29460a = contentResolver;
        this.f29461b = uri;
        contentResolver.registerContentObserver(uri, false, n1Var);
    }

    public static synchronized void b() {
        synchronized (C2087v.class) {
            try {
                Iterator it = ((C5261d) f29458g.values()).iterator();
                while (it.hasNext()) {
                    C2087v c2087v = (C2087v) it.next();
                    c2087v.f29460a.unregisterContentObserver(c2087v.f29462c);
                }
                f29458g.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [android.os.StrictMode$ThreadPolicy, java.util.Map] */
    public final Object a(String str) {
        Map map;
        Map map2;
        Object b7;
        Map map3 = this.f29464e;
        Map map4 = map3;
        if (map3 == null) {
            synchronized (this.f29463d) {
                ?? r02 = this.f29464e;
                if (r02 != 0) {
                    map2 = r02;
                } else {
                    try {
                        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            C2065j0 c2065j0 = new C2065j0(2, this);
                            try {
                                b7 = c2065j0.b();
                            } catch (SecurityException unused) {
                                long clearCallingIdentity = Binder.clearCallingIdentity();
                                try {
                                    b7 = c2065j0.b();
                                } finally {
                                    Binder.restoreCallingIdentity(clearCallingIdentity);
                                }
                            }
                            map = (Map) b7;
                            StrictMode.setThreadPolicy(allowThreadDiskReads);
                        } catch (SQLiteException | IllegalStateException | SecurityException unused2) {
                            Log.e("ConfigurationContentLdr", "PhenotypeFlag unable to load ContentProvider, using default values");
                            StrictMode.setThreadPolicy(allowThreadDiskReads);
                            map = null;
                        }
                        this.f29464e = map;
                        map2 = map;
                    } catch (Throwable th2) {
                        StrictMode.setThreadPolicy(r02);
                        throw th2;
                    }
                }
            }
            map4 = map2;
        }
        if (map4 == null) {
            map4 = Collections.EMPTY_MAP;
        }
        return (String) map4.get(str);
    }
}
