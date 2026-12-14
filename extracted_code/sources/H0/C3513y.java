package h0;

import android.os.Trace;
import com.google.android.gms.internal.identity.C2111q;
import i0.C3626a;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import s0.C4761d;
import y.C5252J;
import y.C5253K;
import y.C5255M;

/* renamed from: h0.y, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3513y implements InterfaceC3509u {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC3510v f45990a;

    /* renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.auth.api.signin.internal.i f45991b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicReference f45992c = new AtomicReference(null);

    /* renamed from: d, reason: collision with root package name */
    public final Object f45993d = new Object();

    /* renamed from: e, reason: collision with root package name */
    public final C5255M f45994e;

    /* renamed from: f, reason: collision with root package name */
    public final x0 f45995f;

    /* renamed from: g, reason: collision with root package name */
    public final C5252J f45996g;

    /* renamed from: h, reason: collision with root package name */
    public final C5253K f45997h;

    /* renamed from: i, reason: collision with root package name */
    public final C5253K f45998i;

    /* renamed from: j, reason: collision with root package name */
    public final C5252J f45999j;

    /* renamed from: k, reason: collision with root package name */
    public final C3626a f46000k;

    /* renamed from: l, reason: collision with root package name */
    public final C3626a f46001l;
    public final C5252J m;
    public C5252J n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f46002o;

    /* renamed from: p, reason: collision with root package name */
    public K2.D f46003p;

    /* renamed from: q, reason: collision with root package name */
    public C3483f0 f46004q;

    /* renamed from: r, reason: collision with root package name */
    public C3513y f46005r;

    /* renamed from: s, reason: collision with root package name */
    public int f46006s;

    /* renamed from: t, reason: collision with root package name */
    public final C2111q f46007t;
    public final p0.i u;

    /* renamed from: v, reason: collision with root package name */
    public final C3507s f46008v;

    /* renamed from: w, reason: collision with root package name */
    public int f46009w;

    /* renamed from: x, reason: collision with root package name */
    public Function2 f46010x;

    public C3513y(AbstractC3510v abstractC3510v, com.google.android.gms.auth.api.signin.internal.i iVar) {
        this.f45990a = abstractC3510v;
        this.f45991b = iVar;
        C5255M c5255m = new C5255M(new C5253K());
        this.f45994e = c5255m;
        x0 x0Var = new x0();
        if (abstractC3510v.d()) {
            x0Var.f45989k = new y.z();
        }
        if (abstractC3510v.f()) {
            x0Var.n();
        }
        this.f45995f = x0Var;
        this.f45996g = Ol.l.q();
        this.f45997h = new C5253K();
        this.f45998i = new C5253K();
        this.f45999j = Ol.l.q();
        C3626a c3626a = new C3626a();
        this.f46000k = c3626a;
        C3626a c3626a2 = new C3626a();
        this.f46001l = c3626a2;
        this.m = Ol.l.q();
        this.n = Ol.l.q();
        C2111q c2111q = new C2111q(18, abstractC3510v);
        this.f46007t = c2111q;
        this.u = new p0.i();
        C3507s c3507s = new C3507s(iVar, abstractC3510v, x0Var, c5255m, c3626a, c3626a2, c2111q, this);
        abstractC3510v.o(c3507s);
        this.f46008v = c3507s;
        this.f46010x = AbstractC3488i.f45827a;
    }

    public final void A(Object obj) {
        synchronized (this.f45993d) {
            try {
                v(obj);
                Object g8 = this.f45999j.g(obj);
                if (g8 != null) {
                    if (g8 instanceof C5253K) {
                        C5253K c5253k = (C5253K) g8;
                        Object[] objArr = c5253k.f57877b;
                        long[] jArr = c5253k.f57876a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i10 = 0;
                            while (true) {
                                long j10 = jArr[i10];
                                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                                    for (int i12 = 0; i12 < i11; i12++) {
                                        if ((255 & j10) < 128) {
                                            v((F) objArr[(i10 << 3) + i12]);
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
                    } else {
                        v((F) g8);
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void B(Function2 function2) {
        boolean i10 = i();
        q();
        AbstractC3510v abstractC3510v = this.f45990a;
        if (!i10) {
            this.f46010x = function2;
            abstractC3510v.a(this, function2);
            return;
        }
        C3507s c3507s = this.f46008v;
        c3507s.f45950z = 100;
        c3507s.f45949y = true;
        this.f46010x = function2;
        abstractC3510v.a(this, function2);
        c3507s.s();
    }

    public final void a() {
        this.f45992c.set(null);
        this.f46000k.f46528a.R();
        this.f46001l.f46528a.R();
        C5255M c5255m = this.f45994e;
        if (c5255m.f57890a.g()) {
            return;
        }
        p0.i iVar = this.u;
        try {
            iVar.g(c5255m, this.f46008v.y());
            iVar.b();
        } finally {
            iVar.a();
        }
    }

    public final void b(Object obj, boolean z5) {
        int i10;
        Object g8 = this.f45996g.g(obj);
        if (g8 == null) {
            return;
        }
        boolean z6 = g8 instanceof C5253K;
        C5253K c5253k = this.f45997h;
        C5253K c5253k2 = this.f45998i;
        C5252J c5252j = this.m;
        if (!z6) {
            C3497m0 c3497m0 = (C3497m0) g8;
            if (Ol.l.Y(c5252j, obj, c3497m0) || c3497m0.c(obj) == P.f45755a) {
                return;
            }
            if (c3497m0.f45849g == null || z5) {
                c5253k.a(c3497m0);
                return;
            } else {
                c5253k2.a(c3497m0);
                return;
            }
        }
        C5253K c5253k3 = (C5253K) g8;
        Object[] objArr = c5253k3.f57877b;
        long[] jArr = c5253k3.f57876a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            long j10 = jArr[i11];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8;
                int i13 = 8 - ((~(i11 - length)) >>> 31);
                int i14 = 0;
                while (i14 < i13) {
                    if ((255 & j10) < 128) {
                        C3497m0 c3497m02 = (C3497m0) objArr[(i11 << 3) + i14];
                        if (!Ol.l.Y(c5252j, obj, c3497m02)) {
                            i10 = i12;
                            if (c3497m02.c(obj) != P.f45755a) {
                                if (c3497m02.f45849g == null || z5) {
                                    c5253k.a(c3497m02);
                                } else {
                                    c5253k2.a(c3497m02);
                                }
                            }
                            j10 >>= i10;
                            i14++;
                            i12 = i10;
                        }
                    }
                    i10 = i12;
                    j10 >>= i10;
                    i14++;
                    i12 = i10;
                }
                if (i13 != i12) {
                    return;
                }
            }
            if (i11 == length) {
                return;
            } else {
                i11++;
            }
        }
    }

    public final void c(Set set, boolean z5) {
        long j10;
        long j11;
        long j12;
        char c2;
        long[] jArr;
        long[] jArr2;
        long j13;
        boolean c4;
        long[] jArr3;
        long j14;
        long[] jArr4;
        long[] jArr5;
        int i10;
        long j15;
        boolean z6;
        int i11;
        long j16;
        long[] jArr6;
        long[] jArr7;
        char c10;
        long j17;
        int i12;
        int i13;
        long[] jArr8;
        boolean z10 = set instanceof j0.i;
        C5252J c5252j = this.f45999j;
        Object obj = null;
        int i14 = 8;
        if (z10) {
            C5253K c5253k = ((j0.i) set).f49746a;
            Object[] objArr = c5253k.f57877b;
            long[] jArr9 = c5253k.f57876a;
            int length = jArr9.length - 2;
            if (length >= 0) {
                int i15 = 0;
                j10 = 128;
                j11 = 255;
                while (true) {
                    long j18 = jArr9[i15];
                    char c11 = 7;
                    j12 = -9187201950435737472L;
                    if ((((~j18) << 7) & j18 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i16 = 8 - ((~(i15 - length)) >>> 31);
                        int i17 = 0;
                        while (i17 < i16) {
                            if ((j18 & 255) < 128) {
                                Object obj2 = objArr[(i15 << 3) + i17];
                                c10 = c11;
                                if (obj2 instanceof C3497m0) {
                                    ((C3497m0) obj2).c(obj);
                                    jArr7 = jArr9;
                                    j17 = j18;
                                    i12 = length;
                                } else {
                                    b(obj2, z5);
                                    Object g8 = c5252j.g(obj2);
                                    if (g8 != null) {
                                        if (g8 instanceof C5253K) {
                                            C5253K c5253k2 = (C5253K) g8;
                                            Object[] objArr2 = c5253k2.f57877b;
                                            long[] jArr10 = c5253k2.f57876a;
                                            int length2 = jArr10.length - 2;
                                            if (length2 >= 0) {
                                                int i18 = i14;
                                                i12 = length;
                                                int i19 = 0;
                                                while (true) {
                                                    long j19 = jArr10[i19];
                                                    j17 = j18;
                                                    long[] jArr11 = jArr10;
                                                    if ((((~j19) << c10) & j19 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i20 = 8 - ((~(i19 - length2)) >>> 31);
                                                        int i21 = 0;
                                                        while (i21 < i20) {
                                                            if ((j19 & 255) < 128) {
                                                                jArr8 = jArr9;
                                                                b((F) objArr2[(i19 << 3) + i21], z5);
                                                            } else {
                                                                jArr8 = jArr9;
                                                            }
                                                            j19 >>= i18;
                                                            i21++;
                                                            jArr9 = jArr8;
                                                        }
                                                        jArr7 = jArr9;
                                                        if (i20 != i18) {
                                                            break;
                                                        }
                                                    } else {
                                                        jArr7 = jArr9;
                                                    }
                                                    if (i19 == length2) {
                                                        break;
                                                    }
                                                    i19++;
                                                    jArr10 = jArr11;
                                                    j18 = j17;
                                                    jArr9 = jArr7;
                                                    i18 = 8;
                                                }
                                            }
                                        } else {
                                            jArr7 = jArr9;
                                            j17 = j18;
                                            i12 = length;
                                            b((F) g8, z5);
                                        }
                                        Unit unit = Unit.INSTANCE;
                                    }
                                    jArr7 = jArr9;
                                    j17 = j18;
                                    i12 = length;
                                    Unit unit2 = Unit.INSTANCE;
                                }
                                i13 = 8;
                            } else {
                                jArr7 = jArr9;
                                c10 = c11;
                                j17 = j18;
                                i12 = length;
                                i13 = i14;
                            }
                            j18 = j17 >> i13;
                            i17++;
                            length = i12;
                            i14 = i13;
                            c11 = c10;
                            jArr9 = jArr7;
                            obj = null;
                        }
                        jArr6 = jArr9;
                        c2 = c11;
                        int i22 = length;
                        if (i16 != i14) {
                            break;
                        } else {
                            length = i22;
                        }
                    } else {
                        jArr6 = jArr9;
                        c2 = 7;
                    }
                    if (i15 == length) {
                        break;
                    }
                    i15++;
                    jArr9 = jArr6;
                    obj = null;
                    i14 = 8;
                }
            } else {
                j10 = 128;
                j11 = 255;
                j12 = -9187201950435737472L;
                c2 = 7;
            }
        } else {
            j10 = 128;
            j11 = 255;
            j12 = -9187201950435737472L;
            c2 = 7;
            for (Object obj3 : set) {
                if (obj3 instanceof C3497m0) {
                    ((C3497m0) obj3).c(null);
                } else {
                    b(obj3, z5);
                    Object g9 = c5252j.g(obj3);
                    if (g9 != null) {
                        if (g9 instanceof C5253K) {
                            C5253K c5253k3 = (C5253K) g9;
                            Object[] objArr3 = c5253k3.f57877b;
                            long[] jArr12 = c5253k3.f57876a;
                            int length3 = jArr12.length - 2;
                            if (length3 >= 0) {
                                int i23 = 0;
                                while (true) {
                                    long j20 = jArr12[i23];
                                    if ((((~j20) << 7) & j20 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i24 = 8 - ((~(i23 - length3)) >>> 31);
                                        for (int i25 = 0; i25 < i24; i25++) {
                                            if ((j20 & 255) < 128) {
                                                b((F) objArr3[(i23 << 3) + i25], z5);
                                            }
                                            j20 >>= 8;
                                        }
                                        if (i24 != 8) {
                                            break;
                                        }
                                    }
                                    if (i23 == length3) {
                                        break;
                                    } else {
                                        i23++;
                                    }
                                }
                            }
                        } else {
                            b((F) g9, z5);
                        }
                    }
                    Unit unit3 = Unit.INSTANCE;
                }
            }
        }
        C5252J c5252j2 = this.f45996g;
        C5253K c5253k4 = this.f45997h;
        if (z5) {
            C5253K c5253k5 = this.f45998i;
            if (c5253k5.h()) {
                long[] jArr13 = c5252j2.f57870a;
                int length4 = jArr13.length - 2;
                if (length4 >= 0) {
                    int i26 = 0;
                    while (true) {
                        long j21 = jArr13[i26];
                        if ((((~j21) << c2) & j21 & j12) != j12) {
                            int i27 = 8 - ((~(i26 - length4)) >>> 31);
                            int i28 = 0;
                            while (i28 < i27) {
                                if ((j21 & j11) < j10) {
                                    int i29 = (i26 << 3) + i28;
                                    Object obj4 = c5252j2.f57871b[i29];
                                    Object obj5 = c5252j2.f57872c[i29];
                                    if (obj5 instanceof C5253K) {
                                        C5253K c5253k6 = (C5253K) obj5;
                                        Object[] objArr4 = c5253k6.f57877b;
                                        long[] jArr14 = c5253k6.f57876a;
                                        int length5 = jArr14.length - 2;
                                        if (length5 >= 0) {
                                            j15 = j21;
                                            int i30 = 0;
                                            while (true) {
                                                long j22 = jArr14[i30];
                                                jArr5 = jArr13;
                                                i10 = length4;
                                                if ((((~j22) << c2) & j22 & j12) != j12) {
                                                    int i31 = 8 - ((~(i30 - length5)) >>> 31);
                                                    for (int i32 = 0; i32 < i31; i32 = i11 + 1) {
                                                        if ((j22 & j11) < j10) {
                                                            i11 = i32;
                                                            int i33 = (i30 << 3) + i11;
                                                            j16 = j22;
                                                            C3497m0 c3497m0 = (C3497m0) objArr4[i33];
                                                            if (c5253k5.c(c3497m0) || c5253k4.c(c3497m0)) {
                                                                c5253k6.m(i33);
                                                            }
                                                        } else {
                                                            i11 = i32;
                                                            j16 = j22;
                                                        }
                                                        j22 = j16 >> 8;
                                                    }
                                                    if (i31 != 8) {
                                                        break;
                                                    }
                                                }
                                                if (i30 == length5) {
                                                    break;
                                                }
                                                i30++;
                                                length4 = i10;
                                                jArr13 = jArr5;
                                            }
                                        } else {
                                            jArr5 = jArr13;
                                            i10 = length4;
                                            j15 = j21;
                                        }
                                        z6 = c5253k6.g();
                                    } else {
                                        jArr5 = jArr13;
                                        i10 = length4;
                                        j15 = j21;
                                        Intrinsics.b(obj5, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                        C3497m0 c3497m02 = (C3497m0) obj5;
                                        z6 = c5253k5.c(c3497m02) || c5253k4.c(c3497m02);
                                    }
                                    if (z6) {
                                        c5252j2.l(i29);
                                    }
                                } else {
                                    jArr5 = jArr13;
                                    i10 = length4;
                                    j15 = j21;
                                }
                                j21 = j15 >> 8;
                                i28++;
                                length4 = i10;
                                jArr13 = jArr5;
                            }
                            jArr4 = jArr13;
                            int i34 = length4;
                            if (i27 != 8) {
                                break;
                            } else {
                                length4 = i34;
                            }
                        } else {
                            jArr4 = jArr13;
                        }
                        if (i26 == length4) {
                            break;
                        }
                        i26++;
                        jArr13 = jArr4;
                    }
                }
                c5253k5.b();
                h();
                return;
            }
        }
        if (c5253k4.h()) {
            long[] jArr15 = c5252j2.f57870a;
            int length6 = jArr15.length - 2;
            if (length6 >= 0) {
                int i35 = 0;
                while (true) {
                    long j23 = jArr15[i35];
                    if ((((~j23) << c2) & j23 & j12) != j12) {
                        int i36 = 8 - ((~(i35 - length6)) >>> 31);
                        int i37 = 0;
                        while (i37 < i36) {
                            if ((j23 & j11) < j10) {
                                int i38 = (i35 << 3) + i37;
                                Object obj6 = c5252j2.f57871b[i38];
                                Object obj7 = c5252j2.f57872c[i38];
                                if (obj7 instanceof C5253K) {
                                    C5253K c5253k7 = (C5253K) obj7;
                                    Object[] objArr5 = c5253k7.f57877b;
                                    long[] jArr16 = c5253k7.f57876a;
                                    int length7 = jArr16.length - 2;
                                    if (length7 >= 0) {
                                        j13 = j23;
                                        int i39 = 0;
                                        while (true) {
                                            long j24 = jArr16[i39];
                                            Object[] objArr6 = objArr5;
                                            long[] jArr17 = jArr16;
                                            if ((((~j24) << c2) & j24 & j12) != j12) {
                                                int i40 = 8 - ((~(i39 - length7)) >>> 31);
                                                int i41 = 0;
                                                while (i41 < i40) {
                                                    if ((j24 & j11) < j10) {
                                                        jArr3 = jArr15;
                                                        int i42 = (i39 << 3) + i41;
                                                        j14 = j24;
                                                        if (c5253k4.c((C3497m0) objArr6[i42])) {
                                                            c5253k7.m(i42);
                                                        }
                                                    } else {
                                                        jArr3 = jArr15;
                                                        j14 = j24;
                                                    }
                                                    i41++;
                                                    jArr15 = jArr3;
                                                    j24 = j14 >> 8;
                                                }
                                                jArr2 = jArr15;
                                                if (i40 != 8) {
                                                    break;
                                                }
                                            } else {
                                                jArr2 = jArr15;
                                            }
                                            if (i39 == length7) {
                                                break;
                                            }
                                            i39++;
                                            objArr5 = objArr6;
                                            jArr16 = jArr17;
                                            jArr15 = jArr2;
                                        }
                                    } else {
                                        jArr2 = jArr15;
                                        j13 = j23;
                                    }
                                    c4 = c5253k7.g();
                                } else {
                                    jArr2 = jArr15;
                                    j13 = j23;
                                    Intrinsics.b(obj7, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                    c4 = c5253k4.c((C3497m0) obj7);
                                }
                                if (c4) {
                                    c5252j2.l(i38);
                                }
                            } else {
                                jArr2 = jArr15;
                                j13 = j23;
                            }
                            i37++;
                            j23 = j13 >> 8;
                            jArr15 = jArr2;
                        }
                        jArr = jArr15;
                        if (i36 != 8) {
                            break;
                        }
                    } else {
                        jArr = jArr15;
                    }
                    if (i35 == length6) {
                        break;
                    }
                    i35++;
                    jArr15 = jArr;
                }
            }
            h();
            c5253k4.b();
        }
    }

    public final void d() {
        synchronized (this.f45993d) {
            try {
                e(this.f46000k);
                o();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                try {
                    if (!this.f45994e.f57890a.g()) {
                        p0.i iVar = this.u;
                        try {
                            iVar.g(this.f45994e, this.f46008v.y());
                            iVar.b();
                            iVar.a();
                        } catch (Throwable th3) {
                            iVar.a();
                            throw th3;
                        }
                    }
                    throw th2;
                } catch (Throwable th4) {
                    a();
                    throw th4;
                }
            }
        }
    }

    public final void e(C3626a c3626a) {
        InterfaceC3476c interfaceC3476c;
        p0.i iVar;
        p0.i iVar2;
        long[] jArr;
        int i10;
        long[] jArr2;
        p0.i iVar3;
        long j10;
        char c2;
        long j11;
        int i11;
        boolean z5;
        long j12;
        C3626a c3626a2 = this.f46001l;
        C3507s c3507s = this.f46008v;
        C4761d y6 = c3507s.y();
        p0.i iVar4 = this.u;
        iVar4.g(this.f45994e, y6);
        try {
            if (c3626a.f46528a.T()) {
                try {
                    if (c3626a2.f46528a.T() && this.f46004q == null) {
                        iVar4.b();
                    }
                    return;
                } finally {
                }
            }
            try {
                Trace.beginSection("Compose:applyChanges");
                try {
                    C3483f0 c3483f0 = this.f46004q;
                    if (c3483f0 == null || (interfaceC3476c = c3483f0.f45808k) == null) {
                        interfaceC3476c = this.f45991b;
                    }
                    if (c3483f0 == null || (iVar = c3483f0.f45807j) == null) {
                        iVar = iVar4;
                    }
                    A0 s6 = this.f45995f.s();
                    int i12 = 0;
                    try {
                        c3626a.R(interfaceC3476c, s6, iVar, c3507s.y());
                        Unit unit = Unit.INSTANCE;
                        s6.e(true);
                        interfaceC3476c.h();
                        Trace.endSection();
                        iVar4.c();
                        iVar4.d();
                        if (this.f46002o) {
                            Trace.beginSection("Compose:unobserve");
                            try {
                                this.f46002o = false;
                                C5252J c5252j = this.f45996g;
                                long[] jArr3 = c5252j.f57870a;
                                int length = jArr3.length - 2;
                                if (length >= 0) {
                                    int i13 = 0;
                                    while (true) {
                                        long j13 = jArr3[i13];
                                        char c4 = 7;
                                        long j14 = -9187201950435737472L;
                                        if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i14 = 8;
                                            int i15 = 8 - ((~(i13 - length)) >>> 31);
                                            int i16 = i12;
                                            while (i16 < i15) {
                                                if ((j13 & 255) < 128) {
                                                    c2 = c4;
                                                    int i17 = (i13 << 3) + i16;
                                                    j11 = j14;
                                                    Object obj = c5252j.f57871b[i17];
                                                    Object obj2 = c5252j.f57872c[i17];
                                                    if (obj2 instanceof C5253K) {
                                                        C5253K c5253k = (C5253K) obj2;
                                                        Object[] objArr = c5253k.f57877b;
                                                        long[] jArr4 = c5253k.f57876a;
                                                        int i18 = i14;
                                                        int length2 = jArr4.length - 2;
                                                        i10 = i16;
                                                        jArr2 = jArr3;
                                                        iVar3 = iVar4;
                                                        if (length2 >= 0) {
                                                            int i19 = 0;
                                                            while (true) {
                                                                try {
                                                                    long j15 = jArr4[i19];
                                                                    j10 = j13;
                                                                    long[] jArr5 = jArr4;
                                                                    if ((((~j15) << c2) & j15 & j11) != j11) {
                                                                        int i20 = 8 - ((~(i19 - length2)) >>> 31);
                                                                        for (int i21 = 0; i21 < i20; i21++) {
                                                                            if ((j15 & 255) < 128) {
                                                                                j12 = j15;
                                                                                int i22 = (i19 << 3) + i21;
                                                                                if (!((C3497m0) objArr[i22]).b()) {
                                                                                    c5253k.m(i22);
                                                                                }
                                                                            } else {
                                                                                j12 = j15;
                                                                            }
                                                                            j15 = j12 >> i18;
                                                                        }
                                                                        if (i20 != i18) {
                                                                            break;
                                                                        }
                                                                    }
                                                                    if (i19 == length2) {
                                                                        break;
                                                                    }
                                                                    i19++;
                                                                    jArr4 = jArr5;
                                                                    j13 = j10;
                                                                    i18 = 8;
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    Trace.endSection();
                                                                    throw th;
                                                                }
                                                            }
                                                        } else {
                                                            j10 = j13;
                                                        }
                                                        z5 = c5253k.g();
                                                    } else {
                                                        i10 = i16;
                                                        jArr2 = jArr3;
                                                        iVar3 = iVar4;
                                                        j10 = j13;
                                                        Intrinsics.b(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                                        z5 = !((C3497m0) obj2).b();
                                                    }
                                                    if (z5) {
                                                        c5252j.l(i17);
                                                    }
                                                    i11 = 8;
                                                } else {
                                                    i10 = i16;
                                                    jArr2 = jArr3;
                                                    iVar3 = iVar4;
                                                    j10 = j13;
                                                    c2 = c4;
                                                    j11 = j14;
                                                    i11 = i14;
                                                }
                                                j13 = j10 >> i11;
                                                i16 = i10 + 1;
                                                i14 = i11;
                                                c4 = c2;
                                                j14 = j11;
                                                iVar4 = iVar3;
                                                jArr3 = jArr2;
                                            }
                                            jArr = jArr3;
                                            iVar2 = iVar4;
                                            if (i15 != i14) {
                                                break;
                                            }
                                        } else {
                                            jArr = jArr3;
                                            iVar2 = iVar4;
                                        }
                                        if (i13 == length) {
                                            break;
                                        }
                                        i13++;
                                        iVar4 = iVar2;
                                        jArr3 = jArr;
                                        i12 = 0;
                                    }
                                } else {
                                    iVar2 = iVar4;
                                }
                                h();
                                Unit unit2 = Unit.INSTANCE;
                                Trace.endSection();
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            iVar2 = iVar4;
                        }
                        try {
                            if (c3626a2.f46528a.T() && this.f46004q == null) {
                                iVar2.b();
                            }
                        } finally {
                            iVar2.a();
                        }
                    } catch (Throwable th4) {
                        try {
                            s6.e(false);
                            throw th4;
                        } catch (Throwable th5) {
                            th = th5;
                            Trace.endSection();
                            throw th;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                th = th7;
                try {
                    if (c3626a2.f46528a.T() && this.f46004q == null) {
                        iVar4.b();
                    }
                    throw th;
                } finally {
                }
            }
        } catch (Throwable th8) {
            th = th8;
        }
    }

    public final void f() {
        synchronized (this.f45993d) {
            try {
                if (this.f46001l.f46528a.U()) {
                    e(this.f46001l);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                try {
                    if (!this.f45994e.f57890a.g()) {
                        p0.i iVar = this.u;
                        try {
                            iVar.g(this.f45994e, this.f46008v.y());
                            iVar.b();
                            iVar.a();
                        } catch (Throwable th3) {
                            iVar.a();
                            throw th3;
                        }
                    }
                    throw th2;
                } catch (Throwable th4) {
                    a();
                    throw th4;
                }
            }
        }
    }

    public final void g() {
        p0.i iVar;
        synchronized (this.f45993d) {
            try {
                this.f46008v.f45946v = null;
                if (!this.f45994e.f57890a.g()) {
                    iVar = this.u;
                    try {
                        iVar.g(this.f45994e, this.f46008v.y());
                        iVar.b();
                        iVar.a();
                    } finally {
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                try {
                    if (!this.f45994e.f57890a.g()) {
                        iVar = this.u;
                        try {
                            iVar.g(this.f45994e, this.f46008v.y());
                            iVar.b();
                            iVar.a();
                        } finally {
                        }
                    }
                    throw th2;
                } catch (Throwable th3) {
                    a();
                    throw th3;
                }
            }
        }
    }

    public final void h() {
        char c2;
        long j10;
        long j11;
        long j12;
        long[] jArr;
        long[] jArr2;
        int i10;
        long j13;
        char c4;
        long j14;
        long j15;
        int i11;
        boolean z5;
        int i12;
        long j16;
        C5252J c5252j = this.f45999j;
        long[] jArr3 = c5252j.f57870a;
        int length = jArr3.length - 2;
        char c10 = 7;
        long j17 = -9187201950435737472L;
        int i13 = 8;
        if (length >= 0) {
            int i14 = 0;
            long j18 = 128;
            while (true) {
                long j19 = jArr3[i14];
                j11 = 255;
                if ((((~j19) << c10) & j19 & j17) != j17) {
                    int i15 = 8 - ((~(i14 - length)) >>> 31);
                    int i16 = 0;
                    while (i16 < i15) {
                        if ((j19 & 255) < j18) {
                            c4 = c10;
                            int i17 = (i14 << 3) + i16;
                            j14 = j17;
                            Object obj = c5252j.f57871b[i17];
                            Object obj2 = c5252j.f57872c[i17];
                            boolean z6 = obj2 instanceof C5253K;
                            C5252J c5252j2 = this.f45996g;
                            if (z6) {
                                C5253K c5253k = (C5253K) obj2;
                                Object[] objArr = c5253k.f57877b;
                                long[] jArr4 = c5253k.f57876a;
                                j15 = j18;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    j13 = j19;
                                    int i18 = i13;
                                    int i19 = 0;
                                    while (true) {
                                        long j20 = jArr4[i19];
                                        jArr2 = jArr3;
                                        i10 = length;
                                        if ((((~j20) << c4) & j20 & j14) != j14) {
                                            int i20 = 8 - ((~(i19 - length2)) >>> 31);
                                            int i21 = 0;
                                            while (i21 < i20) {
                                                if ((j20 & 255) < j15) {
                                                    i12 = i21;
                                                    int i22 = (i19 << 3) + i12;
                                                    j16 = j20;
                                                    if (!c5252j2.c((F) objArr[i22])) {
                                                        c5253k.m(i22);
                                                    }
                                                } else {
                                                    i12 = i21;
                                                    j16 = j20;
                                                }
                                                j20 = j16 >> i18;
                                                i21 = i12 + 1;
                                            }
                                            if (i20 != i18) {
                                                break;
                                            }
                                        }
                                        if (i19 == length2) {
                                            break;
                                        }
                                        i19++;
                                        jArr3 = jArr2;
                                        length = i10;
                                        i18 = 8;
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    i10 = length;
                                    j13 = j19;
                                }
                                z5 = c5253k.g();
                            } else {
                                jArr2 = jArr3;
                                i10 = length;
                                j13 = j19;
                                j15 = j18;
                                Intrinsics.b(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                z5 = !c5252j2.c((F) obj2);
                            }
                            if (z5) {
                                c5252j.l(i17);
                            }
                            i11 = 8;
                        } else {
                            jArr2 = jArr3;
                            i10 = length;
                            j13 = j19;
                            c4 = c10;
                            j14 = j17;
                            j15 = j18;
                            i11 = i13;
                        }
                        j19 = j13 >> i11;
                        i16++;
                        i13 = i11;
                        c10 = c4;
                        j17 = j14;
                        j18 = j15;
                        jArr3 = jArr2;
                        length = i10;
                    }
                    jArr = jArr3;
                    int i23 = length;
                    c2 = c10;
                    j10 = j17;
                    j12 = j18;
                    if (i15 != i13) {
                        break;
                    } else {
                        length = i23;
                    }
                } else {
                    jArr = jArr3;
                    c2 = c10;
                    j10 = j17;
                    j12 = j18;
                }
                if (i14 == length) {
                    break;
                }
                i14++;
                c10 = c2;
                j17 = j10;
                j18 = j12;
                jArr3 = jArr;
                i13 = 8;
            }
        } else {
            c2 = 7;
            j10 = -9187201950435737472L;
            j11 = 255;
            j12 = 128;
        }
        C5253K c5253k2 = this.f45998i;
        if (!c5253k2.h()) {
            return;
        }
        Object[] objArr2 = c5253k2.f57877b;
        long[] jArr5 = c5253k2.f57876a;
        int length3 = jArr5.length - 2;
        if (length3 < 0) {
            return;
        }
        int i24 = 0;
        while (true) {
            long j21 = jArr5[i24];
            if ((((~j21) << c2) & j21 & j10) != j10) {
                int i25 = 8 - ((~(i24 - length3)) >>> 31);
                for (int i26 = 0; i26 < i25; i26++) {
                    if ((j21 & j11) < j12) {
                        int i27 = (i24 << 3) + i26;
                        if (!(((C3497m0) objArr2[i27]).f45849g != null)) {
                            c5253k2.m(i27);
                        }
                    }
                    j21 >>= 8;
                }
                if (i25 != 8) {
                    return;
                }
            }
            if (i24 == length3) {
                return;
            } else {
                i24++;
            }
        }
    }

    public final boolean i() {
        boolean z5;
        synchronized (this.f45993d) {
            z5 = true;
            if (this.f46009w != 1) {
                z5 = false;
            }
            if (z5) {
                this.f46009w = 0;
            }
        }
        return z5;
    }

    public final void j(Function2 function2) {
        try {
            synchronized (this.f45993d) {
                n();
                C5252J c5252j = this.n;
                this.n = Ol.l.q();
                try {
                    C3507s c3507s = this.f46008v;
                    K2.D d7 = this.f46003p;
                    if (!c3507s.f45932e.f46528a.T()) {
                        AbstractC3508t.c("Expected applyChanges() to have been called");
                    }
                    c3507s.f45922P = d7;
                    try {
                        c3507s.n(c5252j, function2);
                        c3507s.f45922P = null;
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        c3507s.f45922P = null;
                        throw th2;
                    }
                } catch (Throwable th3) {
                    this.n = c5252j;
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                if (!this.f45994e.f57890a.g()) {
                    p0.i iVar = this.u;
                    try {
                        iVar.g(this.f45994e, this.f46008v.y());
                        iVar.b();
                        iVar.a();
                    } catch (Throwable th5) {
                        iVar.a();
                        throw th5;
                    }
                }
                throw th4;
            } catch (Throwable th6) {
                a();
                throw th6;
            }
        }
    }

    public final C3483f0 k(boolean z5, Function2 function2) {
        if (this.f46004q != null) {
            AbstractC3491j0.b("A pausable composition is in progress");
        }
        C3483f0 c3483f0 = new C3483f0(this, this.f45990a, this.f46008v, this.f45994e, function2, z5, this.f45991b, this.f45993d);
        this.f46004q = c3483f0;
        return c3483f0;
    }

    public final void l() {
        p0.i iVar;
        synchronized (this.f45993d) {
            try {
                if (this.f46004q != null) {
                    AbstractC3491j0.b("Deactivate is not supported while pausable composition is in progress");
                }
                boolean z5 = this.f45995f.f45980b > 0;
                try {
                    try {
                        if (!z5) {
                            if (!this.f45994e.f57890a.g()) {
                            }
                            this.f45996g.a();
                            this.f45999j.a();
                            this.n.a();
                            this.f46000k.f46528a.R();
                            this.f46001l.f46528a.R();
                            C3507s c3507s = this.f46008v;
                            c3507s.f45911E.clear();
                            c3507s.f45944s.clear();
                            c3507s.f45932e.f46528a.R();
                            c3507s.f45946v = null;
                            this.f46009w = 1;
                            Unit unit = Unit.INSTANCE;
                        }
                        iVar.g(this.f45994e, this.f46008v.y());
                        if (z5) {
                            A0 s6 = this.f45995f.s();
                            try {
                                s6.n(s6.f45701t, new Aj.b(17, this.u, s6));
                                Unit unit2 = Unit.INSTANCE;
                                s6.e(true);
                                this.f45991b.h();
                                iVar.c();
                            } catch (Throwable th2) {
                                s6.e(false);
                                throw th2;
                            }
                        }
                        iVar.b();
                        iVar.a();
                        Unit unit3 = Unit.INSTANCE;
                        this.f45996g.a();
                        this.f45999j.a();
                        this.n.a();
                        this.f46000k.f46528a.R();
                        this.f46001l.f46528a.R();
                        C3507s c3507s2 = this.f46008v;
                        c3507s2.f45911E.clear();
                        c3507s2.f45944s.clear();
                        c3507s2.f45932e.f46528a.R();
                        c3507s2.f45946v = null;
                        this.f46009w = 1;
                        Unit unit4 = Unit.INSTANCE;
                    } catch (Throwable th3) {
                        iVar.a();
                        throw th3;
                    }
                    iVar = this.u;
                } finally {
                    Trace.endSection();
                }
                Trace.beginSection("Compose:deactivate");
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public final void m() {
        synchronized (this.f45993d) {
            try {
                if (this.f46008v.f45912F) {
                    AbstractC3491j0.b("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                }
                if (this.f46009w != 3) {
                    this.f46009w = 3;
                    this.f46010x = AbstractC3488i.f45828b;
                    C3626a c3626a = this.f46008v.f45918L;
                    if (c3626a != null) {
                        e(c3626a);
                    }
                    boolean z5 = this.f45995f.f45980b > 0;
                    if (z5 || !this.f45994e.f57890a.g()) {
                        p0.i iVar = this.u;
                        try {
                            iVar.g(this.f45994e, this.f46008v.y());
                            if (z5) {
                                A0 s6 = this.f45995f.s();
                                try {
                                    s6.n(s6.f45701t, new B.F(23, this.u));
                                    s6.G();
                                    Unit unit = Unit.INSTANCE;
                                    s6.e(true);
                                    this.f45991b.t();
                                    this.f45991b.h();
                                    iVar.c();
                                } catch (Throwable th2) {
                                    s6.e(false);
                                    throw th2;
                                }
                            }
                            iVar.b();
                            iVar.a();
                        } catch (Throwable th3) {
                            iVar.a();
                            throw th3;
                        }
                    }
                    C3507s c3507s = this.f46008v;
                    c3507s.getClass();
                    Trace.beginSection("Compose:Composer.dispose");
                    try {
                        c3507s.f45929b.s(c3507s);
                        c3507s.f45911E.clear();
                        c3507s.f45944s.clear();
                        c3507s.f45932e.f46528a.R();
                        c3507s.f45946v = null;
                        c3507s.f45928a.t();
                        Unit unit2 = Unit.INSTANCE;
                        Trace.endSection();
                    } catch (Throwable th4) {
                        Trace.endSection();
                        throw th4;
                    }
                }
                Unit unit3 = Unit.INSTANCE;
            } catch (Throwable th5) {
                throw th5;
            }
        }
        this.f45990a.t(this);
    }

    public final void n() {
        Object obj = C3474b.f45781a;
        AtomicReference atomicReference = this.f45992c;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (Intrinsics.areEqual(andSet, obj)) {
                AbstractC3508t.d("pending composition has not been applied");
                throw new KotlinNothingValueException();
            }
            if (andSet instanceof Set) {
                c((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                AbstractC3508t.d("corrupt pendingModifications drain: " + atomicReference);
                throw new KotlinNothingValueException();
            }
            for (Set set : (Set[]) andSet) {
                c(set, true);
            }
        }
    }

    public final void o() {
        AtomicReference atomicReference = this.f45992c;
        Object andSet = atomicReference.getAndSet(null);
        if (Intrinsics.areEqual(andSet, C3474b.f45781a)) {
            return;
        }
        if (andSet instanceof Set) {
            c((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                c(set, false);
            }
            return;
        }
        if (andSet == null) {
            AbstractC3508t.d("calling recordModificationsOf and applyChanges concurrently is not supported");
            throw new KotlinNothingValueException();
        }
        AbstractC3508t.d("corrupt pendingModifications drain: " + atomicReference);
        throw new KotlinNothingValueException();
    }

    public final void p() {
        kotlin.collections.u uVar = kotlin.collections.u.f50854a;
        AtomicReference atomicReference = this.f45992c;
        Object andSet = atomicReference.getAndSet(uVar);
        if (Intrinsics.areEqual(andSet, C3474b.f45781a) || andSet == null) {
            return;
        }
        if (andSet instanceof Set) {
            c((Set) andSet, false);
            return;
        }
        if (!(andSet instanceof Object[])) {
            AbstractC3508t.d("corrupt pendingModifications drain: " + atomicReference);
            throw new KotlinNothingValueException();
        }
        for (Set set : (Set[]) andSet) {
            c(set, false);
        }
    }

    public final void q() {
        int i10 = this.f46009w;
        if (i10 != 0) {
            AbstractC3491j0.b(i10 != 1 ? i10 != 2 ? i10 != 3 ? "" : "The composition is disposed" : "A previous pausable composition for this composition was cancelled. This composition must be disposed." : "The composition should be activated before setting content.");
        }
        if (this.f46004q == null) {
            return;
        }
        AbstractC3491j0.b("A pausable composition is in progress");
    }

    public final void r(ArrayList arrayList) {
        C5255M c5255m = this.f45994e;
        C3507s c3507s = this.f46008v;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((AbstractC3473a0) ((Pair) arrayList.get(i10)).getFirst()).getClass();
            if (!Intrinsics.areEqual(null, this)) {
                AbstractC3508t.c("Check failed");
                break;
            }
        }
        try {
            c3507s.getClass();
            try {
                c3507s.A(arrayList);
                c3507s.i();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                c3507s.a();
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                if (!c5255m.f57890a.g()) {
                    p0.i iVar = this.u;
                    try {
                        iVar.g(c5255m, c3507s.y());
                        iVar.b();
                        iVar.a();
                    } catch (Throwable th4) {
                        iVar.a();
                        throw th4;
                    }
                }
                throw th3;
            } catch (Throwable th5) {
                a();
                throw th5;
            }
        }
    }

    public final P s(C3497m0 c3497m0, Object obj) {
        C3513y c3513y;
        int i10 = c3497m0.f45844b;
        if ((i10 & 2) != 0) {
            c3497m0.f45844b = i10 | 4;
        }
        C3472a c3472a = c3497m0.f45845c;
        if (c3472a == null || !c3472a.a()) {
            return P.f45755a;
        }
        if (this.f45995f.t(c3472a)) {
            if (c3497m0.f45846d == null) {
                return P.f45755a;
            }
            P u = u(c3497m0, c3472a, obj);
            if (u != P.f45755a) {
                this.f46007t.g();
            }
            return u;
        }
        synchronized (this.f45993d) {
            c3513y = this.f46005r;
        }
        if (c3513y != null) {
            C3507s c3507s = c3513y.f46008v;
            if (c3507s.f45912F && c3507s.b0(c3497m0, obj)) {
                return P.f45758d;
            }
        }
        return P.f45755a;
    }

    public final void t() {
        C3513y c3513y;
        synchronized (this.f45993d) {
            try {
                for (Object obj : this.f45995f.f45981c) {
                    C3497m0 c3497m0 = obj instanceof C3497m0 ? (C3497m0) obj : null;
                    if (c3497m0 != null && (c3513y = c3497m0.f45843a) != null) {
                        c3513y.s(c3497m0, null);
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final P u(C3497m0 c3497m0, C3472a c3472a, Object obj) {
        C3513y c3513y;
        int i10;
        synchronized (this.f45993d) {
            try {
                C3513y c3513y2 = this.f46005r;
                if (c3513y2 != null) {
                    x0 x0Var = this.f45995f;
                    int i11 = this.f46006s;
                    if (x0Var.f45985g) {
                        AbstractC3508t.c("Writer is active");
                    }
                    if (i11 < 0 || i11 >= x0Var.f45980b) {
                        AbstractC3508t.c("Invalid group index");
                    }
                    if (x0Var.t(c3472a)) {
                        int i12 = x0Var.f45979a[(i11 * 5) + 3] + i11;
                        int i13 = c3472a.f45780a;
                        c3513y = (i11 <= i13 && i13 < i12) ? c3513y2 : null;
                    }
                    c3513y2 = null;
                }
                if (c3513y == null) {
                    C3507s c3507s = this.f46008v;
                    if (c3507s.f45912F && c3507s.b0(c3497m0, obj)) {
                        return P.f45758d;
                    }
                    if (obj == null) {
                        this.n.m(c3497m0, W.f45775e);
                    } else if (obj instanceof F) {
                        Object g8 = this.n.g(c3497m0);
                        if (g8 != null) {
                            if (g8 instanceof C5253K) {
                                C5253K c5253k = (C5253K) g8;
                                Object[] objArr = c5253k.f57877b;
                                long[] jArr = c5253k.f57876a;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i14 = 0;
                                    loop0: while (true) {
                                        long j10 = jArr[i14];
                                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i15 = 8;
                                            int i16 = 8 - ((~(i14 - length)) >>> 31);
                                            int i17 = 0;
                                            while (i17 < i16) {
                                                if ((j10 & 255) < 128) {
                                                    i10 = i15;
                                                    if (objArr[(i14 << 3) + i17] == W.f45775e) {
                                                        break loop0;
                                                    }
                                                } else {
                                                    i10 = i15;
                                                }
                                                j10 >>= i10;
                                                i17++;
                                                i15 = i10;
                                            }
                                            if (i16 != i15) {
                                                break;
                                            }
                                        }
                                        if (i14 == length) {
                                            break;
                                        }
                                        i14++;
                                    }
                                }
                            } else if (g8 == W.f45775e) {
                            }
                        }
                        Ol.l.j(this.n, c3497m0, obj);
                    } else {
                        this.n.m(c3497m0, W.f45775e);
                    }
                }
                if (c3513y != null) {
                    return c3513y.u(c3497m0, c3472a, obj);
                }
                this.f45990a.k(this);
                return this.f46008v.f45912F ? P.f45757c : P.f45756b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void v(Object obj) {
        Object g8 = this.f45996g.g(obj);
        if (g8 == null) {
            return;
        }
        boolean z5 = g8 instanceof C5253K;
        C5252J c5252j = this.m;
        if (!z5) {
            C3497m0 c3497m0 = (C3497m0) g8;
            if (c3497m0.c(obj) == P.f45758d) {
                Ol.l.j(c5252j, obj, c3497m0);
                return;
            }
            return;
        }
        C5253K c5253k = (C5253K) g8;
        Object[] objArr = c5253k.f57877b;
        long[] jArr = c5253k.f57876a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        C3497m0 c3497m02 = (C3497m0) objArr[(i10 << 3) + i12];
                        if (c3497m02.c(obj) == P.f45758d) {
                            Ol.l.j(c5252j, obj, c3497m02);
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean w(java.util.Set r19) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            boolean r2 = r1 instanceof j0.i
            y.J r3 = r0.f45999j
            y.J r4 = r0.f45996g
            r5 = 0
            r6 = 1
            if (r2 == 0) goto L5e
            j0.i r1 = (j0.i) r1
            y.K r1 = r1.f49746a
            java.lang.Object[] r2 = r1.f57877b
            long[] r1 = r1.f57876a
            int r7 = r1.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto L7b
            r8 = r5
        L1c:
            r9 = r1[r8]
            long r11 = ~r9
            r13 = 7
            long r11 = r11 << r13
            long r11 = r11 & r9
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto L59
            int r11 = r8 - r7
            int r11 = ~r11
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r13 = r5
        L36:
            if (r13 >= r11) goto L57
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r9
            r16 = 128(0x80, double:6.32E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L53
            int r14 = r8 << 3
            int r14 = r14 + r13
            r14 = r2[r14]
            boolean r15 = r4.c(r14)
            if (r15 != 0) goto L52
            boolean r14 = r3.c(r14)
            if (r14 == 0) goto L53
        L52:
            return r6
        L53:
            long r9 = r9 >> r12
            int r13 = r13 + 1
            goto L36
        L57:
            if (r11 != r12) goto L7b
        L59:
            if (r8 == r7) goto L7b
            int r8 = r8 + 1
            goto L1c
        L5e:
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L64:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L7b
            java.lang.Object r2 = r1.next()
            boolean r7 = r4.c(r2)
            if (r7 != 0) goto L7a
            boolean r2 = r3.c(r2)
            if (r2 == 0) goto L64
        L7a:
            return r6
        L7b:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: h0.C3513y.w(java.util.Set):boolean");
    }

    public final boolean x() {
        synchronized (this.f45993d) {
            C3483f0 c3483f0 = this.f46004q;
            boolean z5 = false;
            if (c3483f0 != null && c3483f0.f45805h.get() != EnumC3485g0.f45814e) {
                c3483f0.e();
                return false;
            }
            n();
            try {
                C5252J c5252j = this.n;
                this.n = Ol.l.q();
                try {
                    C3507s c3507s = this.f46008v;
                    K2.D d7 = this.f46003p;
                    i0.L l10 = c3507s.f45932e.f46528a;
                    if (!l10.T()) {
                        AbstractC3508t.c("Expected applyChanges() to have been called");
                    }
                    if (c5252j.f57874e > 0 || !c3507s.f45944s.isEmpty()) {
                        c3507s.f45922P = d7;
                        try {
                            c3507s.n(c5252j, null);
                            c3507s.f45922P = null;
                            z5 = l10.U();
                        } catch (Throwable th2) {
                            c3507s.f45922P = null;
                            throw th2;
                        }
                    }
                    if (!z5) {
                        o();
                    }
                    return z5;
                } catch (Throwable th3) {
                    this.n = c5252j;
                    throw th3;
                }
            } catch (Throwable th4) {
                try {
                    if (!this.f45994e.f57890a.g()) {
                        p0.i iVar = this.u;
                        try {
                            iVar.g(this.f45994e, this.f46008v.y());
                            iVar.b();
                            iVar.a();
                        } catch (Throwable th5) {
                            iVar.a();
                            throw th5;
                        }
                    }
                    throw th4;
                } catch (Throwable th6) {
                    a();
                    throw th6;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.util.Set[]] */
    public final void y(j0.i iVar) {
        j0.i iVar2;
        while (true) {
            Object obj = this.f45992c.get();
            if (obj == null || Intrinsics.areEqual(obj, C3474b.f45781a)) {
                iVar2 = iVar;
            } else if (obj instanceof Set) {
                iVar2 = new Set[]{obj, iVar};
            } else {
                if (!(obj instanceof Object[])) {
                    throw new IllegalStateException(("corrupt pendingModifications: " + this.f45992c).toString());
                }
                iVar2 = ArraysKt.V((Set[]) obj, iVar);
            }
            AtomicReference atomicReference = this.f45992c;
            while (!atomicReference.compareAndSet(obj, iVar2)) {
                if (atomicReference.get() != obj) {
                    break;
                }
            }
            if (obj == null) {
                synchronized (this.f45993d) {
                    o();
                    Unit unit = Unit.INSTANCE;
                }
                return;
            }
            return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void z(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h0.C3513y.z(java.lang.Object):void");
    }
}
