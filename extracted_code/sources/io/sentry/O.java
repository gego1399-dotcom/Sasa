package io.sentry;

import android.util.Log;
import g0.AbstractC3328c;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.net.InetAddress;
import java.net.URI;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Currency;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* loaded from: classes4.dex */
public final class O {

    /* renamed from: a, reason: collision with root package name */
    public HashSet f47863a;

    /* renamed from: b, reason: collision with root package name */
    public final int f47864b;

    public O(int i10, int i11) {
        switch (i11) {
            case 1:
                this.f47863a = null;
                this.f47864b = i10;
                break;
            default:
                this.f47864b = i10;
                break;
        }
    }

    public HashMap a(ILogger iLogger, Map map) {
        HashMap hashMap = new HashMap();
        for (Object obj : map.keySet()) {
            Object obj2 = map.get(obj);
            if (obj2 != null) {
                hashMap.put(obj.toString(), c(iLogger, obj2));
            } else {
                hashMap.put(obj.toString(), null);
            }
        }
        return hashMap;
    }

    public void b(int i10, String str, String str2) {
        int d7;
        HashSet hashSet = this.f47863a;
        if (AbstractC3328c.d(i10) >= AbstractC3328c.d(this.f47864b)) {
            if ((hashSet != null && AbstractC3328c.d(i10) <= 0 && !hashSet.contains(str)) || (d7 = AbstractC3328c.d(i10)) == 0 || d7 == 1) {
                return;
            }
            if (d7 == 2) {
                Log.w(str, str2);
            } else {
                if (d7 != 3) {
                    throw new RuntimeException("Should not reach here!");
                }
                Log.e(str, str2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.util.ArrayList] */
    public Object c(ILogger iLogger, Object obj) {
        Object d7;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Character) {
            return obj.toString();
        }
        if ((obj instanceof Number) || (obj instanceof Boolean) || (obj instanceof String)) {
            return obj;
        }
        if (obj instanceof Locale) {
            return obj.toString();
        }
        if (obj instanceof AtomicIntegerArray) {
            return io.sentry.util.e.a((AtomicIntegerArray) obj);
        }
        if (obj instanceof AtomicBoolean) {
            return Boolean.valueOf(((AtomicBoolean) obj).get());
        }
        if (!(obj instanceof URI) && !(obj instanceof InetAddress) && !(obj instanceof UUID) && !(obj instanceof Currency)) {
            if (obj instanceof Calendar) {
                return io.sentry.util.e.b((Calendar) obj);
            }
            if (obj.getClass().isEnum()) {
                return obj.toString();
            }
            if (this.f47863a == null) {
                this.f47863a = new HashSet();
            }
            HashSet hashSet = this.f47863a;
            if (hashSet.contains(obj)) {
                iLogger.n(SentryLevel.INFO, "Cyclic reference detected. Calling toString() on object.", new Object[0]);
                return obj.toString();
            }
            hashSet.add(obj);
            try {
                if (hashSet.size() > this.f47864b) {
                    hashSet.remove(obj);
                    iLogger.n(SentryLevel.INFO, "Max depth exceeded. Calling toString() on object.", new Object[0]);
                    return obj.toString();
                }
                try {
                    if (obj.getClass().isArray()) {
                        d7 = new ArrayList();
                        for (Object obj2 : (Object[]) obj) {
                            d7.add(c(iLogger, obj2));
                        }
                    } else if (obj instanceof Collection) {
                        d7 = new ArrayList();
                        Iterator it = ((Collection) obj).iterator();
                        while (it.hasNext()) {
                            d7.add(c(iLogger, it.next()));
                        }
                    } else if (obj instanceof Map) {
                        d7 = a(iLogger, (Map) obj);
                    } else {
                        d7 = d(iLogger, obj);
                        if (d7.isEmpty()) {
                            d7 = obj.toString();
                        }
                    }
                    hashSet.remove(obj);
                    return d7;
                } catch (Exception e10) {
                    iLogger.j(SentryLevel.INFO, "Not serializing object due to throwing sub-path.", e10);
                    hashSet.remove(obj);
                    return null;
                }
            } catch (Throwable th2) {
                hashSet.remove(obj);
                throw th2;
            }
        }
        return obj.toString();
    }

    public HashMap d(ILogger iLogger, Object obj) {
        Field[] declaredFields = obj.getClass().getDeclaredFields();
        HashMap hashMap = new HashMap();
        for (Field field : declaredFields) {
            if (!Modifier.isTransient(field.getModifiers()) && !Modifier.isStatic(field.getModifiers())) {
                String name = field.getName();
                try {
                    field.setAccessible(true);
                    hashMap.put(name, c(iLogger, field.get(obj)));
                    field.setAccessible(false);
                } catch (Exception unused) {
                    iLogger.n(SentryLevel.INFO, A.B.m("Cannot access field ", name, "."), new Object[0]);
                }
            }
        }
        return hashMap;
    }
}
