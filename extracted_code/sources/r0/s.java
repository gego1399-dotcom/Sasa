package r0;

import h0.E;
import h0.F;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import nf.C4430a;
import oi.C4528d;
import y.C5247E;
import y.C5252J;
import y.C5253K;

/* loaded from: classes3.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final Function1 f54471a;

    /* renamed from: b, reason: collision with root package name */
    public Object f54472b;

    /* renamed from: c, reason: collision with root package name */
    public C5247E f54473c;

    /* renamed from: j, reason: collision with root package name */
    public int f54480j;

    /* renamed from: d, reason: collision with root package name */
    public int f54474d = -1;

    /* renamed from: e, reason: collision with root package name */
    public final C5252J f54475e = Ol.l.q();

    /* renamed from: f, reason: collision with root package name */
    public final C5252J f54476f = new C5252J();

    /* renamed from: g, reason: collision with root package name */
    public final C5253K f54477g = new C5253K();

    /* renamed from: h, reason: collision with root package name */
    public final j0.e f54478h = new j0.e(new F[16]);

    /* renamed from: i, reason: collision with root package name */
    public final h0.r f54479i = new h0.r(1, this);

    /* renamed from: k, reason: collision with root package name */
    public final C5252J f54481k = Ol.l.q();

    /* renamed from: l, reason: collision with root package name */
    public final HashMap f54482l = new HashMap();

    public s(Function1 function1) {
        this.f54471a = function1;
    }

    public final void a(Object obj, C4528d c4528d, Function0 function0) {
        boolean z5;
        int i10;
        int i11;
        Object obj2 = this.f54472b;
        C5247E c5247e = this.f54473c;
        int i12 = this.f54474d;
        this.f54472b = obj;
        this.f54473c = (C5247E) this.f54476f.g(obj);
        if (this.f54474d == -1) {
            this.f54474d = Long.hashCode(n.k().g());
        }
        h0.r rVar = this.f54479i;
        j0.e c2 = androidx.compose.runtime.d.c();
        boolean z6 = true;
        try {
            c2.b(rVar);
            C4430a.o(function0, c4528d);
            c2.n(c2.f49737c - 1);
            Object obj3 = this.f54472b;
            Intrinsics.checkNotNull(obj3);
            int i13 = this.f54474d;
            C5247E c5247e2 = this.f54473c;
            if (c5247e2 != null) {
                long[] jArr = c5247e2.f57847a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i14 = 0;
                    while (true) {
                        long j10 = jArr[i14];
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i15 = 8;
                            int i16 = 8 - ((~(i14 - length)) >>> 31);
                            z5 = z6;
                            int i17 = 0;
                            while (i17 < i16) {
                                if ((j10 & 255) < 128) {
                                    int i18 = (i14 << 3) + i17;
                                    i11 = i15;
                                    Object obj4 = c5247e2.f57848b[i18];
                                    i10 = i17;
                                    boolean z10 = c5247e2.f57849c[i18] != i13 ? z5 : false;
                                    if (z10) {
                                        d(obj3, obj4);
                                    }
                                    if (z10) {
                                        c5247e2.g(i18);
                                    }
                                } else {
                                    i10 = i17;
                                    i11 = i15;
                                }
                                j10 >>= i11;
                                i17 = i10 + 1;
                                i15 = i11;
                            }
                            if (i16 != i15) {
                                break;
                            }
                        } else {
                            z5 = z6;
                        }
                        if (i14 == length) {
                            break;
                        }
                        i14++;
                        z6 = z5;
                    }
                }
            }
            this.f54472b = obj2;
            this.f54473c = c5247e;
            this.f54474d = i12;
        } catch (Throwable th2) {
            c2.n(c2.f49737c - 1);
            throw th2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x006c, code lost:
    
        if (((r0.w) r1).c(2) == false) goto L125;
     */
    /* JADX WARN: Removed duplicated region for block: B:273:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x051c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b(java.util.Set r46) {
        /*
            Method dump skipped, instructions count: 1547
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r0.s.b(java.util.Set):boolean");
    }

    public final void c(Object obj, int i10, Object obj2, C5247E c5247e) {
        int i11;
        if (this.f54480j > 0) {
            return;
        }
        int c2 = c5247e.c(obj);
        if (c2 < 0) {
            c2 = ~c2;
            i11 = -1;
        } else {
            i11 = c5247e.f57849c[c2];
        }
        c5247e.f57848b[c2] = obj;
        c5247e.f57849c[c2] = i10;
        if ((obj instanceof F) && i11 != i10) {
            E g8 = ((F) obj).g();
            this.f54482l.put(obj, g8.f45716f);
            C5247E c5247e2 = g8.f45715e;
            C5252J c5252j = this.f54481k;
            Ol.l.Z(c5252j, obj);
            Object[] objArr = c5247e2.f57848b;
            long[] jArr = c5247e2.f57847a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i12 = 0;
                while (true) {
                    long j10 = jArr[i12];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i13 = 8 - ((~(i12 - length)) >>> 31);
                        for (int i14 = 0; i14 < i13; i14++) {
                            if ((j10 & 255) < 128) {
                                v vVar = (v) objArr[(i12 << 3) + i14];
                                if (vVar instanceof w) {
                                    ((w) vVar).d(2);
                                }
                                Ol.l.j(c5252j, vVar, obj);
                            }
                            j10 >>= 8;
                        }
                        if (i13 != 8) {
                            break;
                        }
                    }
                    if (i12 == length) {
                        break;
                    } else {
                        i12++;
                    }
                }
            }
        }
        if (i11 == -1) {
            if (obj instanceof w) {
                ((w) obj).d(2);
            }
            Ol.l.j(this.f54475e, obj, obj2);
        }
    }

    public final void d(Object obj, Object obj2) {
        C5252J c5252j = this.f54475e;
        Ol.l.Y(c5252j, obj2, obj);
        if (!(obj2 instanceof F) || c5252j.c(obj2)) {
            return;
        }
        Ol.l.Z(this.f54481k, obj2);
        this.f54482l.remove(obj2);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(kotlin.jvm.functions.Function1 r34) {
        /*
            Method dump skipped, instructions count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r0.s.e(kotlin.jvm.functions.Function1):void");
    }
}
