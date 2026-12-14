package U6;

import E6.E;
import E6.l;
import E6.o;
import E6.s;
import E6.z;
import Y6.i;
import Y6.m;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Log;
import com.huawei.hms.flutter.map.constants.Param;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import vi.C5066c;

/* loaded from: classes3.dex */
public final class g implements c, V6.b {

    /* renamed from: A, reason: collision with root package name */
    public static final boolean f16134A = Log.isLoggable("GlideRequest", 2);

    /* renamed from: a, reason: collision with root package name */
    public final Z6.d f16135a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f16136b;

    /* renamed from: c, reason: collision with root package name */
    public final e f16137c;

    /* renamed from: d, reason: collision with root package name */
    public final d f16138d;

    /* renamed from: e, reason: collision with root package name */
    public final com.bumptech.glide.e f16139e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f16140f;

    /* renamed from: g, reason: collision with root package name */
    public final Class f16141g;

    /* renamed from: h, reason: collision with root package name */
    public final a f16142h;

    /* renamed from: i, reason: collision with root package name */
    public final int f16143i;

    /* renamed from: j, reason: collision with root package name */
    public final int f16144j;

    /* renamed from: k, reason: collision with root package name */
    public final com.bumptech.glide.f f16145k;

    /* renamed from: l, reason: collision with root package name */
    public final V6.c f16146l;
    public final List m;
    public final W6.a n;

    /* renamed from: o, reason: collision with root package name */
    public final Executor f16147o;

    /* renamed from: p, reason: collision with root package name */
    public E f16148p;

    /* renamed from: q, reason: collision with root package name */
    public C5066c f16149q;

    /* renamed from: r, reason: collision with root package name */
    public volatile o f16150r;

    /* renamed from: s, reason: collision with root package name */
    public Drawable f16151s;

    /* renamed from: t, reason: collision with root package name */
    public Drawable f16152t;
    public Drawable u;

    /* renamed from: v, reason: collision with root package name */
    public int f16153v;

    /* renamed from: w, reason: collision with root package name */
    public int f16154w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f16155x;

    /* renamed from: y, reason: collision with root package name */
    public final RuntimeException f16156y;

    /* renamed from: z, reason: collision with root package name */
    public int f16157z;

    public g(Context context, com.bumptech.glide.e eVar, Object obj, Object obj2, Class cls, a aVar, int i10, int i11, com.bumptech.glide.f fVar, V6.c cVar, e eVar2, ArrayList arrayList, d dVar, o oVar, W6.a aVar2, Executor executor) {
        if (f16134A) {
            String.valueOf(hashCode());
        }
        this.f16135a = new Z6.d();
        this.f16136b = obj;
        this.f16139e = eVar;
        this.f16140f = obj2;
        this.f16141g = cls;
        this.f16142h = aVar;
        this.f16143i = i10;
        this.f16144j = i11;
        this.f16145k = fVar;
        this.f16146l = cVar;
        this.f16137c = eVar2;
        this.m = arrayList;
        this.f16138d = dVar;
        this.f16150r = oVar;
        this.n = aVar2;
        this.f16147o = executor;
        this.f16157z = 1;
        if (this.f16156y == null && eVar.f25499h.f10265a.containsKey(com.bumptech.glide.d.class)) {
            this.f16156y = new RuntimeException("Glide request origin trace");
        }
    }

    @Override // U6.c
    public final boolean a() {
        boolean z5;
        synchronized (this.f16136b) {
            z5 = this.f16157z == 4;
        }
        return z5;
    }

    @Override // U6.c
    public final boolean b() {
        boolean z5;
        synchronized (this.f16136b) {
            z5 = this.f16157z == 4;
        }
        return z5;
    }

    public final void c() {
        if (this.f16155x) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
        this.f16135a.a();
        this.f16146l.d(this);
        C5066c c5066c = this.f16149q;
        if (c5066c != null) {
            synchronized (((o) c5066c.f56858d)) {
                ((s) c5066c.f56856b).h((g) c5066c.f56857c);
            }
            this.f16149q = null;
        }
    }

    @Override // U6.c
    public final void clear() {
        synchronized (this.f16136b) {
            try {
                if (this.f16155x) {
                    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.f16135a.a();
                if (this.f16157z == 6) {
                    return;
                }
                c();
                E e10 = this.f16148p;
                if (e10 != null) {
                    this.f16148p = null;
                } else {
                    e10 = null;
                }
                d dVar = this.f16138d;
                if (dVar == null || dVar.h(this)) {
                    this.f16146l.f(d());
                }
                this.f16157z = 6;
                if (e10 != null) {
                    this.f16150r.getClass();
                    o.e(e10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final Drawable d() {
        if (this.f16152t == null) {
            this.f16142h.getClass();
            this.f16152t = null;
        }
        return this.f16152t;
    }

    public final void e(z zVar, int i10) {
        Drawable drawable;
        this.f16135a.a();
        synchronized (this.f16136b) {
            try {
                zVar.getClass();
                int i11 = this.f16139e.f25500i;
                if (i11 <= i10) {
                    Log.w("Glide", "Load failed for [" + this.f16140f + "] with dimensions [" + this.f16153v + Param.f34045X + this.f16154w + "]", zVar);
                    if (i11 <= 4) {
                        ArrayList arrayList = new ArrayList();
                        z.a(zVar, arrayList);
                        int size = arrayList.size();
                        int i12 = 0;
                        while (i12 < size) {
                            int i13 = i12 + 1;
                            i12 = i13;
                        }
                    }
                }
                this.f16149q = null;
                this.f16157z = 5;
                d dVar = this.f16138d;
                if (dVar != null) {
                    dVar.d(this);
                }
                boolean z5 = true;
                this.f16155x = true;
                try {
                    List<e> list = this.m;
                    if (list != null) {
                        for (e eVar : list) {
                            d dVar2 = this.f16138d;
                            if (dVar2 != null) {
                                dVar2.getRoot().a();
                            }
                            eVar.i(zVar);
                        }
                    }
                    e eVar2 = this.f16137c;
                    if (eVar2 != null) {
                        d dVar3 = this.f16138d;
                        if (dVar3 != null) {
                            dVar3.getRoot().a();
                        }
                        eVar2.i(zVar);
                    }
                    d dVar4 = this.f16138d;
                    if (dVar4 != null && !dVar4.i(this)) {
                        z5 = false;
                    }
                    if (this.f16140f == null) {
                        if (this.u == null) {
                            this.f16142h.getClass();
                            this.u = null;
                        }
                        drawable = this.u;
                    } else {
                        drawable = null;
                    }
                    if (drawable == null) {
                        if (this.f16151s == null) {
                            this.f16142h.getClass();
                            this.f16151s = null;
                        }
                        drawable = this.f16151s;
                    }
                    if (drawable == null) {
                        drawable = d();
                    }
                    this.f16146l.g(drawable);
                } finally {
                    this.f16155x = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // U6.c
    public final boolean f() {
        boolean z5;
        synchronized (this.f16136b) {
            z5 = this.f16157z == 6;
        }
        return z5;
    }

    @Override // U6.c
    public final boolean g(c cVar) {
        int i10;
        int i11;
        Object obj;
        Class cls;
        a aVar;
        com.bumptech.glide.f fVar;
        int size;
        int i12;
        int i13;
        Object obj2;
        Class cls2;
        a aVar2;
        com.bumptech.glide.f fVar2;
        int size2;
        if (!(cVar instanceof g)) {
            return false;
        }
        synchronized (this.f16136b) {
            try {
                i10 = this.f16143i;
                i11 = this.f16144j;
                obj = this.f16140f;
                cls = this.f16141g;
                aVar = this.f16142h;
                fVar = this.f16145k;
                List list = this.m;
                size = list != null ? list.size() : 0;
            } finally {
            }
        }
        g gVar = (g) cVar;
        synchronized (gVar.f16136b) {
            try {
                i12 = gVar.f16143i;
                i13 = gVar.f16144j;
                obj2 = gVar.f16140f;
                cls2 = gVar.f16141g;
                aVar2 = gVar.f16142h;
                fVar2 = gVar.f16145k;
                List list2 = gVar.m;
                size2 = list2 != null ? list2.size() : 0;
            } finally {
            }
        }
        if (i10 == i12 && i11 == i13) {
            char[] cArr = m.f18683a;
            if ((obj == null ? obj2 == null : obj.equals(obj2)) && cls.equals(cls2)) {
                if ((aVar == null ? aVar2 == null : aVar.e(aVar2)) && fVar == fVar2 && size == size2) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void h(E e10, int i10, boolean z5) {
        this.f16135a.a();
        E e11 = null;
        try {
            synchronized (this.f16136b) {
                try {
                    this.f16149q = null;
                    if (e10 == null) {
                        e(new z("Expected to receive a Resource<R> with an object of " + this.f16141g + " inside, but instead got null."), 5);
                        return;
                    }
                    Object obj = e10.get();
                    try {
                        if (obj != null && this.f16141g.isAssignableFrom(obj.getClass())) {
                            d dVar = this.f16138d;
                            if (dVar == null || dVar.c(this)) {
                                i(e10, obj, i10);
                                return;
                            }
                            this.f16148p = null;
                            this.f16157z = 4;
                            this.f16150r.getClass();
                            o.e(e10);
                        }
                        this.f16148p = null;
                        StringBuilder sb2 = new StringBuilder("Expected to receive an object of ");
                        sb2.append(this.f16141g);
                        sb2.append(" but instead got ");
                        sb2.append(obj != null ? obj.getClass() : "");
                        sb2.append("{");
                        sb2.append(obj);
                        sb2.append("} inside Resource{");
                        sb2.append(e10);
                        sb2.append("}.");
                        sb2.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                        e(new z(sb2.toString()), 5);
                        this.f16150r.getClass();
                        o.e(e10);
                    } catch (Throwable th2) {
                        e11 = e10;
                        th = th2;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            if (e11 != null) {
                this.f16150r.getClass();
                o.e(e11);
            }
            throw th4;
        }
    }

    public final void i(E e10, Object obj, int i10) {
        d dVar = this.f16138d;
        if (dVar != null) {
            dVar.getRoot().a();
        }
        this.f16157z = 4;
        this.f16148p = e10;
        if (this.f16139e.f25500i <= 3) {
            Objects.toString(this.f16140f);
            int i11 = i.f18676a;
            SystemClock.elapsedRealtimeNanos();
        }
        if (dVar != null) {
            dVar.e(this);
        }
        this.f16155x = true;
        try {
            List list = this.m;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((e) it.next()).j(obj);
                }
            }
            e eVar = this.f16137c;
            if (eVar != null) {
                eVar.j(obj);
            }
            this.n.getClass();
            this.f16146l.b(obj);
            this.f16155x = false;
        } catch (Throwable th2) {
            this.f16155x = false;
            throw th2;
        }
    }

    @Override // U6.c
    public final boolean isRunning() {
        boolean z5;
        synchronized (this.f16136b) {
            int i10 = this.f16157z;
            z5 = i10 == 2 || i10 == 3;
        }
        return z5;
    }

    @Override // U6.c
    public final void j() {
        synchronized (this.f16136b) {
            try {
                if (this.f16155x) {
                    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.f16135a.a();
                int i10 = i.f18676a;
                SystemClock.elapsedRealtimeNanos();
                if (this.f16140f == null) {
                    if (m.k(this.f16143i, this.f16144j)) {
                        this.f16153v = this.f16143i;
                        this.f16154w = this.f16144j;
                    }
                    if (this.u == null) {
                        this.f16142h.getClass();
                        this.u = null;
                    }
                    e(new z("Received null model"), this.u == null ? 5 : 3);
                    return;
                }
                int i11 = this.f16157z;
                if (i11 == 2) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (i11 == 4) {
                    h(this.f16148p, 5, false);
                    return;
                }
                List<e> list = this.m;
                if (list != null) {
                    for (e eVar : list) {
                    }
                }
                this.f16157z = 3;
                if (m.k(this.f16143i, this.f16144j)) {
                    k(this.f16143i, this.f16144j);
                } else {
                    this.f16146l.c(this);
                }
                int i12 = this.f16157z;
                if (i12 == 2 || i12 == 3) {
                    d dVar = this.f16138d;
                    if (dVar == null || dVar.i(this)) {
                        this.f16146l.e(d());
                    }
                }
                if (f16134A) {
                    SystemClock.elapsedRealtimeNanos();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(int i10, int i11) {
        g gVar = this;
        int i12 = i10;
        gVar.f16135a.a();
        Object obj = gVar.f16136b;
        synchronized (obj) {
            try {
                try {
                    boolean z5 = f16134A;
                    if (z5) {
                        int i13 = i.f18676a;
                        SystemClock.elapsedRealtimeNanos();
                    }
                    if (gVar.f16157z == 3) {
                        gVar.f16157z = 2;
                        gVar.f16142h.getClass();
                        if (i12 != Integer.MIN_VALUE) {
                            i12 = Math.round(i12 * 1.0f);
                        }
                        gVar.f16153v = i12;
                        gVar.f16154w = i11 == Integer.MIN_VALUE ? i11 : Math.round(1.0f * i11);
                        if (z5) {
                            int i14 = i.f18676a;
                            SystemClock.elapsedRealtimeNanos();
                        }
                        o oVar = gVar.f16150r;
                        try {
                            com.bumptech.glide.e eVar = gVar.f16139e;
                            Object obj2 = gVar.f16140f;
                            a aVar = gVar.f16142h;
                            try {
                                C6.f fVar = aVar.f16114g;
                                int i15 = gVar.f16153v;
                                try {
                                    int i16 = gVar.f16154w;
                                    Class cls = aVar.f16118k;
                                    try {
                                        Class cls2 = gVar.f16141g;
                                        com.bumptech.glide.f fVar2 = gVar.f16145k;
                                        try {
                                            l lVar = aVar.f16109b;
                                            Y6.d dVar = aVar.f16117j;
                                            try {
                                                boolean z6 = aVar.f16115h;
                                                boolean z10 = aVar.f16120o;
                                                try {
                                                    C6.i iVar = aVar.f16116i;
                                                    boolean z11 = aVar.f16111d;
                                                    boolean z12 = aVar.f16121p;
                                                    boolean z13 = aVar.n;
                                                    Executor executor = gVar.f16147o;
                                                    gVar = obj;
                                                    try {
                                                        gVar.f16149q = oVar.a(eVar, obj2, fVar, i15, i16, cls, cls2, fVar2, lVar, dVar, z6, z10, iVar, z11, z12, z13, gVar, executor);
                                                        if (gVar.f16157z != 2) {
                                                            gVar.f16149q = null;
                                                        }
                                                        if (z5) {
                                                            int i17 = i.f18676a;
                                                            SystemClock.elapsedRealtimeNanos();
                                                        }
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        throw th;
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    gVar = obj;
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                gVar = obj;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            gVar = obj;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        gVar = obj;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    gVar = obj;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                gVar = obj;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            gVar = obj;
                        }
                    }
                } catch (Throwable th10) {
                    th = th10;
                    gVar = obj;
                }
            } catch (Throwable th11) {
                th = th11;
            }
        }
    }

    @Override // U6.c
    public final void pause() {
        synchronized (this.f16136b) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final String toString() {
        Object obj;
        Class cls;
        synchronized (this.f16136b) {
            obj = this.f16140f;
            cls = this.f16141g;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }
}
