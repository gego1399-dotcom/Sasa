package y;

import O4.C0640g;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import nc.C4419v;

/* renamed from: y.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C5278v {

    /* renamed from: a, reason: collision with root package name */
    public final int f57952a;

    /* renamed from: b, reason: collision with root package name */
    public final C0640g f57953b;

    /* renamed from: c, reason: collision with root package name */
    public final C4419v f57954c;

    /* renamed from: d, reason: collision with root package name */
    public int f57955d;

    /* renamed from: e, reason: collision with root package name */
    public int f57956e;

    /* renamed from: f, reason: collision with root package name */
    public int f57957f;

    public C5278v(int i10) {
        this.f57952a = i10;
        if (i10 <= 0) {
            pj.c.f("maxSize <= 0");
            throw null;
        }
        this.f57953b = new C0640g(5);
        this.f57954c = new C4419v(11);
    }

    public Object a(Object key) {
        Intrinsics.d(key, "key");
        return null;
    }

    public void b(boolean z5, Object key, Object oldValue, Object obj) {
        Intrinsics.d(key, "key");
        Intrinsics.d(oldValue, "oldValue");
    }

    public final Object c(Object key) {
        Object put;
        Intrinsics.d(key, "key");
        synchronized (this.f57954c) {
            C0640g c0640g = this.f57953b;
            c0640g.getClass();
            Object obj = c0640g.f11127a.get(key);
            if (obj != null) {
                this.f57956e++;
                return obj;
            }
            this.f57957f++;
            Object a2 = a(key);
            if (a2 == null) {
                return null;
            }
            synchronized (this.f57954c) {
                try {
                    C0640g c0640g2 = this.f57953b;
                    c0640g2.getClass();
                    put = c0640g2.f11127a.put(key, a2);
                    if (put != null) {
                        C0640g c0640g3 = this.f57953b;
                        c0640g3.getClass();
                        c0640g3.f11127a.put(key, put);
                    } else {
                        this.f57955d += f(key, a2);
                        Unit unit = Unit.INSTANCE;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (put != null) {
                b(false, key, a2, put);
                return put;
            }
            h(this.f57952a);
            return a2;
        }
    }

    public final Object d(Object key, Object value) {
        Object put;
        Intrinsics.d(key, "key");
        Intrinsics.d(value, "value");
        synchronized (this.f57954c) {
            try {
                this.f57955d += f(key, value);
                C0640g c0640g = this.f57953b;
                c0640g.getClass();
                put = c0640g.f11127a.put(key, value);
                if (put != null) {
                    this.f57955d -= f(key, put);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (put != null) {
            b(false, key, put, value);
        }
        h(this.f57952a);
        return put;
    }

    public final Object e(Object key) {
        Object remove;
        Intrinsics.d(key, "key");
        synchronized (this.f57954c) {
            try {
                C0640g c0640g = this.f57953b;
                c0640g.getClass();
                remove = c0640g.f11127a.remove(key);
                if (remove != null) {
                    this.f57955d -= f(key, remove);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (remove != null) {
            b(false, key, remove, null);
        }
        return remove;
    }

    public final int f(Object obj, Object obj2) {
        int g8 = g(obj, obj2);
        if (g8 >= 0) {
            return g8;
        }
        pj.c.g("Negative size: " + obj + '=' + obj2);
        throw null;
    }

    public int g(Object key, Object value) {
        Intrinsics.d(key, "key");
        Intrinsics.d(value, "value");
        return 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0069, code lost:
    
        pj.c.g("LruCache.sizeOf() is reporting inconsistent results!");
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x006e, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0068, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(int r7) {
        /*
            r6 = this;
        L0:
            nc.v r0 = r6.f57954c
            monitor-enter(r0)
            int r1 = r6.f57955d     // Catch: java.lang.Throwable -> L17
            r2 = 0
            if (r1 < 0) goto L69
            O4.g r1 = r6.f57953b     // Catch: java.lang.Throwable -> L17
            java.util.LinkedHashMap r1 = r1.f11127a     // Catch: java.lang.Throwable -> L17
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L17
            if (r1 == 0) goto L19
            int r1 = r6.f57955d     // Catch: java.lang.Throwable -> L17
            if (r1 != 0) goto L69
            goto L19
        L17:
            r7 = move-exception
            goto L6f
        L19:
            int r1 = r6.f57955d     // Catch: java.lang.Throwable -> L17
            if (r1 <= r7) goto L67
            O4.g r1 = r6.f57953b     // Catch: java.lang.Throwable -> L17
            java.util.LinkedHashMap r1 = r1.f11127a     // Catch: java.lang.Throwable -> L17
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L17
            if (r1 == 0) goto L28
            goto L67
        L28:
            O4.g r1 = r6.f57953b     // Catch: java.lang.Throwable -> L17
            java.util.LinkedHashMap r1 = r1.f11127a     // Catch: java.lang.Throwable -> L17
            java.util.Set r1 = r1.entrySet()     // Catch: java.lang.Throwable -> L17
            java.lang.String r3 = "<get-entries>(...)"
            kotlin.jvm.internal.Intrinsics.c(r1, r3)     // Catch: java.lang.Throwable -> L17
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Throwable -> L17
            java.lang.Object r1 = kotlin.collections.CollectionsKt.K(r1)     // Catch: java.lang.Throwable -> L17
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: java.lang.Throwable -> L17
            if (r1 != 0) goto L41
            monitor-exit(r0)
            return
        L41:
            java.lang.Object r3 = r1.getKey()     // Catch: java.lang.Throwable -> L17
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L17
            O4.g r4 = r6.f57953b     // Catch: java.lang.Throwable -> L17
            r4.getClass()     // Catch: java.lang.Throwable -> L17
            java.lang.String r5 = "key"
            kotlin.jvm.internal.Intrinsics.d(r3, r5)     // Catch: java.lang.Throwable -> L17
            java.util.LinkedHashMap r4 = r4.f11127a     // Catch: java.lang.Throwable -> L17
            r4.remove(r3)     // Catch: java.lang.Throwable -> L17
            int r4 = r6.f57955d     // Catch: java.lang.Throwable -> L17
            int r5 = r6.f(r3, r1)     // Catch: java.lang.Throwable -> L17
            int r4 = r4 - r5
            r6.f57955d = r4     // Catch: java.lang.Throwable -> L17
            monitor-exit(r0)
            r0 = 1
            r6.b(r0, r3, r1, r2)
            goto L0
        L67:
            monitor-exit(r0)
            return
        L69:
            java.lang.String r7 = "LruCache.sizeOf() is reporting inconsistent results!"
            pj.c.g(r7)     // Catch: java.lang.Throwable -> L17
            throw r2     // Catch: java.lang.Throwable -> L17
        L6f:
            monitor-exit(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: y.C5278v.h(int):void");
    }

    public final String toString() {
        String str;
        synchronized (this.f57954c) {
            try {
                int i10 = this.f57956e;
                int i11 = this.f57957f + i10;
                str = "LruCache[maxSize=" + this.f57952a + ",hits=" + this.f57956e + ",misses=" + this.f57957f + ",hitRate=" + (i11 != 0 ? (i10 * 100) / i11 : 0) + "%]";
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str;
    }
}
