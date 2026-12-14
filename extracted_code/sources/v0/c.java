package v0;

import D.I;
import P2.u;
import Rd.A0;
import T0.R0;
import a1.C1111k;
import a1.C1117q;
import a1.C1118r;
import a1.t;
import a1.v;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.InterfaceC1349x;
import d1.C2836g;
import fl.i;
import io.sentry.android.core.D0;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;
import y.AbstractC5271n;
import y.AbstractC5272o;
import y.C5252J;
import y.z;

/* loaded from: classes3.dex */
public final class c implements DefaultLifecycleObserver, View.OnAttachStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final AndroidComposeView f56555a;

    /* renamed from: b, reason: collision with root package name */
    public final I f56556b;

    /* renamed from: c, reason: collision with root package name */
    public W0.a f56557c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f56558d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final long f56559e = 100;

    /* renamed from: f, reason: collision with root package name */
    public a f56560f = a.f56549a;

    /* renamed from: g, reason: collision with root package name */
    public boolean f56561g = true;

    /* renamed from: h, reason: collision with root package name */
    public final i f56562h = A0.a(1, null, null, 6);

    /* renamed from: i, reason: collision with root package name */
    public final Handler f56563i = new Handler(Looper.getMainLooper());

    /* renamed from: j, reason: collision with root package name */
    public z f56564j;

    /* renamed from: k, reason: collision with root package name */
    public long f56565k;

    /* renamed from: l, reason: collision with root package name */
    public final z f56566l;
    public R0 m;
    public boolean n;

    /* renamed from: o, reason: collision with root package name */
    public final D0 f56567o;

    public c(AndroidComposeView androidComposeView, I i10) {
        this.f56555a = androidComposeView;
        this.f56556b = i10;
        z zVar = AbstractC5272o.f57939a;
        Intrinsics.b(zVar, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f56564j = zVar;
        this.f56566l = new z();
        C1117q a2 = androidComposeView.getSemanticsOwner().a();
        Intrinsics.b(zVar, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.m = new R0(a2, zVar);
        this.f56567o = new D0(12, this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0051, code lost:
    
        if (r8 != r1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007f, code lost:
    
        if (dl.J.l(r7.f56559e, r0) == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0081, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x007f -> B:11:0x0049). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(Cj.c r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof v0.b
            if (r0 == 0) goto L13
            r0 = r8
            v0.b r0 = (v0.b) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            v0.b r0 = new v0.b
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f56553k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            fl.c r2 = r0.f56552j
            kotlin.ResultKt.a(r8)
            goto L49
        L2e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L36:
            fl.c r2 = r0.f56552j
            kotlin.ResultKt.a(r8)
            goto L54
        L3c:
            kotlin.ResultKt.a(r8)
            fl.i r8 = r7.f56562h
            r8.getClass()
            fl.c r2 = new fl.c
            r2.<init>(r8)
        L49:
            r0.f56552j = r2
            r0.m = r4
            java.lang.Object r8 = r2.c(r0)
            if (r8 != r1) goto L54
            goto L81
        L54:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L82
            r2.d()
            boolean r8 = r7.f()
            if (r8 == 0) goto L68
            r7.g()
        L68:
            boolean r8 = r7.n
            if (r8 != 0) goto L75
            r7.n = r4
            android.os.Handler r8 = r7.f56563i
            io.sentry.android.core.D0 r5 = r7.f56567o
            r8.post(r5)
        L75:
            r0.f56552j = r2
            r0.m = r3
            long r5 = r7.f56559e
            java.lang.Object r8 = dl.J.l(r5, r0)
            if (r8 != r1) goto L49
        L81:
            return r1
        L82:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.c.b(Cj.c):java.lang.Object");
    }

    public final void c(AbstractC5271n abstractC5271n) {
        int[] iArr;
        long[] jArr;
        int[] iArr2;
        long[] jArr2;
        long j10;
        char c2;
        long j11;
        int i10;
        long[] jArr3;
        long[] jArr4;
        long j12;
        long j13;
        AbstractC5271n abstractC5271n2 = abstractC5271n;
        int[] iArr3 = abstractC5271n2.f57935b;
        long[] jArr5 = abstractC5271n2.f57934a;
        int length = jArr5.length - 2;
        if (length < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            long j14 = jArr5[i11];
            char c4 = 7;
            long j15 = -9187201950435737472L;
            if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8;
                int i13 = 8 - ((~(i11 - length)) >>> 31);
                int i14 = 0;
                while (i14 < i13) {
                    if ((j14 & 255) < 128) {
                        int i15 = iArr3[(i11 << 3) + i14];
                        c2 = c4;
                        R0 r02 = (R0) this.f56566l.b(i15);
                        C1118r c1118r = (C1118r) abstractC5271n2.b(i15);
                        C1117q c1117q = c1118r != null ? c1118r.f19673a : null;
                        if (c1117q == null) {
                            throw AbstractC4307q.j("no value for specified key");
                        }
                        j11 = j15;
                        int i16 = c1117q.f19672g;
                        C1111k c1111k = c1117q.f19669d;
                        if (r02 == null) {
                            C5252J c5252j = c1111k.f19655a;
                            Object[] objArr = c5252j.f57871b;
                            long[] jArr6 = c5252j.f57870a;
                            int length2 = jArr6.length - 2;
                            iArr2 = iArr3;
                            if (length2 >= 0) {
                                int i17 = i12;
                                int i18 = 0;
                                while (true) {
                                    long j16 = jArr6[i18];
                                    j10 = j14;
                                    if ((((~j16) << c2) & j16 & j11) != j11) {
                                        int i19 = 8 - ((~(i18 - length2)) >>> 31);
                                        for (int i20 = 0; i20 < i19; i20++) {
                                            if ((j16 & 255) < 128) {
                                                j13 = j16;
                                                a1.z zVar = (a1.z) objArr[(i18 << 3) + i20];
                                                a1.z zVar2 = v.f19712a;
                                                a1.z zVar3 = v.f19697A;
                                                if (Intrinsics.areEqual(zVar, zVar3)) {
                                                    List list = (List) t.d(c1111k, zVar3);
                                                    i(i16, String.valueOf(list != null ? (C2836g) CollectionsKt.L(list) : null));
                                                }
                                            } else {
                                                j13 = j16;
                                            }
                                            j16 = j13 >> i17;
                                        }
                                        if (i19 != i17) {
                                            break;
                                        }
                                    }
                                    if (i18 == length2) {
                                        break;
                                    }
                                    i18++;
                                    j14 = j10;
                                    i17 = 8;
                                }
                            } else {
                                j10 = j14;
                            }
                        } else {
                            iArr2 = iArr3;
                            j10 = j14;
                            C5252J c5252j2 = c1111k.f19655a;
                            Object[] objArr2 = c5252j2.f57871b;
                            long[] jArr7 = c5252j2.f57870a;
                            int length3 = jArr7.length - 2;
                            if (length3 >= 0) {
                                Object[] objArr3 = objArr2;
                                jArr2 = jArr5;
                                int i21 = 0;
                                while (true) {
                                    long j17 = jArr7[i21];
                                    Object[] objArr4 = objArr3;
                                    i10 = i14;
                                    if ((((~j17) << c2) & j17 & j11) != j11) {
                                        int i22 = 8 - ((~(i21 - length3)) >>> 31);
                                        int i23 = 0;
                                        while (i23 < i22) {
                                            if ((j17 & 255) < 128) {
                                                jArr4 = jArr7;
                                                a1.z zVar4 = (a1.z) objArr4[(i21 << 3) + i23];
                                                a1.z zVar5 = v.f19712a;
                                                j12 = j17;
                                                a1.z zVar6 = v.f19697A;
                                                if (Intrinsics.areEqual(zVar4, zVar6)) {
                                                    List list2 = (List) t.d(r02.f15311a, zVar6);
                                                    C2836g c2836g = list2 != null ? (C2836g) CollectionsKt.L(list2) : null;
                                                    List list3 = (List) t.d(c1111k, zVar6);
                                                    C2836g c2836g2 = list3 != null ? (C2836g) CollectionsKt.L(list3) : null;
                                                    if (!Intrinsics.areEqual(c2836g, c2836g2)) {
                                                        i(i16, String.valueOf(c2836g2));
                                                    }
                                                }
                                            } else {
                                                jArr4 = jArr7;
                                                j12 = j17;
                                            }
                                            j17 = j12 >> 8;
                                            i23++;
                                            jArr7 = jArr4;
                                        }
                                        jArr3 = jArr7;
                                        if (i22 != 8) {
                                            break;
                                        }
                                    } else {
                                        jArr3 = jArr7;
                                    }
                                    if (i21 == length3) {
                                        break;
                                    }
                                    i21++;
                                    i14 = i10;
                                    objArr3 = objArr4;
                                    jArr7 = jArr3;
                                }
                                j14 = j10 >> 8;
                                i14 = i10 + 1;
                                jArr5 = jArr2;
                                c4 = c2;
                                j15 = j11;
                                iArr3 = iArr2;
                                i12 = 8;
                                abstractC5271n2 = abstractC5271n;
                            }
                        }
                        jArr2 = jArr5;
                    } else {
                        iArr2 = iArr3;
                        jArr2 = jArr5;
                        j10 = j14;
                        c2 = c4;
                        j11 = j15;
                    }
                    i10 = i14;
                    j14 = j10 >> 8;
                    i14 = i10 + 1;
                    jArr5 = jArr2;
                    c4 = c2;
                    j15 = j11;
                    iArr3 = iArr2;
                    i12 = 8;
                    abstractC5271n2 = abstractC5271n;
                }
                iArr = iArr3;
                int i24 = i12;
                jArr = jArr5;
                if (i13 != i24) {
                    return;
                }
            } else {
                iArr = iArr3;
                jArr = jArr5;
            }
            if (i11 == length) {
                return;
            }
            i11++;
            abstractC5271n2 = abstractC5271n;
            jArr5 = jArr;
            iArr3 = iArr;
        }
    }

    public final void d(C1117q c1117q, Function2 function2) {
        c1117q.getClass();
        List j10 = C1117q.j(4, c1117q);
        int size = j10.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = j10.get(i11);
            if (e().a(((C1117q) obj).f19672g)) {
                function2.invoke(Integer.valueOf(i10), obj);
                i10++;
            }
        }
    }

    public final AbstractC5271n e() {
        if (this.f56561g) {
            this.f56561g = false;
            this.f56564j = t.b(this.f56555a.getSemanticsOwner());
            this.f56565k = System.currentTimeMillis();
        }
        return this.f56564j;
    }

    public final boolean f() {
        return this.f56557c != null;
    }

    public final void g() {
        W0.a aVar = this.f56557c;
        if (aVar != null && Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList = this.f56558d;
            if (arrayList.isEmpty()) {
                return;
            }
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                d dVar = (d) arrayList.get(i10);
                int ordinal = dVar.f56570c.ordinal();
                if (ordinal == 0) {
                    u uVar = dVar.f56571d;
                    if (uVar != null) {
                        aVar.d((ViewStructure) uVar.f12196b);
                    }
                } else {
                    if (ordinal != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    AutofillId b7 = aVar.b(dVar.f56568a);
                    if (b7 != null) {
                        aVar.e(b7);
                    }
                }
            }
            aVar.a();
            arrayList.clear();
        }
    }

    public final void h(C1117q c1117q, R0 r02) {
        d(c1117q, new Ck.b(12, r02, this));
        List j10 = C1117q.j(4, c1117q);
        int size = j10.size();
        for (int i10 = 0; i10 < size; i10++) {
            C1117q c1117q2 = (C1117q) j10.get(i10);
            AbstractC5271n e10 = e();
            int i11 = c1117q2.f19672g;
            if (e10.a(i11)) {
                z zVar = this.f56566l;
                if (zVar.a(i11)) {
                    Object b7 = zVar.b(i11);
                    if (b7 == null) {
                        throw AbstractC4307q.j("node not present in pruned tree before this change");
                    }
                    h(c1117q2, (R0) b7);
                } else {
                    continue;
                }
            }
        }
    }

    public final void i(int i10, String str) {
        W0.a aVar;
        if (Build.VERSION.SDK_INT >= 29 && (aVar = this.f56557c) != null) {
            AutofillId b7 = aVar.b(i10);
            if (b7 == null) {
                throw AbstractC4307q.j("Invalid content capture ID");
            }
            aVar.f(b7, str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0172  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j(int r14, a1.C1117q r15) {
        /*
            Method dump skipped, instructions count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.c.j(int, a1.q):void");
    }

    public final void k(C1117q c1117q) {
        if (f()) {
            this.f56558d.add(new d(c1117q.f19672g, this.f56565k, e.f56573b, null));
            List j10 = C1117q.j(4, c1117q);
            int size = j10.size();
            for (int i10 = 0; i10 < size; i10++) {
                k((C1117q) j10.get(i10));
            }
        }
    }

    public final void l() {
        z zVar = this.f56566l;
        zVar.c();
        AbstractC5271n e10 = e();
        int[] iArr = e10.f57935b;
        Object[] objArr = e10.f57936c;
        long[] jArr = e10.f57934a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            int i13 = (i10 << 3) + i12;
                            zVar.h(iArr[i13], new R0(((C1118r) objArr[i13]).f19673a, e()));
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                }
                if (i10 == length) {
                    break;
                } else {
                    i10++;
                }
            }
        }
        this.m = new R0(this.f56555a.getSemanticsOwner().a(), e());
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(InterfaceC1349x interfaceC1349x) {
        this.f56557c = (W0.a) this.f56556b.invoke();
        j(-1, this.f56555a.getSemanticsOwner().a());
        g();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(InterfaceC1349x interfaceC1349x) {
        k(this.f56555a.getSemanticsOwner().a());
        g();
        this.f56557c = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f56563i.removeCallbacks(this.f56567o);
        this.f56557c = null;
    }
}
