package h0;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import r0.AbstractC4681f;
import y.AbstractC5256N;
import y.C5247E;

/* loaded from: classes3.dex */
public final class E extends r0.x {

    /* renamed from: h, reason: collision with root package name */
    public static final Object f45712h = new Object();

    /* renamed from: c, reason: collision with root package name */
    public long f45713c;

    /* renamed from: d, reason: collision with root package name */
    public int f45714d;

    /* renamed from: e, reason: collision with root package name */
    public C5247E f45715e;

    /* renamed from: f, reason: collision with root package name */
    public Object f45716f;

    /* renamed from: g, reason: collision with root package name */
    public int f45717g;

    public E(long j10) {
        super(j10);
        C5247E c5247e = AbstractC5256N.f57892a;
        Intrinsics.b(c5247e, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>");
        this.f45715e = c5247e;
        this.f45716f = f45712h;
    }

    @Override // r0.x
    public final void a(r0.x xVar) {
        Intrinsics.b(xVar, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState.ResultRecord>");
        E e10 = (E) xVar;
        this.f45715e = e10.f45715e;
        this.f45716f = e10.f45716f;
        this.f45717g = e10.f45717g;
    }

    @Override // r0.x
    public final r0.x b(long j10) {
        return new E(j10);
    }

    public final boolean c(F f6, AbstractC4681f abstractC4681f) {
        boolean z5;
        boolean z6;
        Object obj = r0.n.f54460c;
        synchronized (obj) {
            z5 = true;
            if (this.f45713c == abstractC4681f.g()) {
                if (this.f45714d == abstractC4681f.h()) {
                    z6 = false;
                }
            }
            z6 = true;
        }
        if (this.f45716f == f45712h || (z6 && this.f45717g != d(f6, abstractC4681f))) {
            z5 = false;
        }
        if (!z5 || !z6) {
            return z5;
        }
        synchronized (obj) {
            this.f45713c = abstractC4681f.g();
            this.f45714d = abstractC4681f.h();
            Unit unit = Unit.INSTANCE;
        }
        return z5;
    }

    public final int d(F f6, AbstractC4681f abstractC4681f) {
        C5247E c5247e;
        int i10;
        long[] jArr;
        int i11;
        long[] jArr2;
        int i12;
        int i13;
        r0.x e10;
        synchronized (r0.n.f54460c) {
            c5247e = this.f45715e;
        }
        int i14 = 7;
        if (c5247e.f57851e == 0) {
            return 7;
        }
        j0.e c2 = androidx.compose.runtime.d.c();
        Object[] objArr = c2.f49735a;
        int i15 = c2.f49737c;
        for (int i16 = 0; i16 < i15; i16++) {
            ((r) objArr[i16]).b();
        }
        try {
            Object[] objArr2 = c5247e.f57848b;
            int[] iArr = c5247e.f57849c;
            long[] jArr3 = c5247e.f57847a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                i10 = 7;
                int i17 = 0;
                while (true) {
                    long j10 = jArr3[i17];
                    if ((((~j10) << i14) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i18 = 8;
                        int i19 = 8 - ((~(i17 - length)) >>> 31);
                        int i20 = 0;
                        while (i20 < i19) {
                            if ((j10 & 255) < 128) {
                                int i21 = (i17 << 3) + i20;
                                Object obj = objArr2[i21];
                                i12 = i14;
                                int i22 = iArr[i21];
                                i13 = i18;
                                r0.v vVar = (r0.v) obj;
                                if (i22 != 1) {
                                    jArr2 = jArr3;
                                } else {
                                    if (vVar instanceof F) {
                                        try {
                                            F f10 = (F) vVar;
                                            e10 = f10.e((E) r0.n.j(f10.f45722d, abstractC4681f), abstractC4681f, false, f10.f45720b);
                                        } catch (Throwable th2) {
                                            th = th2;
                                            Object[] objArr3 = c2.f49735a;
                                            int i23 = c2.f49737c;
                                            for (int i24 = 0; i24 < i23; i24++) {
                                                ((r) objArr3[i24]).a();
                                            }
                                            throw th;
                                        }
                                    } else {
                                        e10 = r0.n.j(vVar.n(), abstractC4681f);
                                    }
                                    jArr2 = jArr3;
                                    i10 = (((i10 * 31) + System.identityHashCode(e10)) * 31) + Long.hashCode(e10.f54497a);
                                }
                            } else {
                                jArr2 = jArr3;
                                i12 = i14;
                                i13 = i18;
                            }
                            j10 >>= i13;
                            i20++;
                            i14 = i12;
                            jArr3 = jArr2;
                            i18 = i13;
                        }
                        jArr = jArr3;
                        i11 = i14;
                        if (i19 != i18) {
                            break;
                        }
                    } else {
                        jArr = jArr3;
                        i11 = i14;
                    }
                    if (i17 == length) {
                        i14 = i10;
                        break;
                    }
                    i17++;
                    i14 = i11;
                    jArr3 = jArr;
                }
            }
            i10 = i14;
            Unit unit = Unit.INSTANCE;
            Object[] objArr4 = c2.f49735a;
            int i25 = c2.f49737c;
            for (int i26 = 0; i26 < i25; i26++) {
                ((r) objArr4[i26]).a();
            }
            return i10;
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
