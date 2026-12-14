package r0;

import h0.AbstractC3491j0;
import h0.AbstractC3508t;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import mi.C4321x0;
import oi.C4528d;

/* loaded from: classes3.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final Function1 f54483a;

    /* renamed from: c, reason: collision with root package name */
    public boolean f54485c;

    /* renamed from: h, reason: collision with root package name */
    public C4321x0 f54490h;

    /* renamed from: i, reason: collision with root package name */
    public s f54491i;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReference f54484b = new AtomicReference(null);

    /* renamed from: d, reason: collision with root package name */
    public final m7.e f54486d = new m7.e(6, this);

    /* renamed from: e, reason: collision with root package name */
    public final C4528d f54487e = new C4528d(2, this);

    /* renamed from: f, reason: collision with root package name */
    public final j0.e f54488f = new j0.e(new s[16]);

    /* renamed from: g, reason: collision with root package name */
    public final Object f54489g = new Object();

    /* renamed from: j, reason: collision with root package name */
    public long f54492j = -1;

    public t(Function1 function1) {
        this.f54483a = function1;
    }

    public final void a() {
        synchronized (this.f54489g) {
            try {
                j0.e eVar = this.f54488f;
                Object[] objArr = eVar.f49735a;
                int i10 = eVar.f49737c;
                for (int i11 = 0; i11 < i10; i11++) {
                    s sVar = (s) objArr[i11];
                    sVar.f54475e.a();
                    sVar.f54476f.a();
                    sVar.f54481k.a();
                    sVar.f54482l.clear();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0082 A[Catch: all -> 0x0090, TryCatch #0 {all -> 0x0090, blocks: (B:4:0x0007, B:6:0x000f, B:9:0x007a, B:11:0x0082, B:13:0x0092, B:15:0x0087, B:18:0x0022, B:21:0x002e, B:23:0x0043, B:25:0x0051, B:27:0x005b, B:29:0x0066, B:36:0x0073, B:39:0x0098), top: B:3:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(java.lang.Object r23) {
        /*
            r22 = this;
            r1 = r22
            r0 = r23
            java.lang.Object r2 = r1.f54489g
            monitor-enter(r2)
            j0.e r3 = r1.f54488f     // Catch: java.lang.Throwable -> L90
            int r4 = r3.f49737c     // Catch: java.lang.Throwable -> L90
            r6 = 0
            r7 = 0
        Ld:
            if (r6 >= r4) goto L98
            java.lang.Object[] r8 = r3.f49735a     // Catch: java.lang.Throwable -> L90
            r8 = r8[r6]     // Catch: java.lang.Throwable -> L90
            r0.s r8 = (r0.s) r8     // Catch: java.lang.Throwable -> L90
            y.J r9 = r8.f54476f     // Catch: java.lang.Throwable -> L90
            java.lang.Object r9 = r9.k(r0)     // Catch: java.lang.Throwable -> L90
            y.E r9 = (y.C5247E) r9     // Catch: java.lang.Throwable -> L90
            if (r9 != 0) goto L22
        L1f:
            r16 = r6
            goto L7a
        L22:
            java.lang.Object[] r10 = r9.f57848b     // Catch: java.lang.Throwable -> L90
            int[] r11 = r9.f57849c     // Catch: java.lang.Throwable -> L90
            long[] r9 = r9.f57847a     // Catch: java.lang.Throwable -> L90
            int r12 = r9.length     // Catch: java.lang.Throwable -> L90
            int r12 = r12 + (-2)
            if (r12 < 0) goto L1f
            r13 = 0
        L2e:
            r14 = r9[r13]     // Catch: java.lang.Throwable -> L90
            r16 = r6
            long r5 = ~r14     // Catch: java.lang.Throwable -> L90
            r17 = 7
            long r5 = r5 << r17
            long r5 = r5 & r14
            r17 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r5 = r5 & r17
            int r5 = (r5 > r17 ? 1 : (r5 == r17 ? 0 : -1))
            if (r5 == 0) goto L71
            int r5 = r13 - r12
            int r5 = ~r5     // Catch: java.lang.Throwable -> L90
            int r5 = r5 >>> 31
            r6 = 8
            int r5 = 8 - r5
            r17 = r6
            r6 = 0
        L4f:
            if (r6 >= r5) goto L6d
            r18 = 255(0xff, double:1.26E-321)
            long r18 = r14 & r18
            r20 = 128(0x80, double:6.32E-322)
            int r18 = (r18 > r20 ? 1 : (r18 == r20 ? 0 : -1))
            if (r18 >= 0) goto L66
            int r18 = r13 << 3
            int r18 = r18 + r6
            r1 = r10[r18]     // Catch: java.lang.Throwable -> L90
            r18 = r11[r18]     // Catch: java.lang.Throwable -> L90
            r8.d(r0, r1)     // Catch: java.lang.Throwable -> L90
        L66:
            long r14 = r14 >> r17
            int r6 = r6 + 1
            r1 = r22
            goto L4f
        L6d:
            r1 = r17
            if (r5 != r1) goto L7a
        L71:
            if (r13 == r12) goto L7a
            int r13 = r13 + 1
            r1 = r22
            r6 = r16
            goto L2e
        L7a:
            y.J r1 = r8.f54476f     // Catch: java.lang.Throwable -> L90
            boolean r1 = r1.j()     // Catch: java.lang.Throwable -> L90
            if (r1 != 0) goto L85
            int r7 = r7 + 1
            goto L92
        L85:
            if (r7 <= 0) goto L92
            java.lang.Object[] r1 = r3.f49735a     // Catch: java.lang.Throwable -> L90
            int r6 = r16 - r7
            r5 = r1[r16]     // Catch: java.lang.Throwable -> L90
            r1[r6] = r5     // Catch: java.lang.Throwable -> L90
            goto L92
        L90:
            r0 = move-exception
            goto La6
        L92:
            int r6 = r16 + 1
            r1 = r22
            goto Ld
        L98:
            java.lang.Object[] r0 = r3.f49735a     // Catch: java.lang.Throwable -> L90
            int r1 = r4 - r7
            r5 = 0
            java.util.Arrays.fill(r0, r1, r4, r5)     // Catch: java.lang.Throwable -> L90
            r3.f49737c = r1     // Catch: java.lang.Throwable -> L90
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L90
            monitor-exit(r2)
            return
        La6:
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: r0.t.b(java.lang.Object):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean c() {
        boolean z5;
        Set set;
        Set set2;
        synchronized (this.f54489g) {
            z5 = this.f54485c;
        }
        if (z5) {
            return false;
        }
        boolean z6 = false;
        while (true) {
            AtomicReference atomicReference = this.f54484b;
            while (true) {
                Object obj = atomicReference.get();
                set = null;
                List list = null;
                List list2 = null;
                if (obj == null) {
                    break;
                }
                if (obj instanceof Set) {
                    set2 = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        AbstractC3508t.d("Unexpected notification");
                        throw new KotlinNothingValueException();
                    }
                    List list3 = (List) obj;
                    Set set3 = (Set) list3.get(0);
                    if (list3.size() == 2) {
                        list2 = list3.get(1);
                    } else if (list3.size() > 2) {
                        list2 = list3.subList(1, list3.size());
                    }
                    set2 = set3;
                    list = list2;
                }
                while (!atomicReference.compareAndSet(obj, list)) {
                    if (atomicReference.get() != obj) {
                        break;
                    }
                }
                set = set2;
                break;
            }
            if (set == null) {
                return z6;
            }
            synchronized (this.f54489g) {
                try {
                    j0.e eVar = this.f54488f;
                    Object[] objArr = eVar.f49735a;
                    int i10 = eVar.f49737c;
                    for (int i11 = 0; i11 < i10; i11++) {
                        if (!((s) objArr[i11]).b(set) && !z6) {
                            z6 = false;
                        }
                        z6 = true;
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void d(Object obj, Function1 function1, Function0 function0) {
        Object obj2;
        s sVar;
        synchronized (this.f54489g) {
            j0.e eVar = this.f54488f;
            Object[] objArr = eVar.f49735a;
            int i10 = eVar.f49737c;
            int i11 = 0;
            while (true) {
                if (i11 >= i10) {
                    obj2 = null;
                    break;
                }
                obj2 = objArr[i11];
                if (((s) obj2).f54471a == function1) {
                    break;
                } else {
                    i11++;
                }
            }
            sVar = (s) obj2;
            if (sVar == null) {
                Intrinsics.b(function1, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>");
                kotlin.jvm.internal.A.e(1, function1);
                sVar = new s(function1);
                eVar.b(sVar);
            }
        }
        s sVar2 = this.f54491i;
        long j10 = this.f54492j;
        if (j10 != -1 && j10 != p0.h.b()) {
            StringBuilder n = j0.f.n("Detected multithreaded access to SnapshotStateObserver: previousThreadId=", j10, "), currentThread={id=");
            n.append(p0.h.b());
            n.append(", name=");
            n.append(Thread.currentThread().getName());
            n.append("}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
            AbstractC3491j0.a(n.toString());
        }
        try {
            this.f54491i = sVar;
            this.f54492j = p0.h.b();
            sVar.a(obj, this.f54487e, function0);
        } finally {
            this.f54491i = sVar2;
            this.f54492j = j10;
        }
    }

    public final void e() {
        m7.e eVar = this.f54486d;
        n.f(n.f54458a);
        synchronized (n.f54460c) {
            n.f54465h = CollectionsKt.plus(n.f54465h, eVar);
            Unit unit = Unit.INSTANCE;
        }
        this.f54490h = new C4321x0(9, eVar);
    }
}
