package io.ktor.utils.io;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import pl.C4601a;

/* renamed from: io.ktor.utils.io.m, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3790m implements InterfaceC3796t, G {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f47688g = AtomicReferenceFieldUpdater.newUpdater(C3790m.class, Object.class, "suspensionSlot");

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f47689h = AtomicReferenceFieldUpdater.newUpdater(C3790m.class, Object.class, "_closedCause");

    /* renamed from: b, reason: collision with root package name */
    public final boolean f47690b;
    private volatile int flushBufferSize;

    /* renamed from: c, reason: collision with root package name */
    public final C4601a f47691c = new C4601a();

    /* renamed from: d, reason: collision with root package name */
    public final Object f47692d = new Object();
    volatile /* synthetic */ Object suspensionSlot = C3780c.f47671b;

    /* renamed from: e, reason: collision with root package name */
    public final C4601a f47693e = new C4601a();

    /* renamed from: f, reason: collision with root package name */
    public final C4601a f47694f = new C4601a();
    volatile /* synthetic */ Object _closedCause = null;

    public C3790m(boolean z5) {
        this.f47690b = z5;
    }

    @Override // io.ktor.utils.io.InterfaceC3796t
    public final void a(Throwable th2) {
        if (this._closedCause != null) {
            return;
        }
        L l10 = new L(th2);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f47689h;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, null, l10) && atomicReferenceFieldUpdater.get(this) == null) {
        }
        g(l10.a(K.f47651a));
    }

    @Override // io.ktor.utils.io.InterfaceC3796t
    public final Throwable b() {
        L l10 = (L) this._closedCause;
        if (l10 != null) {
            return l10.a(K.f47651a);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // io.ktor.utils.io.InterfaceC3796t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(int r13, Cj.c r14) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.C3790m.c(int, Cj.c):java.lang.Object");
    }

    @Override // io.ktor.utils.io.InterfaceC3796t
    public final C4601a d() {
        Throwable a2;
        L l10 = (L) this._closedCause;
        if (l10 != null && (a2 = l10.a(C3788k.f47686a)) != null) {
            throw a2;
        }
        if (this.f47693e.n1()) {
            m();
        }
        return this.f47693e;
    }

    @Override // io.ktor.utils.io.InterfaceC3796t
    public final boolean e() {
        if (b() == null) {
            return l() && this.flushBufferSize == 0 && this.f47693e.n1();
        }
        return true;
    }

    public final void f() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        j();
        L l10 = J.f47650b;
        do {
            atomicReferenceFieldUpdater = f47689h;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, l10)) {
                g(null);
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
    }

    public final void g(Throwable th2) {
        C3778a c3778a;
        if (th2 != null) {
            c3778a = new C3778a(th2);
        } else {
            InterfaceC3784g.f47676a.getClass();
            c3778a = C3779b.f47669b;
        }
        InterfaceC3784g interfaceC3784g = (InterfaceC3784g) f47688g.getAndSet(this, c3778a);
        if (interfaceC3784g instanceof InterfaceC3782e) {
            ((InterfaceC3782e) interfaceC3784g).a(th2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[LOOP:0: B:11:0x004b->B:29:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(Cj.c r12) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.C3790m.h(Cj.c):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(8:5|6|7|(1:(1:10)(2:26|27))(3:28|29|(1:31))|11|12|(2:13|(3:22|23|24)(1:15))|19))|34|6|7|(0)(0)|11|12|(2:13|(0)(0))|19) */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0029, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0047, code lost:
    
        r0 = kotlin.Result.INSTANCE;
        kotlin.Result.m66constructorimpl(kotlin.ResultKt.createFailure(r5));
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof io.ktor.utils.io.C3787j
            if (r0 == 0) goto L13
            r0 = r5
            io.ktor.utils.io.j r0 = (io.ktor.utils.io.C3787j) r0
            int r1 = r0.f47685l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f47685l = r1
            goto L18
        L13:
            io.ktor.utils.io.j r0 = new io.ktor.utils.io.j
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f47683j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f47685l
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.ResultKt.a(r5)     // Catch: java.lang.Throwable -> L29
            goto L41
        L29:
            r5 = move-exception
            goto L47
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L33:
            kotlin.ResultKt.a(r5)
            kotlin.Result$Companion r5 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L29
            r0.f47685l = r3     // Catch: java.lang.Throwable -> L29
            java.lang.Object r5 = r4.h(r0)     // Catch: java.lang.Throwable -> L29
            if (r5 != r1) goto L41
            return r1
        L41:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L29
            kotlin.Result.m66constructorimpl(r5)     // Catch: java.lang.Throwable -> L29
            goto L50
        L47:
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)
            kotlin.Result.m66constructorimpl(r5)
        L50:
            io.ktor.utils.io.L r5 = io.ktor.utils.io.J.f47650b
        L52:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = io.ktor.utils.io.C3790m.f47689h
            r1 = 0
            boolean r2 = r0.compareAndSet(r4, r1, r5)
            if (r2 == 0) goto L61
            r4.g(r1)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L61:
            java.lang.Object r0 = r0.get(r4)
            if (r0 == 0) goto L52
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.C3790m.i(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void j() {
        if (this.f47694f.n1()) {
            return;
        }
        synchronized (this.f47692d) {
            C4601a c4601a = this.f47694f;
            int i10 = (int) c4601a.f54034c;
            this.f47691c.e(c4601a);
            this.flushBufferSize += i10;
            Unit unit = Unit.INSTANCE;
        }
        InterfaceC3784g interfaceC3784g = (InterfaceC3784g) this.suspensionSlot;
        if (interfaceC3784g instanceof C3781d) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f47688g;
            C3780c c3780c = C3780c.f47671b;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, interfaceC3784g, c3780c)) {
                if (atomicReferenceFieldUpdater.get(this) != interfaceC3784g) {
                    return;
                }
            }
            ((InterfaceC3782e) interfaceC3784g).resume();
        }
    }

    public final C4601a k() {
        Throwable a2;
        if (!l()) {
            return this.f47694f;
        }
        L l10 = (L) this._closedCause;
        if (l10 == null || (a2 = l10.a(C3789l.f47687a)) == null) {
            throw new O(null, null);
        }
        throw a2;
    }

    public final boolean l() {
        return this._closedCause != null;
    }

    public final void m() {
        synchronized (this.f47692d) {
            this.f47691c.f(this.f47693e);
            this.flushBufferSize = 0;
            Unit unit = Unit.INSTANCE;
        }
        InterfaceC3784g interfaceC3784g = (InterfaceC3784g) this.suspensionSlot;
        if (interfaceC3784g instanceof C3783f) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f47688g;
            C3780c c3780c = C3780c.f47671b;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, interfaceC3784g, c3780c)) {
                if (atomicReferenceFieldUpdater.get(this) != interfaceC3784g) {
                    return;
                }
            }
            ((InterfaceC3782e) interfaceC3784g).resume();
        }
    }

    public final String toString() {
        return "ByteChannel[" + hashCode() + ']';
    }
}
