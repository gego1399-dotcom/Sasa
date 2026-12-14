package Ha;

import Na.C0607c;
import Na.C0622s;
import Na.D;
import Na.EnumC0621q;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Pair;
import kotlin.collections.y;
import org.json.JSONObject;
import ya.A;
import ya.E;
import ya.o;
import za.q;

/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f6304a = y.p(new Pair(e.f6301a, "MOBILE_APP_INSTALL"), new Pair(e.f6302b, "CUSTOM_APP_EVENTS"));

    public static final JSONObject a(e eVar, C0607c c0607c, String str, boolean z5, Context context) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event", f6304a.get(eVar));
        ReentrantReadWriteLock reentrantReadWriteLock = za.c.f59081a;
        if (!za.c.f59083c) {
            Log.w("c", "initStore should have been called before calling setUserID");
            za.c.a();
        }
        ReentrantReadWriteLock reentrantReadWriteLock2 = za.c.f59081a;
        reentrantReadWriteLock2.readLock().lock();
        try {
            String str2 = za.c.f59082b;
            reentrantReadWriteLock2.readLock().unlock();
            if (str2 != null) {
                jSONObject.put("app_user_id", str2);
            }
            C0622s c0622s = C0622s.f10707a;
            EnumC0621q enumC0621q = EnumC0621q.ServiceUpdateCompliance;
            if (!C0622s.b(enumC0621q)) {
                jSONObject.put("anon_id", str);
            }
            jSONObject.put("application_tracking_enabled", !z5);
            HashSet hashSet = o.f58431a;
            E.c();
            jSONObject.put("advertiser_id_collection_enabled", E.f58383e.a());
            if (c0607c != null) {
                if (C0622s.b(enumC0621q)) {
                    if (Build.VERSION.SDK_INT < 31 || !P4.y.k0(context)) {
                        jSONObject.put("anon_id", str);
                    } else if (!c0607c.f10656e) {
                        jSONObject.put("anon_id", str);
                    }
                }
                if (c0607c.f10654c != null) {
                    if (!C0622s.b(enumC0621q)) {
                        jSONObject.put("attribution", c0607c.f10654c);
                    } else if (Build.VERSION.SDK_INT < 31 || !P4.y.k0(context)) {
                        jSONObject.put("attribution", c0607c.f10654c);
                    } else if (!c0607c.f10656e) {
                        jSONObject.put("attribution", c0607c.f10654c);
                    }
                }
                if (c0607c.a() != null) {
                    jSONObject.put("advertiser_id", c0607c.a());
                    jSONObject.put("advertiser_tracking_enabled", !c0607c.f10656e);
                }
                if (!c0607c.f10656e) {
                    if (!q.f59137c.get()) {
                        q.f59135a.a();
                    }
                    HashMap hashMap = new HashMap();
                    hashMap.putAll(q.f59138d);
                    ConcurrentHashMap concurrentHashMap = q.f59139e;
                    HashMap hashMap2 = new HashMap();
                    CopyOnWriteArraySet copyOnWriteArraySet = Aa.b.f705d;
                    HashSet hashSet2 = new HashSet();
                    Iterator it = Aa.b.f705d.iterator();
                    while (it.hasNext()) {
                        hashSet2.add(((Aa.b) it.next()).f706a);
                    }
                    for (String str3 : concurrentHashMap.keySet()) {
                        if (hashSet2.contains(str3)) {
                            hashMap2.put(str3, concurrentHashMap.get(str3));
                        }
                    }
                    hashMap.putAll(hashMap2);
                    String r02 = P4.y.r0(hashMap);
                    if (r02.length() != 0) {
                        jSONObject.put("ud", r02);
                    }
                }
                String str4 = c0607c.f10655d;
                if (str4 != null) {
                    jSONObject.put("installer_package", str4);
                }
            }
            try {
                P4.y.E0(jSONObject, context);
            } catch (Exception e10) {
                io.sentry.util.g gVar = D.f10601c;
                io.sentry.util.g.m(A.f58366c, "AppEvents", "Fetching extended device info parameters failed: '%s'", e10.toString());
            }
            JSONObject a02 = P4.y.a0();
            if (a02 != null) {
                Iterator<String> keys = a02.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    jSONObject.put(next, a02.get(next));
                }
            }
            jSONObject.put("application_package_name", context.getPackageName());
            return jSONObject;
        } catch (Throwable th2) {
            za.c.f59081a.readLock().unlock();
            throw th2;
        }
    }
}
