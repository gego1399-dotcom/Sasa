package r0;

import h0.AbstractC3491j0;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import mi.K0;
import y.C5253K;
import y.T;

/* renamed from: r0.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public class C4677b extends AbstractC4681f {
    public static final int[] n = new int[0];

    /* renamed from: e, reason: collision with root package name */
    public final Function1 f54429e;

    /* renamed from: f, reason: collision with root package name */
    public final Function1 f54430f;

    /* renamed from: g, reason: collision with root package name */
    public int f54431g;

    /* renamed from: h, reason: collision with root package name */
    public C5253K f54432h;

    /* renamed from: i, reason: collision with root package name */
    public ArrayList f54433i;

    /* renamed from: j, reason: collision with root package name */
    public l f54434j;

    /* renamed from: k, reason: collision with root package name */
    public int[] f54435k;

    /* renamed from: l, reason: collision with root package name */
    public int f54436l;
    public boolean m;

    public C4677b(long j10, l lVar, Function1 function1, Function1 function12) {
        super(j10, lVar);
        this.f54429e = function1;
        this.f54430f = function12;
        this.f54434j = l.f54453e;
        this.f54435k = n;
        this.f54436l = 1;
    }

    public final void A(long j10) {
        synchronized (n.f54460c) {
            this.f54434j = this.f54434j.t(j10);
            Unit unit = Unit.INSTANCE;
        }
    }

    public void B(C5253K c5253k) {
        this.f54432h = c5253k;
    }

    public C4677b C(Function1 function1, Function1 function12) {
        if (this.f54445c) {
            AbstractC3491j0.a("Cannot use a disposed snapshot");
        }
        if (this.m && this.f54446d < 0) {
            AbstractC3491j0.b("Unsupported operation on a disposed or applied snapshot");
        }
        A(g());
        Object obj = n.f54460c;
        synchronized (obj) {
            try {
                long j10 = n.f54462e;
                long j11 = 1;
                n.f54462e = j10 + j11;
                n.f54461d = n.f54461d.t(j10);
                l d7 = d();
                r(d7.t(j10));
                try {
                    C4678c c4678c = new C4678c(j10, n.e(d7, g() + j11, j10), n.l(function1, e(), true), n.b(function12, i()), this);
                    if (this.m || this.f54445c) {
                        return c4678c;
                    }
                    long g8 = g();
                    synchronized (obj) {
                        long j12 = n.f54462e;
                        n.f54462e = j12 + j11;
                        s(j12);
                        n.f54461d = n.f54461d.t(g());
                        Unit unit = Unit.INSTANCE;
                    }
                    r(n.e(d(), g8 + j11, g()));
                    return c4678c;
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    @Override // r0.AbstractC4681f
    public final void b() {
        n.f54461d = n.f54461d.n(g()).f(this.f54434j);
    }

    @Override // r0.AbstractC4681f
    public void c() {
        if (this.f54445c) {
            return;
        }
        super.c();
        l();
    }

    @Override // r0.AbstractC4681f
    public boolean f() {
        return false;
    }

    @Override // r0.AbstractC4681f
    public int h() {
        return this.f54431g;
    }

    @Override // r0.AbstractC4681f
    public Function1 i() {
        return this.f54430f;
    }

    @Override // r0.AbstractC4681f
    public void k() {
        this.f54436l++;
    }

    @Override // r0.AbstractC4681f
    public void l() {
        if (this.f54436l <= 0) {
            AbstractC3491j0.a("no pending nested snapshots");
        }
        int i10 = this.f54436l - 1;
        this.f54436l = i10;
        if (i10 != 0 || this.m) {
            return;
        }
        C5253K x10 = x();
        if (x10 != null) {
            if (this.m) {
                AbstractC3491j0.b("Unsupported operation on a snapshot that has been applied");
            }
            B(null);
            long g8 = g();
            Object[] objArr = x10.f57877b;
            long[] jArr = x10.f57876a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i11 = 0;
                while (true) {
                    long j10 = jArr[i11];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i12 = 8 - ((~(i11 - length)) >>> 31);
                        for (int i13 = 0; i13 < i12; i13++) {
                            if ((255 & j10) < 128) {
                                for (x n3 = ((v) objArr[(i11 << 3) + i13]).n(); n3 != null; n3 = n3.f54498b) {
                                    long j11 = n3.f54497a;
                                    if (j11 == g8 || CollectionsKt.D(this.f54434j, Long.valueOf(j11))) {
                                        K0 k02 = n.f54458a;
                                        n3.f54497a = 0L;
                                    }
                                }
                            }
                            j10 >>= 8;
                        }
                        if (i12 != 8) {
                            break;
                        }
                    }
                    if (i11 == length) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
        }
        a();
    }

    @Override // r0.AbstractC4681f
    public void m() {
        if (this.m || this.f54445c) {
            return;
        }
        v();
    }

    @Override // r0.AbstractC4681f
    public void n(v vVar) {
        C5253K x10 = x();
        if (x10 == null) {
            C5253K c5253k = T.f57899a;
            x10 = new C5253K();
            B(x10);
        }
        x10.a(vVar);
    }

    @Override // r0.AbstractC4681f
    public final void p() {
        int length = this.f54435k.length;
        for (int i10 = 0; i10 < length; i10++) {
            n.u(this.f54435k[i10]);
        }
        o();
    }

    @Override // r0.AbstractC4681f
    public void t(int i10) {
        this.f54431g = i10;
    }

    @Override // r0.AbstractC4681f
    public AbstractC4681f u(Function1 function1) {
        if (this.f54445c) {
            AbstractC3491j0.a("Cannot use a disposed snapshot");
        }
        if (this.m && this.f54446d < 0) {
            AbstractC3491j0.b("Unsupported operation on a disposed or applied snapshot");
        }
        long g8 = g();
        A(g());
        Object obj = n.f54460c;
        synchronized (obj) {
            try {
                long j10 = n.f54462e;
                long j11 = 1;
                n.f54462e = j10 + j11;
                n.f54461d = n.f54461d.t(j10);
                try {
                    C4679d c4679d = new C4679d(j10, n.e(d(), g8 + j11, j10), n.l(function1, e(), true), this);
                    if (this.m || this.f54445c) {
                        return c4679d;
                    }
                    long g9 = g();
                    synchronized (obj) {
                        long j12 = n.f54462e;
                        n.f54462e = j12 + j11;
                        s(j12);
                        n.f54461d = n.f54461d.t(g());
                        Unit unit = Unit.INSTANCE;
                    }
                    r(n.e(d(), g9 + j11, g()));
                    return c4679d;
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    public final void v() {
        long j10;
        A(g());
        Unit unit = Unit.INSTANCE;
        if (this.m || this.f54445c) {
            return;
        }
        long g8 = g();
        synchronized (n.f54460c) {
            long j11 = n.f54462e;
            j10 = 1;
            n.f54462e = j11 + j10;
            s(j11);
            n.f54461d = n.f54461d.t(g());
        }
        r(n.e(d(), g8 + j10, g()));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b5 A[LOOP:1: B:32:0x00b3->B:33:0x00b5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x011c A[Catch: all -> 0x0108, TryCatch #1 {all -> 0x0108, blocks: (B:38:0x00c4, B:40:0x00d4, B:43:0x00e0, B:45:0x00ec, B:47:0x00f6, B:49:0x00fc, B:51:0x010b, B:57:0x011c, B:60:0x0126, B:62:0x0130, B:64:0x013a, B:66:0x0140, B:68:0x014a, B:74:0x0152, B:76:0x0155, B:78:0x0159, B:80:0x0160, B:82:0x016c, B:88:0x0113), top: B:37:0x00c4 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0159 A[Catch: all -> 0x0108, TryCatch #1 {all -> 0x0108, blocks: (B:38:0x00c4, B:40:0x00d4, B:43:0x00e0, B:45:0x00ec, B:47:0x00f6, B:49:0x00fc, B:51:0x010b, B:57:0x011c, B:60:0x0126, B:62:0x0130, B:64:0x013a, B:66:0x0140, B:68:0x014a, B:74:0x0152, B:76:0x0155, B:78:0x0159, B:80:0x0160, B:82:0x016c, B:88:0x0113), top: B:37:0x00c4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public r0.j w() {
        /*
            Method dump skipped, instructions count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r0.C4677b.w():r0.j");
    }

    public C5253K x() {
        return this.f54432h;
    }

    @Override // r0.AbstractC4681f
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public Function1 e() {
        return this.f54429e;
    }

    public final j z(long j10, C5253K c5253k, HashMap hashMap, l lVar) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        l lVar2;
        Object[] objArr;
        long[] jArr;
        l lVar3;
        Object[] objArr2;
        long[] jArr2;
        int i10;
        long j11;
        ArrayList arrayList4;
        x f6;
        l s6 = d().t(g()).s(this.f54434j);
        Object[] objArr3 = c5253k.f57877b;
        long[] jArr3 = c5253k.f57876a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i11 = 0;
            arrayList3 = null;
            arrayList2 = null;
            while (true) {
                long j12 = jArr3[i11];
                if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    int i13 = 0;
                    while (i13 < i12) {
                        if ((j12 & 255) < 128) {
                            objArr2 = objArr3;
                            v vVar = (v) objArr3[(i11 << 3) + i13];
                            jArr2 = jArr3;
                            x n3 = vVar.n();
                            i10 = i13;
                            ArrayList arrayList5 = arrayList3;
                            x s10 = n.s(n3, j10, lVar);
                            if (s10 == null) {
                                lVar3 = s6;
                                arrayList4 = arrayList2;
                                j11 = j12;
                            } else {
                                arrayList4 = arrayList2;
                                j11 = j12;
                                x s11 = n.s(n3, g(), s6);
                                if (s11 == null) {
                                    lVar3 = s6;
                                } else {
                                    lVar3 = s6;
                                    if (s11.f54497a != 1 && !Intrinsics.areEqual(s10, s11)) {
                                        x s12 = n.s(n3, g(), d());
                                        if (s12 == null) {
                                            n.r();
                                            throw null;
                                        }
                                        if (hashMap == null || (f6 = (x) hashMap.get(s10)) == null) {
                                            f6 = vVar.f(s11, s10, s12);
                                        }
                                        if (f6 == null) {
                                            return new C4683h(this);
                                        }
                                        if (!Intrinsics.areEqual(f6, s12)) {
                                            if (Intrinsics.areEqual(f6, s10)) {
                                                ArrayList arrayList6 = arrayList5 == null ? new ArrayList() : arrayList5;
                                                arrayList6.add(new Pair(vVar, s10.b(g())));
                                                arrayList2 = arrayList4 == null ? new ArrayList() : arrayList4;
                                                arrayList2.add(vVar);
                                                arrayList3 = arrayList6;
                                            } else {
                                                arrayList3 = arrayList5 == null ? new ArrayList() : arrayList5;
                                                arrayList3.add(!Intrinsics.areEqual(f6, s11) ? new Pair(vVar, f6) : new Pair(vVar, s11.b(g())));
                                                arrayList2 = arrayList4;
                                            }
                                        }
                                    }
                                }
                            }
                            arrayList3 = arrayList5;
                            arrayList2 = arrayList4;
                        } else {
                            lVar3 = s6;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i10 = i13;
                            j11 = j12;
                        }
                        j12 = j11 >> 8;
                        i13 = i10 + 1;
                        jArr3 = jArr2;
                        objArr3 = objArr2;
                        s6 = lVar3;
                    }
                    lVar2 = s6;
                    objArr = objArr3;
                    jArr = jArr3;
                    if (i12 != 8) {
                        break;
                    }
                } else {
                    lVar2 = s6;
                    objArr = objArr3;
                    jArr = jArr3;
                }
                if (i11 == length) {
                    arrayList = arrayList3;
                    break;
                }
                i11++;
                jArr3 = jArr;
                objArr3 = objArr;
                s6 = lVar2;
            }
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        arrayList3 = arrayList;
        if (arrayList3 != null) {
            v();
            int size = arrayList3.size();
            for (int i14 = 0; i14 < size; i14++) {
                Pair pair = (Pair) arrayList3.get(i14);
                v vVar2 = (v) pair.f50799a;
                x xVar = (x) pair.f50800b;
                xVar.f54497a = j10;
                synchronized (n.f54460c) {
                    xVar.f54498b = vVar2.n();
                    vVar2.r(xVar);
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i15 = 0; i15 < size2; i15++) {
                c5253k.l((v) arrayList2.get(i15));
            }
            ArrayList arrayList7 = this.f54433i;
            if (arrayList7 != null) {
                arrayList2 = CollectionsKt.h0(arrayList7, arrayList2);
            }
            this.f54433i = arrayList2;
        }
        return i.f54448a;
    }
}
