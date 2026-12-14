package F6;

import A2.l;
import C2.P;
import E6.v;
import K2.C0549n;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.NavigableMap;
import java.util.Objects;
import java.util.TreeMap;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final int f4974a;

    /* renamed from: b, reason: collision with root package name */
    public int f4975b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f4976c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f4977d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f4978e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f4979f;

    public f(int i10) {
        this.f4976c = new io.sentry.internal.debugmeta.b(7);
        this.f4977d = new e(0);
        this.f4978e = new HashMap();
        this.f4979f = new HashMap();
        this.f4974a = i10;
    }

    public static /* synthetic */ l a(f fVar) {
        return (l) fVar.f4979f;
    }

    public static /* synthetic */ C0549n b(f fVar) {
        return (C0549n) fVar.f4978e;
    }

    public static /* synthetic */ androidx.media3.common.b c(f fVar) {
        return (androidx.media3.common.b) fVar.f4976c;
    }

    public static v d(f fVar) {
        int i10 = ((C0549n) fVar.f4978e).f9020a;
        return new v(24);
    }

    public static f e(f fVar, C0549n c0549n) {
        return new f((androidx.media3.common.b) fVar.f4976c, (androidx.media3.common.b) fVar.f4977d, fVar.f4974a, fVar.f4975b, c0549n, (l) fVar.f4979f);
    }

    public static boolean f(f fVar, f fVar2) {
        fVar.getClass();
        return ((C0549n) fVar2.f4978e).equals((C0549n) fVar.f4978e);
    }

    public static boolean g(f fVar) {
        return Objects.equals(((androidx.media3.common.b) fVar.f4976c).n, "audio/raw");
    }

    public static long h(f fVar, long j10) {
        return P.X(((androidx.media3.common.b) fVar.f4976c).f21787G, j10);
    }

    public static /* synthetic */ androidx.media3.common.b i(f fVar) {
        return (androidx.media3.common.b) fVar.f4977d;
    }

    public static long l(f fVar, long j10) {
        return P.X(((C0549n) fVar.f4978e).f9021b, j10);
    }

    public void m(int i10, Class cls) {
        NavigableMap r5 = r(cls);
        Integer num = (Integer) r5.get(Integer.valueOf(i10));
        if (num != null) {
            if (num.intValue() == 1) {
                r5.remove(Integer.valueOf(i10));
                return;
            } else {
                r5.put(Integer.valueOf(i10), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i10 + ", this: " + this);
    }

    public void n(int i10) {
        while (this.f4975b > i10) {
            Object L10 = ((io.sentry.internal.debugmeta.b) this.f4976c).L();
            Y6.g.b(L10);
            b p10 = p(L10.getClass());
            this.f4975b -= p10.b() * p10.a(L10);
            m(p10.a(L10), L10.getClass());
            if (Log.isLoggable(p10.c(), 2)) {
                p10.a(L10);
            }
        }
    }

    public synchronized Object o(int i10, Class cls) {
        d dVar;
        int i11;
        try {
            Integer num = (Integer) r(cls).ceilingKey(Integer.valueOf(i10));
            if (num == null || ((i11 = this.f4975b) != 0 && this.f4974a / i11 < 2 && num.intValue() > i10 * 8)) {
                e eVar = (e) this.f4977d;
                h hVar = (h) ((ArrayDeque) eVar.f1059a).poll();
                if (hVar == null) {
                    hVar = eVar.b3();
                }
                dVar = (d) hVar;
                dVar.f4971b = i10;
                dVar.f4972c = cls;
            }
            e eVar2 = (e) this.f4977d;
            int intValue = num.intValue();
            h hVar2 = (h) ((ArrayDeque) eVar2.f1059a).poll();
            if (hVar2 == null) {
                hVar2 = eVar2.b3();
            }
            dVar = (d) hVar2;
            dVar.f4971b = intValue;
            dVar.f4972c = cls;
        } catch (Throwable th2) {
            throw th2;
        }
        return q(dVar, cls);
    }

    public b p(Class cls) {
        b bVar;
        HashMap hashMap = (HashMap) this.f4979f;
        b bVar2 = (b) hashMap.get(cls);
        if (bVar2 != null) {
            return bVar2;
        }
        if (cls.equals(int[].class)) {
            bVar = new b(1);
        } else {
            if (!cls.equals(byte[].class)) {
                throw new IllegalArgumentException("No array pool found for: ".concat(cls.getSimpleName()));
            }
            bVar = new b(0);
        }
        hashMap.put(cls, bVar);
        return bVar;
    }

    public Object q(d dVar, Class cls) {
        b p10 = p(cls);
        Object G5 = ((io.sentry.internal.debugmeta.b) this.f4976c).G(dVar);
        if (G5 != null) {
            this.f4975b -= p10.b() * p10.a(G5);
            m(p10.a(G5), cls);
        }
        if (G5 != null) {
            return G5;
        }
        Log.isLoggable(p10.c(), 2);
        int i10 = dVar.f4971b;
        switch (p10.f4965a) {
            case 0:
                return new byte[i10];
            default:
                return new int[i10];
        }
    }

    public NavigableMap r(Class cls) {
        HashMap hashMap = (HashMap) this.f4978e;
        NavigableMap navigableMap = (NavigableMap) hashMap.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        hashMap.put(cls, treeMap);
        return treeMap;
    }

    public synchronized void s(Object obj) {
        Class<?> cls = obj.getClass();
        b p10 = p(cls);
        int a2 = p10.a(obj);
        int b7 = p10.b() * a2;
        if (b7 <= this.f4974a / 2) {
            e eVar = (e) this.f4977d;
            h hVar = (h) ((ArrayDeque) eVar.f1059a).poll();
            if (hVar == null) {
                hVar = eVar.b3();
            }
            d dVar = (d) hVar;
            dVar.f4971b = a2;
            dVar.f4972c = cls;
            ((io.sentry.internal.debugmeta.b) this.f4976c).J(dVar, obj);
            NavigableMap r5 = r(cls);
            Integer num = (Integer) r5.get(Integer.valueOf(dVar.f4971b));
            Integer valueOf = Integer.valueOf(dVar.f4971b);
            int i10 = 1;
            if (num != null) {
                i10 = 1 + num.intValue();
            }
            r5.put(valueOf, Integer.valueOf(i10));
            this.f4975b += b7;
            n(this.f4974a);
        }
    }

    public /* synthetic */ f(androidx.media3.common.b bVar, androidx.media3.common.b bVar2, int i10, int i11, C0549n c0549n, l lVar, int i12) {
        this(bVar, bVar2, i10, i11, c0549n, lVar);
    }

    public f(androidx.media3.common.b bVar, androidx.media3.common.b bVar2, int i10, int i11, C0549n c0549n, l lVar) {
        this.f4976c = bVar;
        this.f4977d = bVar2;
        this.f4974a = i10;
        this.f4975b = i11;
        this.f4978e = c0549n;
        this.f4979f = lVar;
    }
}
