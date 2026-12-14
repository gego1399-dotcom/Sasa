package oi;

import Aj.k;
import Bi.f;
import V7.C1006k;
import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import dl.C3059o0;
import dl.C3064r0;
import dl.G;
import dl.InterfaceC3061p0;
import f0.C3243k;
import java.io.Closeable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import mi.K0;
import ui.AbstractC4960c;
import ui.AbstractC4962e;
import ui.AbstractC4968k;
import ui.AbstractC4976t;
import ui.D;
import ui.E;
import ui.J;
import ui.r;
import ui.z;
import vi.C5066c;

/* renamed from: oi.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4526b implements G, Closeable {

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f53540k = AtomicIntegerFieldUpdater.newUpdater(C4526b.class, "closed");

    /* renamed from: a, reason: collision with root package name */
    public final ri.d f53541a;

    /* renamed from: b, reason: collision with root package name */
    public final C3064r0 f53542b;

    /* renamed from: c, reason: collision with root package name */
    public final k f53543c;
    private volatile /* synthetic */ int closed = 0;

    /* renamed from: d, reason: collision with root package name */
    public final f f53544d;

    /* renamed from: e, reason: collision with root package name */
    public final Ci.b f53545e;

    /* renamed from: f, reason: collision with root package name */
    public final f f53546f;

    /* renamed from: g, reason: collision with root package name */
    public final Ci.b f53547g;

    /* renamed from: h, reason: collision with root package name */
    public final Mi.f f53548h;

    /* renamed from: i, reason: collision with root package name */
    public final Ei.a f53549i;

    /* renamed from: j, reason: collision with root package name */
    public final C4529e f53550j;

    public C4526b(ri.d dVar, C4529e c4529e) {
        this.f53541a = dVar;
        C3064r0 c3064r0 = new C3064r0((InterfaceC3061p0) dVar.getCoroutineContext().get(C3059o0.f43021a));
        this.f53542b = c3064r0;
        this.f53543c = dVar.getCoroutineContext().plus(c3064r0);
        this.f53544d = new f(0);
        int i10 = 1;
        this.f53545e = new Ci.b(1);
        f fVar = new f(1);
        this.f53546f = fVar;
        this.f53547g = new Ci.b(0);
        this.f53548h = new Mi.f();
        this.f53549i = new Ei.a();
        C4529e c4529e2 = new C4529e();
        this.f53550j = c4529e2;
        Continuation continuation = null;
        fVar.g(f.f2057o, new ri.c(this, (ri.f) dVar, null));
        int i11 = 4;
        fVar.g(f.f2058p, new C1006k(this, continuation, i11));
        c4529e2.d(E.f55856b, new K0(i11));
        c4529e2.d(AbstractC4960c.f55894c, new K0(i11));
        c4529e2.d(AbstractC4968k.f55915d, new K0(i11));
        if (c4529e.f53557b) {
            ((LinkedHashMap) c4529e2.f53561f).put("DefaultTransformers", new K0(3));
        }
        c4529e2.d(J.f55867b, new K0(i11));
        C5066c c5066c = r.f55933b;
        c4529e2.d(c5066c, new K0(i11));
        if (c4529e.f53556a) {
            c4529e2.d(D.f55854d, new K0(i11));
        }
        c4529e2.f53556a = c4529e.f53556a;
        c4529e2.f53557b = c4529e.f53557b;
        c4529e2.f53558c = c4529e.f53558c;
        ((LinkedHashMap) c4529e2.f53559d).putAll((LinkedHashMap) c4529e.f53559d);
        ((LinkedHashMap) c4529e2.f53560e).putAll((LinkedHashMap) c4529e.f53560e);
        ((LinkedHashMap) c4529e2.f53561f).putAll((LinkedHashMap) c4529e.f53561f);
        if (c4529e.f53557b) {
            c4529e2.d(z.f55948b, new K0(i11));
        }
        Mi.a aVar = AbstractC4962e.f55896a;
        c4529e2.d(c5066c, new C4528d(7, c4529e2));
        Iterator it = ((LinkedHashMap) c4529e2.f53559d).values().iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(this);
        }
        Iterator it2 = ((LinkedHashMap) c4529e2.f53561f).values().iterator();
        while (it2.hasNext()) {
            ((Function1) it2.next()).invoke(this);
        }
        this.f53545e.g(Ci.b.f2745j, new C3243k(this, continuation, i10));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(Bi.c r5, Cj.c r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof oi.C4525a
            if (r0 == 0) goto L13
            r0 = r6
            oi.a r0 = (oi.C4525a) r0
            int r1 = r0.f53539l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f53539l = r1
            goto L18
        L13:
            oi.a r0 = new oi.a
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f53537j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f53539l
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r6)
            goto L48
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.a(r6)
            Ei.a r6 = r4.f53549i
            E6.v r2 = Di.a.f3563a
            r6.a(r2)
            java.lang.Object r6 = r5.f2040d
            r0.f53539l = r3
            Bi.f r2 = r4.f53544d
            java.lang.Object r6 = r2.a(r5, r6, r0)
            if (r6 != r1) goto L48
            return r1
        L48:
            java.lang.String r5 = "null cannot be cast to non-null type io.ktor.client.call.HttpClientCall"
            kotlin.jvm.internal.Intrinsics.b(r6, r5)
            pi.f r6 = (pi.C4595f) r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: oi.C4526b.a(Bi.c, Cj.c):java.lang.Object");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean isTerminated;
        if (f53540k.compareAndSet(this, 0, 1)) {
            Mi.f fVar = (Mi.f) this.f53548h.c(AbstractC4976t.f55935a);
            for (Mi.a aVar : CollectionsKt.G0(fVar.d().keySet())) {
                Intrinsics.b(aVar, "null cannot be cast to non-null type io.ktor.util.AttributeKey<kotlin.Any>");
                Object c2 = fVar.c(aVar);
                if (c2 instanceof AutoCloseable) {
                    AutoCloseable autoCloseable = (AutoCloseable) c2;
                    if (autoCloseable instanceof AutoCloseable) {
                        autoCloseable.close();
                    } else if (autoCloseable instanceof ExecutorService) {
                        ExecutorService executorService = (ExecutorService) autoCloseable;
                        if (executorService != ForkJoinPool.commonPool() && !(isTerminated = executorService.isTerminated())) {
                            executorService.shutdown();
                            boolean z5 = false;
                            while (!isTerminated) {
                                try {
                                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                                } catch (InterruptedException unused) {
                                    if (!z5) {
                                        executorService.shutdownNow();
                                        z5 = true;
                                    }
                                }
                            }
                            if (z5) {
                                Thread.currentThread().interrupt();
                            }
                        }
                    } else if (autoCloseable instanceof TypedArray) {
                        ((TypedArray) autoCloseable).recycle();
                    } else if (autoCloseable instanceof MediaMetadataRetriever) {
                        ((MediaMetadataRetriever) autoCloseable).release();
                    } else {
                        if (!(autoCloseable instanceof MediaDrm)) {
                            throw new IllegalArgumentException();
                        }
                        ((MediaDrm) autoCloseable).release();
                    }
                }
            }
            this.f53542b.h0();
        }
    }

    @Override // dl.G
    public final k getCoroutineContext() {
        return this.f53543c;
    }

    public final String toString() {
        return "HttpClient[" + this.f53541a + ']';
    }
}
