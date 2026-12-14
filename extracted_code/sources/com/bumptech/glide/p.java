package com.bumptech.glide;

import L6.E;
import R6.q;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Looper;
import android.util.Log;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes3.dex */
public final class p implements ComponentCallbacks2, R6.i {

    /* renamed from: k, reason: collision with root package name */
    public static final U6.f f25558k;

    /* renamed from: a, reason: collision with root package name */
    public final b f25559a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f25560b;

    /* renamed from: c, reason: collision with root package name */
    public final R6.g f25561c;

    /* renamed from: d, reason: collision with root package name */
    public final R6.p f25562d;

    /* renamed from: e, reason: collision with root package name */
    public final E f25563e;

    /* renamed from: f, reason: collision with root package name */
    public final q f25564f;

    /* renamed from: g, reason: collision with root package name */
    public final Dc.f f25565g;

    /* renamed from: h, reason: collision with root package name */
    public final R6.b f25566h;

    /* renamed from: i, reason: collision with root package name */
    public final CopyOnWriteArrayList f25567i;

    /* renamed from: j, reason: collision with root package name */
    public final U6.f f25568j;

    static {
        U6.f fVar = (U6.f) new U6.f().c(Bitmap.class);
        fVar.f16119l = true;
        f25558k = fVar;
        ((U6.f) new U6.f().c(P6.c.class)).f16119l = true;
    }

    public p(b bVar, R6.g gVar, E e10, Context context) {
        U6.f fVar;
        R6.p pVar = new R6.p(6, (byte) 0);
        E e11 = bVar.f25483f;
        this.f25564f = new q();
        Dc.f fVar2 = new Dc.f(15, this);
        this.f25565g = fVar2;
        this.f25559a = bVar;
        this.f25561c = gVar;
        this.f25563e = e10;
        this.f25562d = pVar;
        this.f25560b = context;
        Context applicationContext = context.getApplicationContext();
        o oVar = new o(this, pVar);
        e11.getClass();
        boolean z5 = F1.b.c(applicationContext, "android.permission.ACCESS_NETWORK_STATE") == 0;
        Log.isLoggable("ConnectivityMonitor", 3);
        R6.b cVar = z5 ? new R6.c(applicationContext, oVar) : new R6.k();
        this.f25566h = cVar;
        synchronized (bVar.f25484g) {
            if (bVar.f25484g.contains(this)) {
                throw new IllegalStateException("Cannot register already registered manager");
            }
            bVar.f25484g.add(this);
        }
        char[] cArr = Y6.m.f18683a;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            gVar.e(this);
        } else {
            Y6.m.f().post(fVar2);
        }
        gVar.e(cVar);
        this.f25567i = new CopyOnWriteArrayList(bVar.f25480c.f25496e);
        e eVar = bVar.f25480c;
        synchronized (eVar) {
            try {
                if (eVar.f25501j == null) {
                    eVar.f25495d.getClass();
                    U6.f fVar3 = new U6.f();
                    fVar3.f16119l = true;
                    eVar.f25501j = fVar3;
                }
                fVar = eVar.f25501j;
            } finally {
            }
        }
        synchronized (this) {
            U6.f fVar4 = (U6.f) fVar.clone();
            if (fVar4.f16119l && !fVar4.m) {
                throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
            }
            fVar4.m = true;
            fVar4.f16119l = true;
            this.f25568j = fVar4;
        }
    }

    public final n h() {
        return new n(this.f25559a, this, Bitmap.class, this.f25560b).a(f25558k);
    }

    public final void i(V6.c cVar) {
        if (cVar == null) {
            return;
        }
        boolean m = m(cVar);
        U6.c request = cVar.getRequest();
        if (m) {
            return;
        }
        b bVar = this.f25559a;
        synchronized (bVar.f25484g) {
            try {
                Iterator it = bVar.f25484g.iterator();
                while (it.hasNext()) {
                    if (((p) it.next()).m(cVar)) {
                        return;
                    }
                }
                if (request != null) {
                    cVar.a(null);
                    request.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final synchronized void j() {
        try {
            Iterator it = Y6.m.e(this.f25564f.f13783a).iterator();
            while (it.hasNext()) {
                i((V6.c) it.next());
            }
            this.f25564f.f13783a.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void k() {
        R6.p pVar = this.f25562d;
        pVar.f13780b = true;
        Iterator it = Y6.m.e((Set) pVar.f13781c).iterator();
        while (it.hasNext()) {
            U6.c cVar = (U6.c) it.next();
            if (cVar.isRunning()) {
                cVar.pause();
                ((HashSet) pVar.f13782d).add(cVar);
            }
        }
    }

    public final synchronized void l() {
        R6.p pVar = this.f25562d;
        pVar.f13780b = false;
        Iterator it = Y6.m.e((Set) pVar.f13781c).iterator();
        while (it.hasNext()) {
            U6.c cVar = (U6.c) it.next();
            if (!cVar.b() && !cVar.isRunning()) {
                cVar.j();
            }
        }
        ((HashSet) pVar.f13782d).clear();
    }

    public final synchronized boolean m(V6.c cVar) {
        U6.c request = cVar.getRequest();
        if (request == null) {
            return true;
        }
        if (!this.f25562d.l(request)) {
            return false;
        }
        this.f25564f.f13783a.remove(cVar);
        cVar.a(null);
        return true;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // R6.i
    public final synchronized void onDestroy() {
        this.f25564f.onDestroy();
        j();
        R6.p pVar = this.f25562d;
        Iterator it = Y6.m.e((Set) pVar.f13781c).iterator();
        while (it.hasNext()) {
            pVar.l((U6.c) it.next());
        }
        ((HashSet) pVar.f13782d).clear();
        this.f25561c.c(this);
        this.f25561c.c(this.f25566h);
        Y6.m.f().removeCallbacks(this.f25565g);
        b bVar = this.f25559a;
        synchronized (bVar.f25484g) {
            if (!bVar.f25484g.contains(this)) {
                throw new IllegalStateException("Cannot unregister not yet registered manager");
            }
            bVar.f25484g.remove(this);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // R6.i
    public final synchronized void onStart() {
        l();
        this.f25564f.onStart();
    }

    @Override // R6.i
    public final synchronized void onStop() {
        this.f25564f.onStop();
        k();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
    }

    public final synchronized String toString() {
        return super.toString() + "{tracker=" + this.f25562d + ", treeNode=" + this.f25563e + "}";
    }
}
