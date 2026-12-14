package V2;

import C2.C0213f;
import C2.P;
import F2.InterfaceC0374g;
import android.net.Uri;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import z2.C5395v;
import z2.C5398y;

/* loaded from: classes3.dex */
public abstract class B implements p {

    /* renamed from: a, reason: collision with root package name */
    public final long f16431a;

    /* renamed from: b, reason: collision with root package name */
    public final long f16432b;

    /* renamed from: c, reason: collision with root package name */
    public final F2.l f16433c;

    /* renamed from: d, reason: collision with root package name */
    public final g3.r f16434d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f16435e;

    /* renamed from: f, reason: collision with root package name */
    public final G2.e f16436f;

    /* renamed from: g, reason: collision with root package name */
    public final G2.b f16437g;

    /* renamed from: h, reason: collision with root package name */
    public final G2.i f16438h;

    /* renamed from: i, reason: collision with root package name */
    public final Executor f16439i;

    /* renamed from: j, reason: collision with root package name */
    public final long f16440j;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f16441k;

    /* renamed from: l, reason: collision with root package name */
    public volatile boolean f16442l;

    public B(C5398y c5398y, g3.r rVar, G2.e eVar, Executor executor, long j10, long j11) {
        C5395v c5395v = c5398y.f58972b;
        c5395v.getClass();
        this.f16433c = d(c5395v.f58964a);
        this.f16434d = rVar;
        this.f16435e = new ArrayList(c5395v.f58966c);
        this.f16436f = eVar;
        this.f16439i = executor;
        this.f16431a = j10;
        this.f16432b = j11;
        G2.b bVar = eVar.f5473a;
        bVar.getClass();
        this.f16437g = bVar;
        this.f16438h = G2.i.f5499a;
        this.f16441k = new ArrayList();
        this.f16440j = P.Q(20000L);
    }

    public static F2.l d(Uri uri) {
        Map map = Collections.EMPTY_MAP;
        P4.y.s(uri, "The uri must be set.");
        return new F2.l(uri, 0L, 1, null, map, 0L, -1L, null, 1);
    }

    public static void f(List list, G2.i iVar, long j10) {
        HashMap hashMap = new HashMap();
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            z zVar = (z) list.get(i11);
            F2.l lVar = zVar.f16548b;
            String a2 = iVar.a(lVar);
            Integer num = (Integer) hashMap.get(a2);
            z zVar2 = num == null ? null : (z) list.get(num.intValue());
            if (zVar2 != null) {
                long j11 = zVar2.f16547a;
                F2.l lVar2 = zVar2.f16548b;
                if (zVar.f16547a <= j11 + j10) {
                    Uri uri = lVar2.f4842a;
                    long j12 = lVar2.f4848g;
                    if (uri.equals(lVar.f4842a)) {
                        if (j12 != -1 && lVar2.f4847f + j12 == lVar.f4847f && Objects.equals(lVar2.f4849h, lVar.f4849h) && lVar2.f4850i == lVar.f4850i && lVar2.f4844c == lVar.f4844c && lVar2.f4846e.equals(lVar.f4846e)) {
                            long j13 = lVar.f4848g;
                            F2.l c2 = lVar2.c(0L, j13 != -1 ? j12 + j13 : -1L);
                            num.getClass();
                            list.set(num.intValue(), new z(j11, c2));
                        }
                    }
                }
            }
            hashMap.put(a2, Integer.valueOf(i10));
            list.set(i10, zVar);
            i10++;
        }
        P.W(i10, list.size(), list);
    }

    @Override // V2.p
    public final void a(m mVar) {
        G2.f b7;
        byte[] bArr;
        boolean z5;
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayDeque arrayDeque2 = new ArrayDeque();
        try {
            G2.e eVar = this.f16436f;
            InterfaceC0374g interfaceC0374g = eVar.f5476d;
            G2.f b8 = eVar.b(interfaceC0374g != null ? interfaceC0374g.a() : null, 1);
            q qVar = (q) c(new u(this, b8, this.f16433c), false);
            if (!this.f16435e.isEmpty()) {
                qVar = (q) qVar.a(this.f16435e);
            }
            ArrayList e10 = e(b8, qVar, false);
            Collections.sort(e10);
            f(e10, this.f16438h, this.f16440j);
            int size = e10.size();
            int i10 = 0;
            long j10 = 0;
            long j11 = 0;
            for (int size2 = e10.size() - 1; size2 >= 0; size2--) {
                F2.l lVar = ((z) e10.get(size2)).f16548b;
                String a2 = this.f16438h.a(lVar);
                long j12 = lVar.f4848g;
                if (j12 == -1) {
                    long a10 = G2.q.a(((G2.w) this.f16437g).j(a2));
                    if (a10 != -1) {
                        j12 = a10 - lVar.f4847f;
                    }
                }
                long j13 = j12;
                long g8 = ((G2.w) this.f16437g).g(a2, lVar.f4847f, j13);
                j11 += g8;
                if (j13 != -1) {
                    if (j13 == g8) {
                        i10++;
                        e10.remove(size2);
                    }
                    if (j10 != -1) {
                        j10 += j13;
                    }
                } else {
                    j10 = -1;
                }
            }
            y yVar = new y(mVar, j10, size, j11, i10);
            arrayDeque.addAll(e10);
            while (!this.f16442l && !arrayDeque.isEmpty()) {
                if (arrayDeque2.isEmpty()) {
                    G2.e eVar2 = this.f16436f;
                    InterfaceC0374g interfaceC0374g2 = eVar2.f5476d;
                    b7 = eVar2.b(interfaceC0374g2 != null ? interfaceC0374g2.a() : null, 1);
                    bArr = new byte[131072];
                } else {
                    A a11 = (A) arrayDeque2.removeFirst();
                    b7 = a11.f16427h;
                    bArr = a11.f16429j;
                }
                A a12 = new A((z) arrayDeque.removeFirst(), b7, yVar, bArr);
                b(a12);
                this.f16439i.execute(a12);
                for (int size3 = this.f16441k.size() - 1; size3 >= 0; size3--) {
                    A a13 = (A) this.f16441k.get(size3);
                    try {
                        if (!arrayDeque.isEmpty()) {
                            C0213f c0213f = a13.f2403b;
                            synchronized (c0213f) {
                                z5 = c0213f.f2336b;
                            }
                            if (!z5) {
                                continue;
                            }
                        }
                        a13.get();
                        g(size3);
                        arrayDeque2.addLast(a13);
                    } catch (ExecutionException e11) {
                        Throwable cause = e11.getCause();
                        cause.getClass();
                        if (!(cause instanceof IOException)) {
                            throw cause;
                        }
                        throw ((IOException) cause);
                    }
                }
                a12.f2402a.b();
            }
            for (int i11 = 0; i11 < this.f16441k.size(); i11++) {
                ((C2.z) this.f16441k.get(i11)).cancel(true);
            }
            for (int size4 = this.f16441k.size() - 1; size4 >= 0; size4--) {
                ((C2.z) this.f16441k.get(size4)).a();
                g(size4);
            }
        } catch (Throwable th2) {
            for (int i12 = 0; i12 < this.f16441k.size(); i12++) {
                ((C2.z) this.f16441k.get(i12)).cancel(true);
            }
            for (int size5 = this.f16441k.size() - 1; size5 >= 0; size5--) {
                ((C2.z) this.f16441k.get(size5)).a();
                g(size5);
            }
            throw th2;
        }
    }

    public final void b(C2.z zVar) {
        synchronized (this.f16441k) {
            try {
                if (this.f16442l) {
                    throw new InterruptedException();
                }
                this.f16441k.add(zVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final Object c(gd.s sVar, boolean z5) {
        if (z5) {
            C2.z zVar = (C2.z) sVar.get();
            zVar.run();
            try {
                return zVar.get();
            } catch (ExecutionException e10) {
                Throwable cause = e10.getCause();
                cause.getClass();
                if (cause instanceof IOException) {
                    throw ((IOException) cause);
                }
                String str = P.f2293a;
                throw e10;
            }
        }
        if (this.f16442l) {
            throw new InterruptedException();
        }
        C2.z zVar2 = (C2.z) sVar.get();
        b(zVar2);
        this.f16439i.execute(zVar2);
        try {
            try {
                Object obj = zVar2.get();
                zVar2.a();
                synchronized (this.f16441k) {
                    this.f16441k.remove(zVar2);
                }
                return obj;
            } catch (ExecutionException e11) {
                Throwable cause2 = e11.getCause();
                cause2.getClass();
                if (cause2 instanceof IOException) {
                    throw ((IOException) cause2);
                }
                String str2 = P.f2293a;
                throw e11;
            }
        } catch (Throwable th2) {
            zVar2.a();
            synchronized (this.f16441k) {
                this.f16441k.remove(zVar2);
                throw th2;
            }
        }
    }

    @Override // V2.p
    public final void cancel() {
        synchronized (this.f16441k) {
            try {
                this.f16442l = true;
                for (int i10 = 0; i10 < this.f16441k.size(); i10++) {
                    ((C2.z) this.f16441k.get(i10)).cancel(true);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public abstract ArrayList e(G2.f fVar, q qVar, boolean z5);

    public final void g(int i10) {
        synchronized (this.f16441k) {
            this.f16441k.remove(i10);
        }
    }

    @Override // V2.p
    public final void remove() {
        G2.i iVar = this.f16438h;
        G2.b bVar = this.f16437g;
        F2.l lVar = this.f16433c;
        G2.f b7 = this.f16436f.b(null, 1);
        try {
            try {
                ArrayList e10 = e(b7, (q) c(new u(this, b7, lVar), true), true);
                for (int i10 = 0; i10 < e10.size(); i10++) {
                    ((G2.w) bVar).m(iVar.a(((z) e10.get(i10)).f16548b));
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (Exception unused2) {
            }
        } finally {
            ((G2.w) bVar).m(iVar.a(lVar));
        }
    }
}
