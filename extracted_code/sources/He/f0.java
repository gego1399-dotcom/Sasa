package He;

import b2.InterfaceC1445h;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public final Ke.l f6429a;

    /* renamed from: b, reason: collision with root package name */
    public final W f6430b;

    /* renamed from: c, reason: collision with root package name */
    public final S f6431c;

    /* renamed from: d, reason: collision with root package name */
    public final j0 f6432d;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC1445h f6433e;

    /* renamed from: f, reason: collision with root package name */
    public final E f6434f;

    /* renamed from: g, reason: collision with root package name */
    public final Aj.k f6435g;

    /* renamed from: h, reason: collision with root package name */
    public J f6436h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f6437i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f6438j;

    /* renamed from: k, reason: collision with root package name */
    public String f6439k;

    public f0(Ke.l sessionsSettings, W sessionGenerator, S sessionFirelogPublisher, j0 timeProvider, InterfaceC1445h sessionDataStore, E processDataManager, Aj.k backgroundDispatcher) {
        Intrinsics.d(sessionsSettings, "sessionsSettings");
        Intrinsics.d(sessionGenerator, "sessionGenerator");
        Intrinsics.d(sessionFirelogPublisher, "sessionFirelogPublisher");
        Intrinsics.d(timeProvider, "timeProvider");
        Intrinsics.d(sessionDataStore, "sessionDataStore");
        Intrinsics.d(processDataManager, "processDataManager");
        Intrinsics.d(backgroundDispatcher, "backgroundDispatcher");
        this.f6429a = sessionsSettings;
        this.f6430b = sessionGenerator;
        this.f6431c = sessionFirelogPublisher;
        this.f6432d = timeProvider;
        this.f6433e = sessionDataStore;
        this.f6434f = processDataManager;
        this.f6435g = backgroundDispatcher;
        c0 c0Var = c0.f6404a;
        this.f6439k = "";
        dl.J.x(dl.J.b(backgroundDispatcher), null, null, new b0(this, null, 0), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(He.f0 r4, java.lang.String r5, He.c0 r6, kotlin.coroutines.Continuation r7) {
        /*
            boolean r0 = r7 instanceof He.e0
            if (r0 == 0) goto L13
            r0 = r7
            He.e0 r0 = (He.e0) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            He.e0 r0 = new He.e0
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.f6423l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.n
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            He.c0 r6 = r0.f6422k
            java.lang.String r5 = r0.f6421j
            kotlin.ResultKt.a(r7)
            goto L54
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.a(r7)
            java.lang.String r7 = r4.f6439k
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r5)
            if (r7 == 0) goto L43
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L43:
            r4.f6439k = r5
            Ie.c r4 = Ie.c.f7934a
            r0.f6421j = r5
            r0.f6422k = r6
            r0.n = r3
            java.lang.Object r7 = r4.b(r0)
            if (r7 != r1) goto L54
            return r1
        L54:
            java.util.Map r7 = (java.util.Map) r7
            java.util.Collection r4 = r7.values()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L60:
            boolean r7 = r4.hasNext()
            if (r7 == 0) goto Lb1
            java.lang.Object r7 = r4.next()
            Od.i r7 = (Od.i) r7
            Ie.e r0 = new Ie.e
            r0.<init>(r5)
            r7.getClass()
            java.util.Objects.toString(r0)
            r0 = 3
            java.lang.String r1 = "FirebaseCrashlytics"
            android.util.Log.isLoggable(r1, r0)
            Od.h r7 = r7.f11314b
            monitor-enter(r7)
            java.lang.String r0 = r7.f11312c     // Catch: java.lang.Throwable -> L92
            boolean r0 = java.util.Objects.equals(r0, r5)     // Catch: java.lang.Throwable -> L92
            if (r0 != 0) goto L94
            Ud.c r0 = r7.f11310a     // Catch: java.lang.Throwable -> L92
            java.lang.String r1 = r7.f11311b     // Catch: java.lang.Throwable -> L92
            Od.h.a(r0, r1, r5)     // Catch: java.lang.Throwable -> L92
            r7.f11312c = r5     // Catch: java.lang.Throwable -> L92
            goto L94
        L92:
            r4 = move-exception
            goto Laf
        L94:
            monitor-exit(r7)
            int r7 = r6.ordinal()
            if (r7 == 0) goto La9
            if (r7 != r3) goto La3
            Ie.d r7 = Ie.d.f7936a
            r7.toString()
            goto L60
        La3:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        La9:
            Ie.d r7 = Ie.d.f7936a
            r7.toString()
            goto L60
        Laf:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L92
            throw r4
        Lb1:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: He.f0.a(He.f0, java.lang.String, He.c0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void b() {
        this.f6437i = false;
        if (this.f6436h == null) {
            return;
        }
        this.f6434f.a();
        dl.J.x(dl.J.b(this.f6435g), null, null, new b0(this, null, 1), 3);
    }

    public final void c() {
        this.f6437i = true;
        J j10 = this.f6436h;
        if (j10 == null) {
            this.f6438j = true;
            return;
        }
        Continuation continuation = null;
        if (j10 == null) {
            Intrinsics.k("localSessionData");
            throw null;
        }
        this.f6434f.a();
        if (e(j10) || d(j10)) {
            dl.J.x(dl.J.b(this.f6435g), null, null, new G4.b(this, j10, continuation, 2), 3);
        }
    }

    public final boolean d(J j10) {
        Map map = j10.f6340c;
        boolean z5 = true;
        E e10 = this.f6434f;
        if (map == null) {
            e10.a();
            return true;
        }
        e10.getClass();
        C c2 = (C) map.get(e10.a());
        if (c2 != null && c2.f6322a == e10.f6328c && Intrinsics.areEqual(c2.f6323b, (String) e10.f6329d.getValue())) {
            z5 = false;
        }
        if (z5) {
            e10.a();
        }
        return z5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0045, code lost:
    
        if (bl.C1543a.f(r7) == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0030, code lost:
    
        if (bl.C1543a.f(r7) == false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean e(He.J r10) {
        /*
            r9 = this;
            He.i0 r0 = r10.f6339b
            He.O r10 = r10.f6338a
            r1 = 0
            if (r0 == 0) goto L5c
            He.j0 r2 = r9.f6432d
            He.i0 r2 = r2.a()
            io.sentry.util.g r3 = bl.C1543a.f23213b
            long r2 = r2.f6467a
            long r4 = r0.f6467a
            long r2 = r2 - r4
            bl.c r0 = bl.c.f23221d
            long r2 = za.f.B0(r2, r0)
            Ke.l r0 = r9.f6429a
            Ke.r r4 = r0.f9165a
            bl.a r4 = r4.b()
            r5 = 0
            if (r4 == 0) goto L33
            long r7 = r4.f23217a
            int r4 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r4 <= 0) goto L33
            boolean r4 = bl.C1543a.f(r7)
            if (r4 != 0) goto L33
            goto L50
        L33:
            Ke.r r0 = r0.f9166b
            bl.a r0 = r0.b()
            if (r0 == 0) goto L48
            long r7 = r0.f23217a
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 <= 0) goto L48
            boolean r0 = bl.C1543a.f(r7)
            if (r0 != 0) goto L48
            goto L50
        L48:
            r0 = 30
            bl.c r4 = bl.c.f23223f
            long r7 = za.f.A0(r0, r4)
        L50:
            int r0 = bl.C1543a.c(r2, r7)
            if (r0 <= 0) goto L57
            r1 = 1
        L57:
            if (r1 == 0) goto L5b
            java.lang.String r10 = r10.f6345a
        L5b:
            return r1
        L5c:
            java.lang.String r10 = r10.f6345a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: He.f0.e(He.J):boolean");
    }
}
