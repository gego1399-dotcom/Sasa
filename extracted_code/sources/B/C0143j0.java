package B;

import V3.C0983m;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import dl.C3056n;
import h0.C3474b;
import h0.InterfaceC3475b0;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import nl.AbstractC4453d;
import nl.C4452c;
import y.C5248F;

/* renamed from: B.j0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0143j0 extends O0 {

    /* renamed from: r, reason: collision with root package name */
    public static final C0152o f1200r = new C0152o(BitmapDescriptorFactory.HUE_RED);

    /* renamed from: s, reason: collision with root package name */
    public static final C0152o f1201s = new C0152o(1.0f);

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC3475b0 f1202b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC3475b0 f1203c;

    /* renamed from: d, reason: collision with root package name */
    public Object f1204d;

    /* renamed from: e, reason: collision with root package name */
    public I0 f1205e;

    /* renamed from: f, reason: collision with root package name */
    public long f1206f;

    /* renamed from: g, reason: collision with root package name */
    public final I f1207g;

    /* renamed from: h, reason: collision with root package name */
    public final h0.C0 f1208h;

    /* renamed from: i, reason: collision with root package name */
    public C3056n f1209i;

    /* renamed from: j, reason: collision with root package name */
    public final C4452c f1210j;

    /* renamed from: k, reason: collision with root package name */
    public final W f1211k;

    /* renamed from: l, reason: collision with root package name */
    public long f1212l;
    public final C5248F m;
    public C0125a0 n;

    /* renamed from: o, reason: collision with root package name */
    public final Z f1213o;

    /* renamed from: p, reason: collision with root package name */
    public float f1214p;

    /* renamed from: q, reason: collision with root package name */
    public final Z f1215q;

    /* JADX WARN: Type inference failed for: r3v7, types: [B.Z] */
    /* JADX WARN: Type inference failed for: r3v8, types: [B.Z] */
    public C0143j0(C0983m c0983m) {
        super(0);
        this.f1202b = androidx.compose.runtime.d.j(c0983m);
        this.f1203c = androidx.compose.runtime.d.j(c0983m);
        this.f1204d = c0983m;
        this.f1207g = new I(1, this);
        this.f1208h = androidx.compose.runtime.d.f(BitmapDescriptorFactory.HUE_RED);
        this.f1210j = AbstractC4453d.a();
        this.f1211k = new W();
        this.f1212l = Long.MIN_VALUE;
        this.m = new C5248F();
        final int i10 = 0;
        this.f1213o = new Function1(this) { // from class: B.Z

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C0143j0 f1103b;

            {
                this.f1103b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Long l10 = (Long) obj;
                switch (i10) {
                    case 0:
                        this.f1103b.f1212l = l10.longValue();
                        break;
                    default:
                        long longValue = l10.longValue();
                        C0143j0 c0143j0 = this.f1103b;
                        long j10 = longValue - c0143j0.f1212l;
                        c0143j0.f1212l = longValue;
                        long S6 = Mj.a.S(j10 / c0143j0.f1214p);
                        C5248F c5248f = c0143j0.m;
                        if (c5248f.e()) {
                            Object[] objArr = c5248f.f57893a;
                            int i11 = c5248f.f57894b;
                            int i12 = 0;
                            for (int i13 = 0; i13 < i11; i13++) {
                                C0125a0 c0125a0 = (C0125a0) objArr[i13];
                                C0143j0.i3(c0125a0, S6);
                                c0125a0.f1111c = true;
                            }
                            I0 i02 = c0143j0.f1205e;
                            if (i02 != null) {
                                i02.p();
                            }
                            int i14 = c5248f.f57894b;
                            Object[] objArr2 = c5248f.f57893a;
                            Qj.g U12 = androidx.room.I.U1(0, i14);
                            int i15 = U12.f12957a;
                            int i16 = U12.f12958b;
                            if (i15 <= i16) {
                                while (true) {
                                    objArr2[i15 - i12] = objArr2[i15];
                                    if (((C0125a0) objArr2[i15]).f1111c) {
                                        i12++;
                                    }
                                    if (i15 != i16) {
                                        i15++;
                                    }
                                }
                            }
                            ArraysKt.E(i14 - i12, i14, null, objArr2);
                            c5248f.f57894b -= i12;
                        }
                        C0125a0 c0125a02 = c0143j0.n;
                        if (c0125a02 != null) {
                            c0125a02.f1115g = c0143j0.f1206f;
                            C0143j0.i3(c0125a02, S6);
                            c0143j0.l3(c0125a02.f1112d);
                            if (c0125a02.f1112d == 1.0f) {
                                c0143j0.n = null;
                            }
                            c0143j0.k3();
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        };
        final int i11 = 1;
        this.f1215q = new Function1(this) { // from class: B.Z

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C0143j0 f1103b;

            {
                this.f1103b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Long l10 = (Long) obj;
                switch (i11) {
                    case 0:
                        this.f1103b.f1212l = l10.longValue();
                        break;
                    default:
                        long longValue = l10.longValue();
                        C0143j0 c0143j0 = this.f1103b;
                        long j10 = longValue - c0143j0.f1212l;
                        c0143j0.f1212l = longValue;
                        long S6 = Mj.a.S(j10 / c0143j0.f1214p);
                        C5248F c5248f = c0143j0.m;
                        if (c5248f.e()) {
                            Object[] objArr = c5248f.f57893a;
                            int i112 = c5248f.f57894b;
                            int i12 = 0;
                            for (int i13 = 0; i13 < i112; i13++) {
                                C0125a0 c0125a0 = (C0125a0) objArr[i13];
                                C0143j0.i3(c0125a0, S6);
                                c0125a0.f1111c = true;
                            }
                            I0 i02 = c0143j0.f1205e;
                            if (i02 != null) {
                                i02.p();
                            }
                            int i14 = c5248f.f57894b;
                            Object[] objArr2 = c5248f.f57893a;
                            Qj.g U12 = androidx.room.I.U1(0, i14);
                            int i15 = U12.f12957a;
                            int i16 = U12.f12958b;
                            if (i15 <= i16) {
                                while (true) {
                                    objArr2[i15 - i12] = objArr2[i15];
                                    if (((C0125a0) objArr2[i15]).f1111c) {
                                        i12++;
                                    }
                                    if (i15 != i16) {
                                        i15++;
                                    }
                                }
                            }
                            ArraysKt.E(i14 - i12, i14, null, objArr2);
                            c5248f.f57894b -= i12;
                        }
                        C0125a0 c0125a02 = c0143j0.n;
                        if (c0125a02 != null) {
                            c0125a02.f1115g = c0143j0.f1206f;
                            C0143j0.i3(c0125a02, S6);
                            c0143j0.l3(c0125a02.f1112d);
                            if (c0125a02.f1112d == 1.0f) {
                                c0143j0.n = null;
                            }
                            c0143j0.k3();
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        };
    }

    public static final void b3(C0143j0 c0143j0) {
        I0 i02 = c0143j0.f1205e;
        if (i02 == null) {
            return;
        }
        C0125a0 c0125a0 = c0143j0.n;
        if (c0125a0 == null) {
            if (c0143j0.f1206f <= 0 || c0143j0.h3() == 1.0f || Intrinsics.areEqual(((h0.H0) c0143j0.f1203c).getValue(), ((h0.H0) c0143j0.f1202b).getValue())) {
                c0125a0 = null;
            } else {
                c0125a0 = new C0125a0();
                c0125a0.f1112d = c0143j0.h3();
                long j10 = c0143j0.f1206f;
                c0125a0.f1115g = j10;
                c0125a0.f1116h = Mj.a.S((1.0d - c0143j0.h3()) * j10);
                c0125a0.f1113e.e(c0143j0.h3(), 0);
            }
        }
        if (c0125a0 != null) {
            c0125a0.f1115g = c0143j0.f1206f;
            c0143j0.m.g(c0125a0);
            i02.n(c0125a0);
        }
        c0143j0.n = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0074, code lost:
    
        if (h0.C3474b.m(r1.getContext()).k(r11, r1) == r2) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c3(B.C0143j0 r10, Cj.c r11) {
        /*
            y.F r0 = r10.m
            boolean r1 = r11 instanceof B.C0131d0
            if (r1 == 0) goto L15
            r1 = r11
            B.d0 r1 = (B.C0131d0) r1
            int r2 = r1.f1164l
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f1164l = r2
            goto L1a
        L15:
            B.d0 r1 = new B.d0
            r1.<init>(r10, r11)
        L1a:
            java.lang.Object r11 = r1.f1162j
            java.lang.Object r2 = Bj.h.getCOROUTINE_SUSPENDED()
            int r3 = r1.f1164l
            r4 = 2
            r5 = 1
            r6 = -9223372036854775808
            if (r3 == 0) goto L39
            if (r3 == r5) goto L35
            if (r3 != r4) goto L2d
            goto L35
        L2d:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L35:
            kotlin.ResultKt.a(r11)
            goto L77
        L39:
            kotlin.ResultKt.a(r11)
            boolean r11 = r0.d()
            if (r11 == 0) goto L49
            B.a0 r11 = r10.n
            if (r11 != 0) goto L49
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        L49:
            Aj.k r11 = r1.getContext()
            float r11 = B.AbstractC0168w0.g(r11)
            r3 = 0
            int r11 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r11 != 0) goto L5e
            r10.g3()
            r10.f1212l = r6
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        L5e:
            long r8 = r10.f1212l
            int r11 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r11 != 0) goto L77
            B.Z r11 = r10.f1213o
            r1.f1164l = r5
            Aj.k r3 = r1.getContext()
            h0.X r3 = h0.C3474b.m(r3)
            java.lang.Object r11 = r3.k(r11, r1)
            if (r11 != r2) goto L77
            goto L8f
        L77:
            boolean r11 = r0.e()
            if (r11 != 0) goto L87
            B.a0 r11 = r10.n
            if (r11 == 0) goto L82
            goto L87
        L82:
            r10.f1212l = r6
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        L87:
            r1.f1164l = r4
            java.lang.Object r11 = r10.f3(r1)
            if (r11 != r2) goto L77
        L8f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: B.C0143j0.c3(B.j0, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0052, code lost:
    
        if (r0.a(r1) == r2) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d3(B.C0143j0 r7, Cj.c r8) {
        /*
            nl.c r0 = r7.f1210j
            boolean r1 = r8 instanceof B.C0139h0
            if (r1 == 0) goto L15
            r1 = r8
            B.h0 r1 = (B.C0139h0) r1
            int r2 = r1.m
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.m = r2
            goto L1a
        L15:
            B.h0 r1 = new B.h0
            r1.<init>(r7, r8)
        L1a:
            java.lang.Object r8 = r1.f1192k
            java.lang.Object r2 = Bj.h.getCOROUTINE_SUSPENDED()
            int r3 = r1.m
            r4 = 2
            r5 = 1
            if (r3 == 0) goto L3f
            if (r3 == r5) goto L38
            if (r3 != r4) goto L30
            java.lang.Object r0 = r1.f1191j
            kotlin.ResultKt.a(r8)
            goto L78
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L38:
            java.lang.Object r3 = r1.f1191j
            kotlin.ResultKt.a(r8)
            r8 = r3
            goto L55
        L3f:
            kotlin.ResultKt.a(r8)
            h0.b0 r8 = r7.f1202b
            h0.H0 r8 = (h0.H0) r8
            java.lang.Object r8 = r8.getValue()
            r1.f1191j = r8
            r1.m = r5
            java.lang.Object r3 = r0.a(r1)
            if (r3 != r2) goto L55
            goto L74
        L55:
            r1.f1191j = r8
            r1.m = r4
            dl.n r3 = new dl.n
            kotlin.coroutines.Continuation r1 = Bj.g.intercepted(r1)
            r3.<init>(r5, r1)
            r3.s()
            r7.f1209i = r3
            r1 = 0
            r0.c(r1)
            java.lang.Object r0 = r3.r()
            Bj.h.getCOROUTINE_SUSPENDED()
            if (r0 != r2) goto L75
        L74:
            return r2
        L75:
            r6 = r0
            r0 = r8
            r8 = r6
        L78:
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)
            if (r8 == 0) goto L81
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L81:
            r0 = -9223372036854775808
            r7.f1212l = r0
            java.util.concurrent.CancellationException r7 = new java.util.concurrent.CancellationException
            java.lang.String r8 = "targetState while waiting for composition"
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: B.C0143j0.d3(B.j0, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0052, code lost:
    
        if (r0.a(r1) == r2) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object e3(B.C0143j0 r8, Cj.c r9) {
        /*
            nl.c r0 = r8.f1210j
            boolean r1 = r9 instanceof B.C0141i0
            if (r1 == 0) goto L15
            r1 = r9
            B.i0 r1 = (B.C0141i0) r1
            int r2 = r1.m
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.m = r2
            goto L1a
        L15:
            B.i0 r1 = new B.i0
            r1.<init>(r8, r9)
        L1a:
            java.lang.Object r9 = r1.f1195k
            java.lang.Object r2 = Bj.h.getCOROUTINE_SUSPENDED()
            int r3 = r1.m
            r4 = 2
            r5 = 1
            if (r3 == 0) goto L3f
            if (r3 == r5) goto L38
            if (r3 != r4) goto L30
            java.lang.Object r0 = r1.f1194j
            kotlin.ResultKt.a(r9)
            goto L84
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L38:
            java.lang.Object r3 = r1.f1194j
            kotlin.ResultKt.a(r9)
            r9 = r3
            goto L55
        L3f:
            kotlin.ResultKt.a(r9)
            h0.b0 r9 = r8.f1202b
            h0.H0 r9 = (h0.H0) r9
            java.lang.Object r9 = r9.getValue()
            r1.f1194j = r9
            r1.m = r5
            java.lang.Object r3 = r0.a(r1)
            if (r3 != r2) goto L55
            goto L80
        L55:
            java.lang.Object r3 = r8.f1204d
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r3)
            r6 = 0
            if (r3 == 0) goto L62
            r0.c(r6)
            goto L8a
        L62:
            r1.f1194j = r9
            r1.m = r4
            dl.n r3 = new dl.n
            kotlin.coroutines.Continuation r1 = Bj.g.intercepted(r1)
            r3.<init>(r5, r1)
            r3.s()
            r8.f1209i = r3
            r0.c(r6)
            java.lang.Object r0 = r3.r()
            Bj.h.getCOROUTINE_SUSPENDED()
            if (r0 != r2) goto L81
        L80:
            return r2
        L81:
            r7 = r0
            r0 = r9
            r9 = r7
        L84:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r0)
            if (r1 == 0) goto L8d
        L8a:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L8d:
            r1 = -9223372036854775808
            r8.f1212l = r1
            java.util.concurrent.CancellationException r8 = new java.util.concurrent.CancellationException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "snapTo() was canceled because state was changed to "
            r1.<init>(r2)
            r1.append(r9)
            java.lang.String r9 = " instead of "
            r1.append(r9)
            r1.append(r0)
            java.lang.String r9 = r1.toString()
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: B.C0143j0.e3(B.j0, Cj.c):java.lang.Object");
    }

    public static void i3(C0125a0 c0125a0, long j10) {
        long j11 = c0125a0.f1109a;
        C0152o c0152o = c0125a0.f1113e;
        long j12 = j11 + j10;
        c0125a0.f1109a = j12;
        long j13 = c0125a0.f1116h;
        if (j12 >= j13) {
            c0125a0.f1112d = 1.0f;
            return;
        }
        U0 u02 = c0125a0.f1110b;
        if (u02 == null) {
            float f6 = j12 / j13;
            c0125a0.f1112d = (f6 * 1.0f) + ((1 - f6) * c0152o.a(0));
            return;
        }
        C0152o c0152o2 = c0125a0.f1114f;
        if (c0152o2 == null) {
            c0152o2 = f1200r;
        }
        c0125a0.f1112d = androidx.room.I.T(((C0152o) u02.s(j12, c0152o, f1201s, c0152o2)).a(0), BitmapDescriptorFactory.HUE_RED, 1.0f);
    }

    @Override // B.O0
    public final Object C2() {
        return ((h0.H0) this.f1203c).getValue();
    }

    @Override // B.O0
    public final Object D2() {
        return ((h0.H0) this.f1202b).getValue();
    }

    @Override // B.O0
    public final void G2(Object obj) {
        ((h0.H0) this.f1203c).setValue(obj);
    }

    @Override // B.O0
    public final void H2(I0 i02) {
        I0 i03 = this.f1205e;
        if (i03 != null && !Intrinsics.areEqual(i02, i03)) {
            X.b("An instance of SeekableTransitionState has been used in different Transitions. Previous instance: " + this.f1205e + ", new instance: " + i02);
        }
        this.f1205e = i02;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // B.O0
    public final void I2() {
        this.f1205e = null;
        ((r0.t) N0.f1056b.getValue()).b(this);
    }

    public final Object f3(Cj.c cVar) {
        float g8 = AbstractC0168w0.g(cVar.getContext());
        if (g8 <= BitmapDescriptorFactory.HUE_RED) {
            g3();
            return Unit.INSTANCE;
        }
        this.f1214p = g8;
        Object k10 = C3474b.m(cVar.getContext()).k(this.f1215q, cVar);
        return k10 == Bj.h.getCOROUTINE_SUSPENDED() ? k10 : Unit.INSTANCE;
    }

    public final void g3() {
        I0 i02 = this.f1205e;
        if (i02 != null) {
            i02.c();
        }
        this.m.i();
        if (this.n != null) {
            this.n = null;
            l3(1.0f);
            k3();
        }
    }

    public final float h3() {
        return this.f1208h.e();
    }

    public final Object j3(float f6, Object obj, Cj.i iVar) {
        if (BitmapDescriptorFactory.HUE_RED > f6 || f6 > 1.0f) {
            X.a("Expecting fraction between 0 and 1. Got " + f6);
        }
        I0 i02 = this.f1205e;
        if (i02 == null) {
            return Unit.INSTANCE;
        }
        Object a2 = W.a(this.f1211k, new C0137g0(obj, ((h0.H0) this.f1202b).getValue(), this, i02, f6, null), iVar);
        return a2 == Bj.h.getCOROUTINE_SUSPENDED() ? a2 : Unit.INSTANCE;
    }

    public final void k3() {
        I0 i02 = this.f1205e;
        if (i02 == null) {
            return;
        }
        i02.m(Mj.a.S(h3() * ((Number) i02.f1026l.getValue()).longValue()));
    }

    public final void l3(float f6) {
        this.f1208h.g(f6);
    }
}
