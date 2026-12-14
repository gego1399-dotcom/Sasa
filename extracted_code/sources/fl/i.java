package fl;

import Rh.C;
import Rh.J;
import T0.C0923q;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import dl.C3056n;
import dl.InterfaceC3054m;
import dl.R0;
import il.AbstractC3773b;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ll.C4176e;
import ll.InterfaceC4177f;

/* loaded from: classes.dex */
public class i implements m {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f44806d = AtomicLongFieldUpdater.newUpdater(i.class, "sendersAndCloseStatus$volatile");

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f44807e = AtomicLongFieldUpdater.newUpdater(i.class, "receivers$volatile");

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f44808f = AtomicLongFieldUpdater.newUpdater(i.class, "bufferEnd$volatile");

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f44809g = AtomicLongFieldUpdater.newUpdater(i.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f44810h = AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, "sendSegment$volatile");

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f44811i = AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, "receiveSegment$volatile");

    /* renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f44812j = AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, "bufferEndSegment$volatile");

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f44813k = AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, "_closeCause$volatile");

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f44814l = AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;

    /* renamed from: a, reason: collision with root package name */
    public final int f44815a;

    /* renamed from: b, reason: collision with root package name */
    public final Function1 f44816b;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;

    /* renamed from: c, reason: collision with root package name */
    public final C3321b f44817c;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    public i(int i10, Function1 function1) {
        this.f44815a = i10;
        this.f44816b = function1;
        if (i10 < 0) {
            throw new IllegalArgumentException(C.j(i10, "Invalid channel capacity: ", ", should be >=0").toString());
        }
        q qVar = k.f44819a;
        this.bufferEnd$volatile = i10 != 0 ? i10 != Integer.MAX_VALUE ? i10 : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = f44808f.get(this);
        q qVar2 = new q(0L, null, this, 3);
        this.sendSegment$volatile = qVar2;
        this.receiveSegment$volatile = qVar2;
        if (B()) {
            qVar2 = k.f44819a;
            Intrinsics.b(qVar2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = qVar2;
        this.f44817c = function1 != null ? new C3321b(0, this) : null;
        this._closeCause$volatile = k.f44835s;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object E(fl.i r13, Cj.c r14) {
        /*
            boolean r0 = r14 instanceof fl.g
            if (r0 == 0) goto L14
            r0 = r14
            fl.g r0 = (fl.g) r0
            int r1 = r0.f44802l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f44802l = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            fl.g r0 = new fl.g
            r0.<init>(r13, r14)
            goto L12
        L1a:
            java.lang.Object r14 = r6.f44800j
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r6.f44802l
            r2 = 1
            if (r1 == 0) goto L37
            if (r1 != r2) goto L2f
            kotlin.ResultKt.a(r14)
            fl.p r14 = (fl.p) r14
            java.lang.Object r13 = r14.f44841a
            return r13
        L2f:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L37:
            kotlin.ResultKt.a(r14)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r14 = fl.i.f44811i
            java.lang.Object r14 = r14.get(r13)
            fl.q r14 = (fl.q) r14
        L42:
            boolean r1 = r13.y()
            if (r1 == 0) goto L52
            java.lang.Throwable r13 = r13.m()
            fl.n r14 = new fl.n
            r14.<init>(r13)
            return r14
        L52:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = fl.i.f44807e
            long r4 = r1.getAndIncrement(r13)
            int r1 = fl.k.f44820b
            long r7 = (long) r1
            long r9 = r4 / r7
            long r7 = r4 % r7
            int r3 = (int) r7
            long r7 = r14.f47253c
            int r1 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r1 == 0) goto L6f
            fl.q r1 = r13.l(r9, r14)
            if (r1 != 0) goto L6d
            goto L42
        L6d:
            r8 = r1
            goto L70
        L6f:
            r8 = r14
        L70:
            r12 = 0
            r7 = r13
            r9 = r3
            r10 = r4
            java.lang.Object r13 = r7.J(r8, r9, r10, r12)
            r1 = r7
            Od.w r14 = fl.k.m
            if (r13 == r14) goto La2
            Od.w r14 = fl.k.f44831o
            if (r13 != r14) goto L8f
            long r13 = r1.u()
            int r13 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r13 >= 0) goto L8c
            r8.b()
        L8c:
            r13 = r1
            r14 = r8
            goto L42
        L8f:
            Od.w r14 = fl.k.n
            if (r13 != r14) goto L9e
            r6.f44802l = r2
            r2 = r8
            java.lang.Object r13 = r1.F(r2, r3, r4, r6)
            if (r13 != r0) goto L9d
            return r0
        L9d:
            return r13
        L9e:
            r8.b()
            return r13
        La2:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "unexpected"
            r13.<init>(r14)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: fl.i.E(fl.i, Cj.c):java.lang.Object");
    }

    public static final q a(i iVar, long j10, q qVar) {
        Object a2;
        i iVar2;
        q qVar2 = k.f44819a;
        j jVar = j.f44818a;
        loop0: while (true) {
            a2 = AbstractC3773b.a(qVar, j10, jVar);
            if (!il.h.c(a2)) {
                il.s b7 = il.h.b(a2);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f44810h;
                    il.s sVar = (il.s) atomicReferenceFieldUpdater.get(iVar);
                    if (sVar.f47253c >= b7.f47253c) {
                        break loop0;
                    }
                    if (!b7.j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(iVar, sVar, b7)) {
                        if (atomicReferenceFieldUpdater.get(iVar) != sVar) {
                            if (b7.f()) {
                                b7.e();
                            }
                        }
                    }
                    if (sVar.f()) {
                        sVar.e();
                    }
                }
            } else {
                break;
            }
        }
        boolean c2 = il.h.c(a2);
        AtomicLongFieldUpdater atomicLongFieldUpdater = f44807e;
        if (c2) {
            iVar.z();
            if (qVar.f47253c * k.f44820b < atomicLongFieldUpdater.get(iVar)) {
                qVar.b();
                return null;
            }
        } else {
            q qVar3 = (q) il.h.b(a2);
            long j11 = qVar3.f47253c;
            if (j11 <= j10) {
                return qVar3;
            }
            long j12 = k.f44820b * j11;
            while (true) {
                long j13 = f44806d.get(iVar);
                long j14 = 1152921504606846975L & j13;
                if (j14 >= j12) {
                    iVar2 = iVar;
                    break;
                }
                iVar2 = iVar;
                if (f44806d.compareAndSet(iVar2, j13, (((int) (j13 >> 60)) << 60) + j14)) {
                    break;
                }
                iVar = iVar2;
            }
            if (j11 * k.f44820b < atomicLongFieldUpdater.get(iVar2)) {
                qVar3.b();
            }
        }
        return null;
    }

    public static final void c(i iVar, Object obj, C3056n c3056n) {
        Function1 function1 = iVar.f44816b;
        if (function1 != null) {
            Hf.c.r(function1, obj, c3056n.f43017e);
        }
        Throwable p10 = iVar.p();
        Result.Companion companion = Result.INSTANCE;
        c3056n.resumeWith(Result.m66constructorimpl(ResultKt.createFailure(p10)));
    }

    public static final int d(i iVar, q qVar, int i10, Object obj, long j10, Object obj2, boolean z5) {
        qVar.n(i10, obj);
        if (z5) {
            return iVar.K(qVar, i10, obj, j10, obj2, z5);
        }
        Object l10 = qVar.l(i10);
        if (l10 == null) {
            if (iVar.f(j10)) {
                if (qVar.k(i10, null, k.f44822d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (qVar.k(i10, null, obj2)) {
                    return 2;
                }
            }
        } else if (l10 instanceof R0) {
            qVar.n(i10, null);
            if (iVar.H(l10, obj)) {
                qVar.o(i10, k.f44827i);
                return 0;
            }
            Od.w wVar = k.f44829k;
            if (qVar.f44843f.getAndSet((i10 * 2) + 1, wVar) == wVar) {
                return 5;
            }
            qVar.m(i10, true);
            return 5;
        }
        return iVar.K(qVar, i10, obj, j10, obj2, z5);
    }

    public static void v(i iVar) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f44809g;
        if ((atomicLongFieldUpdater.addAndGet(iVar, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(iVar) & 4611686018427387904L) != 0) {
            }
        }
    }

    public boolean A() {
        return false;
    }

    public final boolean B() {
        long j10 = f44808f.get(this);
        return j10 == 0 || j10 == Long.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0011, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void C(long r5, fl.q r7) {
        /*
            r4 = this;
        L0:
            long r0 = r7.f47253c
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L11
            il.c r0 = r7.c()
            fl.q r0 = (fl.q) r0
            if (r0 != 0) goto Lf
            goto L11
        Lf:
            r7 = r0
            goto L0
        L11:
            boolean r5 = r7.d()
            if (r5 == 0) goto L22
            il.c r5 = r7.c()
            fl.q r5 = (fl.q) r5
            if (r5 != 0) goto L20
            goto L22
        L20:
            r7 = r5
            goto L11
        L22:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = fl.i.f44812j
            java.lang.Object r6 = r5.get(r4)
            il.s r6 = (il.s) r6
            long r0 = r6.f47253c
            long r2 = r7.f47253c
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L33
            goto L49
        L33:
            boolean r0 = r7.j()
            if (r0 != 0) goto L3a
            goto L11
        L3a:
            boolean r5 = com.fingerprintjs.android.fpjs_pro.AbstractC1704b.p(r5, r4, r6, r7)
            if (r5 == 0) goto L4a
            boolean r5 = r6.f()
            if (r5 == 0) goto L49
            r6.e()
        L49:
            return
        L4a:
            boolean r5 = r7.f()
            if (r5 == 0) goto L22
            r7.e()
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: fl.i.C(long, fl.q):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0011, code lost:
    
        r4 = Hf.c.s(r1, r4, null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object D(java.lang.Object r4, kotlin.coroutines.Continuation r5) {
        /*
            r3 = this;
            dl.n r0 = new dl.n
            kotlin.coroutines.Continuation r1 = Bj.g.intercepted(r5)
            r2 = 1
            r0.<init>(r2, r1)
            r0.s()
            kotlin.jvm.functions.Function1 r1 = r3.f44816b
            if (r1 == 0) goto L2c
            il.z r4 = Hf.c.t(r1, r4)
            if (r4 == 0) goto L2c
            java.lang.Throwable r1 = r3.p()
            kotlin.jvm.internal.k.i(r4, r1)
            kotlin.Result$Companion r1 = kotlin.Result.INSTANCE
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            java.lang.Object r4 = kotlin.Result.m66constructorimpl(r4)
            r0.resumeWith(r4)
            goto L3d
        L2c:
            java.lang.Throwable r4 = r3.p()
            kotlin.Result$Companion r1 = kotlin.Result.INSTANCE
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            java.lang.Object r4 = kotlin.Result.m66constructorimpl(r4)
            r0.resumeWith(r4)
        L3d:
            java.lang.Object r4 = r0.r()
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            if (r4 != r0) goto L4a
            A2.k.Q(r5)
        L4a:
            java.lang.Object r5 = Bj.h.getCOROUTINE_SUSPENDED()
            if (r4 != r5) goto L51
            return r4
        L51:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: fl.i.D(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object F(fl.q r16, int r17, long r18, Cj.c r20) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fl.i.F(fl.q, int, long, Cj.c):java.lang.Object");
    }

    public final void G(R0 r02, boolean z5) {
        if (r02 instanceof InterfaceC3054m) {
            Continuation continuation = (Continuation) r02;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m66constructorimpl(ResultKt.createFailure(z5 ? o() : p())));
            return;
        }
        if (r02 instanceof x) {
            C3056n c3056n = ((x) r02).f44848a;
            Result.Companion companion2 = Result.INSTANCE;
            c3056n.resumeWith(Result.m66constructorimpl(new p(new n(m()))));
            return;
        }
        if (!(r02 instanceof c)) {
            if (r02 instanceof InterfaceC4177f) {
                ((C4176e) ((InterfaceC4177f) r02)).g(this, k.f44830l);
                return;
            } else {
                throw new IllegalStateException(("Unexpected waiter: " + r02).toString());
            }
        }
        c cVar = (c) r02;
        C3056n c3056n2 = cVar.f44796b;
        Intrinsics.checkNotNull(c3056n2);
        cVar.f44796b = null;
        cVar.f44795a = k.f44830l;
        Throwable m = cVar.f44797c.m();
        if (m == null) {
            Result.Companion companion3 = Result.INSTANCE;
            c3056n2.resumeWith(Result.m66constructorimpl(Boolean.FALSE));
        } else {
            Result.Companion companion4 = Result.INSTANCE;
            c3056n2.resumeWith(Result.m66constructorimpl(ResultKt.createFailure(m)));
        }
    }

    public final boolean H(Object obj, Object obj2) {
        if (obj instanceof InterfaceC4177f) {
            return ((C4176e) ((InterfaceC4177f) obj)).g(this, obj2) == 0;
        }
        boolean z5 = obj instanceof x;
        Function1 function1 = this.f44816b;
        if (z5) {
            return k.a(((x) obj).f44848a, new p(obj2), function1 != null ? new C0923q(this) : null);
        }
        if (!(obj instanceof c)) {
            if (obj instanceof InterfaceC3054m) {
                return k.a((InterfaceC3054m) obj, obj2, function1 != null ? e() : null);
            }
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
        c cVar = (c) obj;
        C3056n c3056n = cVar.f44796b;
        Intrinsics.checkNotNull(c3056n);
        cVar.f44796b = null;
        cVar.f44795a = obj2;
        Boolean bool = Boolean.TRUE;
        Function1 function12 = cVar.f44797c.f44816b;
        return k.a(c3056n, bool, function12 != null ? new F.A(4, function12, obj2) : null);
    }

    public final boolean I(Object obj, q qVar, int i10) {
        ll.i iVar;
        if (obj instanceof InterfaceC3054m) {
            return k.a((InterfaceC3054m) obj, Unit.INSTANCE, null);
        }
        if (!(obj instanceof InterfaceC4177f)) {
            throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
        }
        int g8 = ((C4176e) obj).g(this, Unit.INSTANCE);
        if (g8 == 0) {
            iVar = ll.i.f51560a;
        } else if (g8 == 1) {
            iVar = ll.i.f51561b;
        } else if (g8 == 2) {
            iVar = ll.i.f51562c;
        } else {
            if (g8 != 3) {
                throw new IllegalStateException(("Unexpected internal result: " + g8).toString());
            }
            iVar = ll.i.f51563d;
        }
        if (iVar == ll.i.f51561b) {
            qVar.n(i10, null);
        }
        return iVar == ll.i.f51560a;
    }

    public final Object J(q qVar, int i10, long j10, Object obj) {
        Object l10 = qVar.l(i10);
        AtomicReferenceArray atomicReferenceArray = qVar.f44843f;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f44806d;
        if (l10 == null) {
            if (j10 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return k.n;
                }
                if (qVar.k(i10, l10, obj)) {
                    k();
                    return k.m;
                }
            }
        } else if (l10 == k.f44822d && qVar.k(i10, l10, k.f44827i)) {
            k();
            Object obj2 = atomicReferenceArray.get(i10 * 2);
            qVar.n(i10, null);
            return obj2;
        }
        while (true) {
            Object l11 = qVar.l(i10);
            if (l11 == null || l11 == k.f44823e) {
                if (j10 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (qVar.k(i10, l11, k.f44826h)) {
                        k();
                        return k.f44831o;
                    }
                } else {
                    if (obj == null) {
                        return k.n;
                    }
                    if (qVar.k(i10, l11, obj)) {
                        k();
                        return k.m;
                    }
                }
            } else {
                if (l11 != k.f44822d) {
                    Od.w wVar = k.f44828j;
                    if (l11 != wVar && l11 != k.f44826h) {
                        if (l11 == k.f44830l) {
                            k();
                            return k.f44831o;
                        }
                        if (l11 != k.f44825g && qVar.k(i10, l11, k.f44824f)) {
                            boolean z5 = l11 instanceof C3319A;
                            if (z5) {
                                l11 = ((C3319A) l11).f44788a;
                            }
                            if (I(l11, qVar, i10)) {
                                qVar.o(i10, k.f44827i);
                                k();
                                Object obj3 = atomicReferenceArray.get(i10 * 2);
                                qVar.n(i10, null);
                                return obj3;
                            }
                            qVar.o(i10, wVar);
                            qVar.i();
                            if (z5) {
                                k();
                            }
                            return k.f44831o;
                        }
                    }
                    return k.f44831o;
                }
                if (qVar.k(i10, l11, k.f44827i)) {
                    k();
                    Object obj4 = atomicReferenceArray.get(i10 * 2);
                    qVar.n(i10, null);
                    return obj4;
                }
            }
        }
    }

    public final int K(q qVar, int i10, Object obj, long j10, Object obj2, boolean z5) {
        while (true) {
            Object l10 = qVar.l(i10);
            if (l10 == null) {
                if (!f(j10) || z5) {
                    if (z5) {
                        if (qVar.k(i10, null, k.f44828j)) {
                            qVar.i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (qVar.k(i10, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (qVar.k(i10, null, k.f44822d)) {
                    break;
                }
            } else {
                if (l10 != k.f44823e) {
                    Od.w wVar = k.f44829k;
                    if (l10 == wVar) {
                        qVar.n(i10, null);
                        return 5;
                    }
                    if (l10 == k.f44826h) {
                        qVar.n(i10, null);
                        return 5;
                    }
                    if (l10 == k.f44830l) {
                        qVar.n(i10, null);
                        z();
                        return 4;
                    }
                    qVar.n(i10, null);
                    if (l10 instanceof C3319A) {
                        l10 = ((C3319A) l10).f44788a;
                    }
                    if (H(l10, obj)) {
                        qVar.o(i10, k.f44827i);
                        return 0;
                    }
                    if (qVar.f44843f.getAndSet((i10 * 2) + 1, wVar) != wVar) {
                        qVar.m(i10, true);
                    }
                    return 5;
                }
                if (qVar.k(i10, l10, k.f44822d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void L(long j10) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        i iVar = this;
        if (iVar.B()) {
            return;
        }
        while (true) {
            atomicLongFieldUpdater = f44808f;
            if (atomicLongFieldUpdater.get(iVar) > j10) {
                break;
            } else {
                iVar = this;
            }
        }
        int i10 = k.f44821c;
        int i11 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f44809g;
            if (i11 < i10) {
                long j11 = atomicLongFieldUpdater.get(iVar);
                if (j11 == (4611686018427387903L & atomicLongFieldUpdater2.get(iVar)) && j11 == atomicLongFieldUpdater.get(iVar)) {
                    return;
                } else {
                    i11++;
                }
            } else {
                while (true) {
                    long j12 = atomicLongFieldUpdater2.get(iVar);
                    if (atomicLongFieldUpdater2.compareAndSet(iVar, j12, (j12 & 4611686018427387903L) + 4611686018427387904L)) {
                        break;
                    } else {
                        iVar = this;
                    }
                }
                while (true) {
                    long j13 = atomicLongFieldUpdater.get(iVar);
                    long j14 = atomicLongFieldUpdater2.get(iVar);
                    long j15 = j14 & 4611686018427387903L;
                    boolean z5 = (j14 & 4611686018427387904L) != 0;
                    if (j13 == j15 && j13 == atomicLongFieldUpdater.get(iVar)) {
                        break;
                    }
                    if (z5) {
                        iVar = this;
                    } else {
                        iVar = this;
                        atomicLongFieldUpdater2.compareAndSet(iVar, j14, 4611686018427387904L + j15);
                    }
                }
                while (true) {
                    long j16 = atomicLongFieldUpdater2.get(iVar);
                    if (atomicLongFieldUpdater2.compareAndSet(iVar, j16, j16 & 4611686018427387903L)) {
                        return;
                    } else {
                        iVar = this;
                    }
                }
            }
        }
    }

    @Override // fl.y
    public final void b(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        h(cancellationException, true);
    }

    public final d e() {
        return new d(3, 0, i.class, this, "onCancellationImplDoNotCall", "onCancellationImplDoNotCall(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V");
    }

    public final boolean f(long j10) {
        return j10 < f44808f.get(this) || j10 < f44807e.get(this) + ((long) this.f44815a);
    }

    public final boolean g(Throwable th2) {
        return h(th2, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003c A[LOOP:2: B:17:0x003c->B:39:?, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006e A[LOOP:3: B:22:0x006e->B:30:?, LOOP_LABEL: LOOP:3: B:22:0x006e->B:30:?, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x004c A[LOOP:5: B:40:0x004c->B:48:?, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x002f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean h(java.lang.Throwable r13, boolean r14) {
        /*
            r12 = this;
            r0 = 60
            r1 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = fl.i.f44806d
            r9 = 1
            if (r14 == 0) goto L24
        Lc:
            long r5 = r3.get(r12)
            long r7 = r5 >> r0
            int r4 = (int) r7
            if (r4 != 0) goto L24
            long r7 = r5 & r1
            fl.q r4 = fl.k.f44819a
            long r10 = (long) r9
            long r10 = r10 << r0
            long r7 = r7 + r10
            r4 = r12
            boolean r5 = r3.compareAndSet(r4, r5, r7)
            if (r5 == 0) goto Lc
            goto L25
        L24:
            r4 = r12
        L25:
            Od.w r5 = fl.k.f44835s
        L27:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = fl.i.f44813k
            boolean r7 = r6.compareAndSet(r12, r5, r13)
            if (r7 == 0) goto L31
            r10 = r9
            goto L39
        L31:
            java.lang.Object r6 = r6.get(r12)
            if (r6 == r5) goto L27
            r13 = 0
            r10 = r13
        L39:
            r11 = 3
            if (r14 == 0) goto L4c
        L3c:
            long r5 = r3.get(r12)
            long r13 = r5 & r1
            long r7 = (long) r11
            long r7 = r7 << r0
            long r7 = r7 + r13
            boolean r13 = r3.compareAndSet(r4, r5, r7)
            if (r13 == 0) goto L3c
            goto L69
        L4c:
            long r5 = r3.get(r12)
            long r13 = r5 >> r0
            int r13 = (int) r13
            if (r13 == 0) goto L5e
            if (r13 == r9) goto L58
            goto L69
        L58:
            long r13 = r5 & r1
            long r7 = (long) r11
        L5b:
            long r7 = r7 << r0
            long r7 = r7 + r13
            goto L63
        L5e:
            long r13 = r5 & r1
            r7 = 2
            long r7 = (long) r7
            goto L5b
        L63:
            boolean r13 = r3.compareAndSet(r4, r5, r7)
            if (r13 == 0) goto L4c
        L69:
            r12.z()
            if (r10 == 0) goto L98
        L6e:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r13 = fl.i.f44814l
            java.lang.Object r14 = r13.get(r12)
            if (r14 != 0) goto L79
            Od.w r0 = fl.k.f44833q
            goto L7b
        L79:
            Od.w r0 = fl.k.f44834r
        L7b:
            boolean r1 = r13.compareAndSet(r12, r14, r0)
            if (r1 == 0) goto L91
            if (r14 != 0) goto L84
            goto L98
        L84:
            kotlin.jvm.internal.A.e(r9, r14)
            kotlin.jvm.functions.Function1 r14 = (kotlin.jvm.functions.Function1) r14
            java.lang.Throwable r13 = r12.m()
            r14.invoke(r13)
            return r10
        L91:
            java.lang.Object r1 = r13.get(r12)
            if (r1 == r14) goto L7b
            goto L6e
        L98:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: fl.i.h(java.lang.Throwable, boolean):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x008d, code lost:
    
        r1 = (fl.q) ((il.c) il.c.f47215b.get(r1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final fl.q i(long r13) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fl.i.i(long):fl.q");
    }

    @Override // fl.y
    public final c iterator() {
        return new c(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0060, code lost:
    
        r0 = Hf.c.s(r1, r0, null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j(long r10) {
        /*
            r9 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = fl.i.f44811i
            java.lang.Object r0 = r0.get(r9)
            fl.q r0 = (fl.q) r0
        L8:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = fl.i.f44807e
            long r3 = r1.get(r9)
            int r2 = r9.f44815a
            long r5 = (long) r2
            long r5 = r5 + r3
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = fl.i.f44808f
            long r7 = r2.get(r9)
            long r5 = java.lang.Math.max(r5, r7)
            int r2 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r2 >= 0) goto L21
            return
        L21:
            r5 = 1
            long r5 = r5 + r3
            r2 = r9
            boolean r1 = r1.compareAndSet(r2, r3, r5)
            if (r1 == 0) goto L8
            int r1 = fl.k.f44820b
            long r5 = (long) r1
            long r7 = r3 / r5
            long r5 = r3 % r5
            int r1 = (int) r5
            long r5 = r0.f47253c
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 == 0) goto L41
            fl.q r5 = r9.l(r7, r0)
            if (r5 != 0) goto L40
            goto L8
        L40:
            r0 = r5
        L41:
            r7 = 0
            r5 = r3
            r3 = r0
            r4 = r1
            java.lang.Object r0 = r2.J(r3, r4, r5, r7)
            Od.w r1 = fl.k.f44831o
            if (r0 != r1) goto L59
            long r0 = r9.u()
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 >= 0) goto L68
            r3.b()
            goto L68
        L59:
            r3.b()
            kotlin.jvm.functions.Function1 r1 = r2.f44816b
            if (r1 == 0) goto L68
            il.z r0 = Hf.c.t(r1, r0)
            if (r0 != 0) goto L67
            goto L68
        L67:
            throw r0
        L68:
            r0 = r3
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: fl.i.j(long):void");
    }

    public final void k() {
        Object a2;
        if (B()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f44812j;
        q qVar = (q) atomicReferenceFieldUpdater.get(this);
        loop0: while (true) {
            long andIncrement = f44808f.getAndIncrement(this);
            long j10 = andIncrement / k.f44820b;
            if (u() <= andIncrement) {
                if (qVar.f47253c < j10 && qVar.c() != null) {
                    C(j10, qVar);
                }
                v(this);
                return;
            }
            if (qVar.f47253c != j10) {
                j jVar = j.f44818a;
                while (true) {
                    a2 = AbstractC3773b.a(qVar, j10, jVar);
                    if (!il.h.c(a2)) {
                        il.s b7 = il.h.b(a2);
                        while (true) {
                            il.s sVar = (il.s) atomicReferenceFieldUpdater.get(this);
                            if (sVar.f47253c >= b7.f47253c) {
                                break;
                            }
                            if (!b7.j()) {
                                break;
                            }
                            if (AbstractC1704b.q(atomicReferenceFieldUpdater, this, sVar, b7)) {
                                if (sVar.f()) {
                                    sVar.e();
                                }
                            } else if (b7.f()) {
                                b7.e();
                            }
                        }
                    } else {
                        break;
                    }
                }
                q qVar2 = null;
                if (il.h.c(a2)) {
                    z();
                    C(j10, qVar);
                    v(this);
                } else {
                    q qVar3 = (q) il.h.b(a2);
                    long j11 = qVar3.f47253c;
                    if (j11 > j10) {
                        long j12 = j11 * k.f44820b;
                        if (f44808f.compareAndSet(this, 1 + andIncrement, j12)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = f44809g;
                            if ((atomicLongFieldUpdater.addAndGet(this, j12 - andIncrement) & 4611686018427387904L) != 0) {
                                while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
                                }
                            }
                        } else {
                            v(this);
                        }
                    } else {
                        qVar2 = qVar3;
                    }
                }
                if (qVar2 == null) {
                    continue;
                } else {
                    qVar = qVar2;
                }
            }
            int i10 = (int) (andIncrement % k.f44820b);
            Object l10 = qVar.l(i10);
            boolean z5 = l10 instanceof R0;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f44807e;
            if (!z5 || andIncrement < atomicLongFieldUpdater2.get(this) || !qVar.k(i10, l10, k.f44825g)) {
                while (true) {
                    Object l11 = qVar.l(i10);
                    if (!(l11 instanceof R0)) {
                        if (l11 != k.f44828j) {
                            if (l11 != null) {
                                if (l11 == k.f44822d || l11 == k.f44826h || l11 == k.f44827i || l11 == k.f44829k || l11 == k.f44830l) {
                                    break loop0;
                                }
                                if (l11 != k.f44824f) {
                                    throw new IllegalStateException(("Unexpected cell state: " + l11).toString());
                                }
                            } else if (qVar.k(i10, l11, k.f44823e)) {
                                break loop0;
                            }
                        } else {
                            break;
                        }
                    } else if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                        if (qVar.k(i10, l11, new C3319A((R0) l11))) {
                            break loop0;
                        }
                    } else if (qVar.k(i10, l11, k.f44825g)) {
                        if (I(l11, qVar, i10)) {
                            qVar.o(i10, k.f44822d);
                            break;
                        } else {
                            qVar.o(i10, k.f44828j);
                            qVar.i();
                        }
                    }
                }
            } else if (I(l10, qVar, i10)) {
                qVar.o(i10, k.f44822d);
                break;
            } else {
                qVar.o(i10, k.f44828j);
                qVar.i();
                v(this);
            }
        }
        v(this);
    }

    public final q l(long j10, q qVar) {
        Object a2;
        long j11;
        q qVar2 = k.f44819a;
        j jVar = j.f44818a;
        loop0: while (true) {
            a2 = AbstractC3773b.a(qVar, j10, jVar);
            if (!il.h.c(a2)) {
                il.s b7 = il.h.b(a2);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f44811i;
                    il.s sVar = (il.s) atomicReferenceFieldUpdater.get(this);
                    if (sVar.f47253c >= b7.f47253c) {
                        break loop0;
                    }
                    if (!b7.j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, sVar, b7)) {
                        if (atomicReferenceFieldUpdater.get(this) != sVar) {
                            if (b7.f()) {
                                b7.e();
                            }
                        }
                    }
                    if (sVar.f()) {
                        sVar.e();
                    }
                }
            } else {
                break;
            }
        }
        if (il.h.c(a2)) {
            z();
            if (qVar.f47253c * k.f44820b < u()) {
                qVar.b();
                return null;
            }
        } else {
            q qVar3 = (q) il.h.b(a2);
            long j12 = qVar3.f47253c;
            if (!B() && j10 <= f44808f.get(this) / k.f44820b) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f44812j;
                    il.s sVar2 = (il.s) atomicReferenceFieldUpdater2.get(this);
                    if (sVar2.f47253c >= j12 || !qVar3.j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, sVar2, qVar3)) {
                        if (atomicReferenceFieldUpdater2.get(this) != sVar2) {
                            if (qVar3.f()) {
                                qVar3.e();
                            }
                        }
                    }
                    if (sVar2.f()) {
                        sVar2.e();
                    }
                }
            }
            if (j12 <= j10) {
                return qVar3;
            }
            long j13 = j12 * k.f44820b;
            do {
                j11 = f44807e.get(this);
                if (j11 >= j13) {
                    break;
                }
            } while (!f44807e.compareAndSet(this, j11, j13));
            if (j12 * k.f44820b < u()) {
                qVar3.b();
            }
        }
        return null;
    }

    public final Throwable m() {
        return (Throwable) f44813k.get(this);
    }

    @Override // fl.z
    public Object n(Object obj) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f44806d;
        boolean z5 = false;
        long j10 = 1152921504606846975L;
        boolean z6 = x(atomicLongFieldUpdater.get(this), false) ? false : !f(r1 & 1152921504606846975L);
        o oVar = p.f44840b;
        if (z6) {
            return oVar;
        }
        com.google.gson.internal.n nVar = k.f44828j;
        q qVar = (q) f44810h.get(this);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j11 = andIncrement & j10;
            boolean x10 = x(andIncrement, z5);
            int i10 = k.f44820b;
            long j12 = i10;
            long j13 = j11 / j12;
            int i11 = (int) (j11 % j12);
            if (qVar.f47253c != j13) {
                q a2 = a(this, j13, qVar);
                if (a2 != null) {
                    qVar = a2;
                } else {
                    if (x10) {
                        return new n(p());
                    }
                    z5 = false;
                    j10 = 1152921504606846975L;
                }
            }
            int d7 = d(this, qVar, i11, obj, j11, nVar, x10);
            if (d7 == 0) {
                qVar.b();
                return Unit.INSTANCE;
            }
            if (d7 == 1) {
                return Unit.INSTANCE;
            }
            if (d7 == 2) {
                if (x10) {
                    qVar.i();
                    return new n(p());
                }
                R0 r02 = nVar instanceof R0 ? (R0) nVar : null;
                if (r02 != null) {
                    r02.b(qVar, i11 + i10);
                }
                qVar.i();
                return oVar;
            }
            if (d7 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (d7 == 4) {
                if (j11 < f44807e.get(this)) {
                    qVar.b();
                }
                return new n(p());
            }
            if (d7 == 5) {
                qVar.b();
            }
            z5 = false;
            j10 = 1152921504606846975L;
        }
    }

    public final Throwable o() {
        Throwable m = m();
        return m == null ? new r() : m;
    }

    public final Throwable p() {
        Throwable m = m();
        return m == null ? new s("Channel was closed") : m;
    }

    @Override // fl.y
    public final J q() {
        kotlin.jvm.internal.A.e(3, e.f44798a);
        kotlin.jvm.internal.A.e(3, f.f44799a);
        return new J(this, this.f44817c);
    }

    @Override // fl.y
    public final Object r() {
        q qVar;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f44807e;
        long j10 = atomicLongFieldUpdater.get(this);
        long j11 = f44806d.get(this);
        if (x(j11, true)) {
            return new n(m());
        }
        long j12 = j11 & 1152921504606846975L;
        o oVar = p.f44840b;
        if (j10 >= j12) {
            return oVar;
        }
        Object obj = k.f44829k;
        q qVar2 = (q) f44811i.get(this);
        while (!y()) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j13 = k.f44820b;
            long j14 = andIncrement / j13;
            int i10 = (int) (andIncrement % j13);
            if (qVar2.f47253c != j14) {
                q l10 = l(j14, qVar2);
                if (l10 == null) {
                    continue;
                } else {
                    qVar = l10;
                }
            } else {
                qVar = qVar2;
            }
            Object J10 = J(qVar, i10, andIncrement, obj);
            q qVar3 = qVar;
            if (J10 == k.m) {
                R0 r02 = obj instanceof R0 ? (R0) obj : null;
                if (r02 != null) {
                    r02.b(qVar3, i10);
                }
                L(andIncrement);
                qVar3.i();
                return oVar;
            }
            if (J10 != k.f44831o) {
                if (J10 == k.n) {
                    throw new IllegalStateException("unexpected");
                }
                qVar3.b();
                return J10;
            }
            if (andIncrement < u()) {
                qVar3.b();
            }
            qVar2 = qVar3;
        }
        return new n(m());
    }

    @Override // fl.y
    public final Object s(Continuation continuation) {
        q qVar;
        Throwable th2;
        q qVar2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f44811i;
        q qVar3 = (q) atomicReferenceFieldUpdater.get(this);
        while (!y()) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f44807e;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j10 = k.f44820b;
            long j11 = andIncrement / j10;
            int i10 = (int) (andIncrement % j10);
            if (qVar3.f47253c != j11) {
                q l10 = l(j11, qVar3);
                if (l10 == null) {
                    continue;
                } else {
                    qVar = l10;
                }
            } else {
                qVar = qVar3;
            }
            Object J10 = J(qVar, i10, andIncrement, null);
            Od.w wVar = k.m;
            if (J10 == wVar) {
                throw new IllegalStateException("unexpected");
            }
            Od.w wVar2 = k.f44831o;
            if (J10 == wVar2) {
                if (andIncrement < u()) {
                    qVar.b();
                }
                qVar3 = qVar;
            } else {
                if (J10 != k.n) {
                    qVar.b();
                    return J10;
                }
                C3056n r5 = dl.J.r(Bj.g.intercepted(continuation));
                i iVar = this;
                try {
                    Object J11 = iVar.J(qVar, i10, andIncrement, r5);
                    if (J11 == wVar) {
                        r5.b(qVar, i10);
                    } else {
                        Function1 function1 = iVar.f44816b;
                        if (J11 == wVar2) {
                            if (andIncrement < u()) {
                                qVar.b();
                            }
                            q qVar4 = (q) atomicReferenceFieldUpdater.get(this);
                            while (true) {
                                if (y()) {
                                    Result.Companion companion = Result.INSTANCE;
                                    r5.resumeWith(Result.m66constructorimpl(ResultKt.createFailure(o())));
                                    break;
                                }
                                C3056n c3056n = r5;
                                try {
                                    long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                    long j12 = k.f44820b;
                                    long j13 = andIncrement2 / j12;
                                    int i11 = (int) (andIncrement2 % j12);
                                    if (qVar4.f47253c != j13) {
                                        try {
                                            q l11 = l(j13, qVar4);
                                            if (l11 == null) {
                                                r5 = c3056n;
                                            } else {
                                                qVar2 = l11;
                                            }
                                        } catch (Throwable th3) {
                                            th2 = th3;
                                            r5 = c3056n;
                                            r5.A();
                                            throw th2;
                                        }
                                    } else {
                                        qVar2 = qVar4;
                                    }
                                    Object J12 = iVar.J(qVar2, i11, andIncrement2, c3056n);
                                    q qVar5 = qVar2;
                                    r5 = c3056n;
                                    if (J12 == k.m) {
                                        r5.b(qVar5, i11);
                                        break;
                                    }
                                    if (J12 == k.f44831o) {
                                        if (andIncrement2 < u()) {
                                            qVar5.b();
                                        }
                                        iVar = this;
                                        qVar4 = qVar5;
                                    } else {
                                        if (J12 == k.n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        qVar5.b();
                                        r5.j(J12, function1 != null ? e() : null);
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    r5 = c3056n;
                                    th2 = th;
                                    r5.A();
                                    throw th2;
                                }
                            }
                        } else {
                            qVar.b();
                            r5.j(J11, function1 != null ? e() : null);
                        }
                    }
                    Object r6 = r5.r();
                    if (r6 == Bj.h.getCOROUTINE_SUSPENDED()) {
                        A2.k.Q(continuation);
                    }
                    return r6;
                } catch (Throwable th5) {
                    th = th5;
                }
            }
        }
        Throwable o3 = o();
        int i12 = il.t.f47254a;
        throw o3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x00c4, code lost:
    
        c(r1, r4, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x01ae, code lost:
    
        return kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Removed duplicated region for block: B:76:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0190 A[RETURN] */
    @Override // fl.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object t(java.lang.Object r23, kotlin.coroutines.Continuation r24) {
        /*
            Method dump skipped, instructions count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fl.i.t(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x01b9, code lost:
    
        r16 = r7;
        r3 = (fl.q) r3.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01c2, code lost:
    
        if (r3 != null) goto L92;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fl.i.toString():java.lang.String");
    }

    public final long u() {
        return f44806d.get(this) & 1152921504606846975L;
    }

    @Override // fl.y
    public final Object w(hl.q qVar) {
        return E(this, qVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00cf, code lost:
    
        r9 = r9 - 1;
        r7 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0063, code lost:
    
        r16 = r7;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean x(long r19, boolean r21) {
        /*
            Method dump skipped, instructions count: 439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fl.i.x(long, boolean):boolean");
    }

    public final boolean y() {
        return x(f44806d.get(this), true);
    }

    public final boolean z() {
        return x(f44806d.get(this), false);
    }
}
