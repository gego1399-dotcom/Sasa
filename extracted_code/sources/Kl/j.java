package Kl;

import Gl.A;
import Gl.C0416m;
import Gl.D;
import Gl.I;
import Gl.InterfaceC0408e;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class j implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public final A f9309a;

    /* renamed from: b, reason: collision with root package name */
    public final D f9310b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f9311c;

    /* renamed from: d, reason: collision with root package name */
    public final o f9312d;

    /* renamed from: e, reason: collision with root package name */
    public final i f9313e;

    /* renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f9314f;

    /* renamed from: g, reason: collision with root package name */
    public Object f9315g;

    /* renamed from: h, reason: collision with root package name */
    public f f9316h;

    /* renamed from: i, reason: collision with root package name */
    public n f9317i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f9318j;

    /* renamed from: k, reason: collision with root package name */
    public e f9319k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f9320l;
    public boolean m;
    public boolean n;

    /* renamed from: o, reason: collision with root package name */
    public volatile boolean f9321o;

    /* renamed from: p, reason: collision with root package name */
    public volatile e f9322p;

    /* renamed from: q, reason: collision with root package name */
    public volatile n f9323q;

    public j(A a2, D originalRequest, boolean z5) {
        Intrinsics.d(originalRequest, "originalRequest");
        this.f9309a = a2;
        this.f9310b = originalRequest;
        this.f9311c = z5;
        this.f9312d = (o) a2.f5793b.f2418a;
        a2.f5796e.getClass();
        i iVar = new i(this);
        iVar.g(a2.f5810v, TimeUnit.MILLISECONDS);
        this.f9313e = iVar;
        this.f9314f = new AtomicBoolean();
        this.n = true;
    }

    public static final String a(j jVar) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(jVar.f9321o ? "canceled " : "");
        sb2.append(jVar.f9311c ? "web socket" : "call");
        sb2.append(" to ");
        sb2.append(jVar.f9310b.f5829a.h());
        return sb2.toString();
    }

    public final void b(n nVar) {
        byte[] bArr = Hl.b.f6703a;
        if (this.f9317i != null) {
            throw new IllegalStateException("Check failed.");
        }
        this.f9317i = nVar;
        nVar.f9344p.add(new h(this, this.f9315g));
    }

    public final IOException c(IOException iOException) {
        IOException ioe;
        Socket j10;
        byte[] bArr = Hl.b.f6703a;
        n nVar = this.f9317i;
        if (nVar != null) {
            synchronized (nVar) {
                j10 = j();
            }
            if (this.f9317i == null) {
                if (j10 != null) {
                    Hl.b.e(j10);
                }
            } else if (j10 != null) {
                throw new IllegalStateException("Check failed.");
            }
        }
        if (!this.f9318j && this.f9313e.j()) {
            ioe = new InterruptedIOException("timeout");
            if (iOException != null) {
                ioe.initCause(iOException);
            }
        } else {
            ioe = iOException;
        }
        if (iOException != null) {
            Intrinsics.checkNotNull(ioe);
            Intrinsics.d(ioe, "ioe");
        }
        return ioe;
    }

    public final void cancel() {
        Socket socket;
        if (this.f9321o) {
            return;
        }
        this.f9321o = true;
        e eVar = this.f9322p;
        if (eVar != null) {
            ((Ll.d) eVar.f9294d).cancel();
        }
        n nVar = this.f9323q;
        if (nVar == null || (socket = nVar.f9333c) == null) {
            return;
        }
        Hl.b.e(socket);
    }

    public final Object clone() {
        return new j(this.f9309a, this.f9310b, this.f9311c);
    }

    public final void d(InterfaceC0408e interfaceC0408e) {
        g gVar;
        if (!this.f9314f.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        Ol.n nVar = Ol.n.f11589a;
        this.f9315g = Ol.n.f11589a.g();
        C0416m c0416m = this.f9309a.f5792a;
        g gVar2 = new g(this, interfaceC0408e);
        c0416m.getClass();
        synchronized (c0416m) {
            c0416m.f5958b.add(gVar2);
            if (!this.f9311c) {
                String str = this.f9310b.f5829a.f5984d;
                Iterator it = c0416m.f5959c.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        Iterator it2 = c0416m.f5958b.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                gVar = null;
                                break;
                            } else {
                                gVar = (g) it2.next();
                                if (Intrinsics.areEqual(gVar.f9307c.f9310b.f5829a.f5984d, str)) {
                                    break;
                                }
                            }
                        }
                    } else {
                        gVar = (g) it.next();
                        if (Intrinsics.areEqual(gVar.f9307c.f9310b.f5829a.f5984d, str)) {
                            break;
                        }
                    }
                }
                if (gVar != null) {
                    gVar2.f9306b = gVar.f9306b;
                }
            }
            Unit unit = Unit.INSTANCE;
        }
        c0416m.d();
    }

    public final I e() {
        if (!this.f9314f.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        this.f9313e.i();
        Ol.n nVar = Ol.n.f11589a;
        this.f9315g = Ol.n.f11589a.g();
        try {
            C0416m c0416m = this.f9309a.f5792a;
            synchronized (c0416m) {
                c0416m.f5960d.add(this);
            }
            return g();
        } finally {
            C0416m c0416m2 = this.f9309a.f5792a;
            c0416m2.b(c0416m2.f5960d, this);
        }
    }

    public final void f(boolean z5) {
        e eVar;
        synchronized (this) {
            if (!this.n) {
                throw new IllegalStateException("released");
            }
            Unit unit = Unit.INSTANCE;
        }
        if (z5 && (eVar = this.f9322p) != null) {
            ((Ll.d) eVar.f9294d).cancel();
            ((j) eVar.f9292b).h(eVar, true, true, null);
        }
        this.f9319k = null;
    }

    public final I g() {
        ArrayList arrayList = new ArrayList();
        CollectionsKt__MutableCollectionsKt.addAll(arrayList, this.f9309a.f5794c);
        arrayList.add(new Ll.a(this.f9309a));
        arrayList.add(new Ll.a(this.f9309a.f5801j));
        arrayList.add(new Il.b());
        arrayList.add(a.f9275a);
        if (!this.f9311c) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, this.f9309a.f5795d);
        }
        arrayList.add(new Ll.b(this.f9311c));
        D d7 = this.f9310b;
        A a2 = this.f9309a;
        boolean z5 = false;
        try {
            try {
                I b7 = new Ll.f(this, arrayList, 0, null, d7, a2.f5811w, a2.f5812x, a2.f5813y).b(this.f9310b);
                if (this.f9321o) {
                    Hl.b.d(b7);
                    throw new IOException("Canceled");
                }
                i(null);
                return b7;
            } catch (IOException e10) {
                z5 = true;
                IOException i10 = i(e10);
                Intrinsics.b(i10, "null cannot be cast to non-null type kotlin.Throwable");
                throw i10;
            }
        } catch (Throwable th2) {
            if (!z5) {
                i(null);
            }
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:49:0x0013, B:10:0x0022, B:12:0x0026, B:13:0x0028, B:15:0x002c, B:19:0x0035, B:21:0x0039, B:25:0x0042, B:7:0x001c), top: B:48:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0026 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:49:0x0013, B:10:0x0022, B:12:0x0026, B:13:0x0028, B:15:0x002c, B:19:0x0035, B:21:0x0039, B:25:0x0042, B:7:0x001c), top: B:48:0x0013 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.IOException h(Kl.e r3, boolean r4, boolean r5, java.io.IOException r6) {
        /*
            r2 = this;
            java.lang.String r0 = "exchange"
            kotlin.jvm.internal.Intrinsics.d(r3, r0)
            Kl.e r0 = r2.f9322p
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r3 != 0) goto Le
            goto L60
        Le:
            monitor-enter(r2)
            r3 = 1
            r0 = 0
            if (r4 == 0) goto L1a
            boolean r1 = r2.f9320l     // Catch: java.lang.Throwable -> L18
            if (r1 != 0) goto L20
            goto L1a
        L18:
            r3 = move-exception
            goto L61
        L1a:
            if (r5 == 0) goto L41
            boolean r1 = r2.m     // Catch: java.lang.Throwable -> L18
            if (r1 == 0) goto L41
        L20:
            if (r4 == 0) goto L24
            r2.f9320l = r0     // Catch: java.lang.Throwable -> L18
        L24:
            if (r5 == 0) goto L28
            r2.m = r0     // Catch: java.lang.Throwable -> L18
        L28:
            boolean r4 = r2.f9320l     // Catch: java.lang.Throwable -> L18
            if (r4 != 0) goto L32
            boolean r5 = r2.m     // Catch: java.lang.Throwable -> L18
            if (r5 != 0) goto L32
            r5 = r3
            goto L33
        L32:
            r5 = r0
        L33:
            if (r4 != 0) goto L3e
            boolean r4 = r2.m     // Catch: java.lang.Throwable -> L18
            if (r4 != 0) goto L3e
            boolean r4 = r2.n     // Catch: java.lang.Throwable -> L18
            if (r4 != 0) goto L3e
            r0 = r3
        L3e:
            r4 = r0
            r0 = r5
            goto L42
        L41:
            r4 = r0
        L42:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L18
            monitor-exit(r2)
            if (r0 == 0) goto L59
            r5 = 0
            r2.f9322p = r5
            Kl.n r5 = r2.f9317i
            if (r5 == 0) goto L59
            monitor-enter(r5)
            int r0 = r5.m     // Catch: java.lang.Throwable -> L56
            int r0 = r0 + r3
            r5.m = r0     // Catch: java.lang.Throwable -> L56
            monitor-exit(r5)
            goto L59
        L56:
            r3 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L56
            throw r3
        L59:
            if (r4 == 0) goto L60
            java.io.IOException r3 = r2.c(r6)
            return r3
        L60:
            return r6
        L61:
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: Kl.j.h(Kl.e, boolean, boolean, java.io.IOException):java.io.IOException");
    }

    public final IOException i(IOException iOException) {
        boolean z5;
        synchronized (this) {
            try {
                z5 = false;
                if (this.n) {
                    this.n = false;
                    if (!this.f9320l && !this.m) {
                        z5 = true;
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z5 ? c(iOException) : iOException;
    }

    public final Socket j() {
        n nVar = this.f9317i;
        Intrinsics.checkNotNull(nVar);
        byte[] bArr = Hl.b.f6703a;
        ArrayList arrayList = nVar.f9344p;
        Iterator it = arrayList.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            }
            if (Intrinsics.areEqual(((Reference) it.next()).get(), this)) {
                break;
            }
            i10++;
        }
        if (i10 == -1) {
            throw new IllegalStateException("Check failed.");
        }
        arrayList.remove(i10);
        this.f9317i = null;
        if (!arrayList.isEmpty()) {
            return null;
        }
        nVar.f9345q = System.nanoTime();
        o oVar = this.f9312d;
        ConcurrentLinkedQueue concurrentLinkedQueue = oVar.f9349d;
        Jl.c cVar = oVar.f9347b;
        byte[] bArr2 = Hl.b.f6703a;
        if (!nVar.f9340j) {
            cVar.c(oVar.f9348c, 0L);
            return null;
        }
        nVar.f9340j = true;
        concurrentLinkedQueue.remove(nVar);
        if (concurrentLinkedQueue.isEmpty()) {
            cVar.a();
        }
        Socket socket = nVar.f9334d;
        Intrinsics.checkNotNull(socket);
        return socket;
    }
}
