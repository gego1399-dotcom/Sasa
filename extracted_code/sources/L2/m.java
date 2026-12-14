package L2;

import B.V0;
import C2.P;
import F.S0;
import F2.InterfaceC0375h;
import F2.y;
import I2.W;
import android.os.SystemClock;
import c3.C1558b;
import ci.y0;
import d3.AbstractC2855f;
import d3.C2854e;
import d3.C2860k;
import d3.C2861l;
import d3.InterfaceC2859j;
import f3.t;
import hd.J;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import z2.E;

/* loaded from: classes3.dex */
public final class m implements InterfaceC2859j {

    /* renamed from: a, reason: collision with root package name */
    public final g3.q f9628a;

    /* renamed from: b, reason: collision with root package name */
    public final V0 f9629b;

    /* renamed from: c, reason: collision with root package name */
    public final int[] f9630c;

    /* renamed from: d, reason: collision with root package name */
    public final int f9631d;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC0375h f9632e;

    /* renamed from: f, reason: collision with root package name */
    public final long f9633f;

    /* renamed from: g, reason: collision with root package name */
    public final int f9634g;

    /* renamed from: h, reason: collision with root package name */
    public final p f9635h;

    /* renamed from: i, reason: collision with root package name */
    public final k[] f9636i;

    /* renamed from: j, reason: collision with root package name */
    public t f9637j;

    /* renamed from: k, reason: collision with root package name */
    public M2.c f9638k;

    /* renamed from: l, reason: collision with root package name */
    public int f9639l;
    public C1558b m;
    public boolean n;

    /* JADX WARN: Type inference failed for: r0v0, types: [L2.m, java.lang.Object] */
    public m(Dc.c cVar, g3.q qVar, M2.c cVar2, V0 v02, int i10, int[] iArr, t tVar, int i11, InterfaceC0375h interfaceC0375h, long j10, int i12, boolean z5, ArrayList arrayList, p pVar) {
        k[] kVarArr;
        int i13;
        androidx.media3.common.b bVar;
        M2.m mVar;
        k3.n nVar;
        C2854e c2854e;
        ?? obj = new Object();
        obj.f9628a = qVar;
        obj.f9638k = cVar2;
        obj.f9629b = v02;
        obj.f9630c = iArr;
        obj.f9637j = tVar;
        obj.f9631d = i11;
        obj.f9632e = interfaceC0375h;
        obj.f9639l = i10;
        obj.f9633f = j10;
        obj.f9634g = i12;
        p pVar2 = pVar;
        obj.f9635h = pVar2;
        long d7 = cVar2.d(i10);
        ArrayList h6 = obj.h();
        obj.f9636i = new k[tVar.length()];
        int i14 = 0;
        int i15 = 0;
        m mVar2 = obj;
        while (i15 < mVar2.f9636i.length) {
            M2.m mVar3 = (M2.m) h6.get(tVar.f(i15));
            M2.b J10 = v02.J(mVar3.f10111b);
            k[] kVarArr2 = mVar2.f9636i;
            M2.b bVar2 = J10 == null ? (M2.b) mVar3.f10111b.get(i14) : J10;
            androidx.media3.common.b bVar3 = mVar3.f10110a;
            cVar.getClass();
            String str = bVar3.m;
            if (!E.n(str)) {
                if (str != null && (str.startsWith("video/webm") || str.startsWith("audio/webm") || str.startsWith("application/webm") || str.startsWith("video/x-matroska") || str.startsWith("audio/x-matroska") || str.startsWith("application/x-matroska"))) {
                    i13 = i15;
                    mVar = mVar3;
                    bVar = bVar3;
                    kVarArr = kVarArr2;
                    nVar = new C3.g((io.sentry.util.g) cVar.f3498c, cVar.f3497b ? 1 : 3);
                } else if (Objects.equals(str, "image/jpeg")) {
                    nVar = new G3.a(1);
                } else if (Objects.equals(str, "image/png")) {
                    nVar = new G3.a(0, (byte) 0);
                } else {
                    int i16 = z5 ? 4 : 0;
                    kVarArr = kVarArr2;
                    i13 = i15;
                    bVar = bVar3;
                    int i17 = cVar.f3497b ? i16 : i16 | 32;
                    mVar = mVar3;
                    nVar = new E3.n((io.sentry.util.g) cVar.f3498c, i17, null, null, arrayList, pVar2);
                }
                c2854e = new C2854e(nVar, i11, bVar);
                long j11 = d7;
                kVarArr[i13] = new k(j11, mVar, bVar2, c2854e, 0L, mVar.c());
                i15 = i13 + 1;
                mVar2 = this;
                pVar2 = pVar;
                d7 = j11;
                i14 = 0;
            } else if (cVar.f3497b) {
                nVar = new H3.i(((io.sentry.util.g) cVar.f3498c).h(bVar3), bVar3);
            } else {
                c2854e = null;
                i13 = i15;
                mVar = mVar3;
                kVarArr = kVarArr2;
                long j112 = d7;
                kVarArr[i13] = new k(j112, mVar, bVar2, c2854e, 0L, mVar.c());
                i15 = i13 + 1;
                mVar2 = this;
                pVar2 = pVar;
                d7 = j112;
                i14 = 0;
            }
            i13 = i15;
            mVar = mVar3;
            bVar = bVar3;
            kVarArr = kVarArr2;
            c2854e = new C2854e(nVar, i11, bVar);
            long j1122 = d7;
            kVarArr[i13] = new k(j1122, mVar, bVar2, c2854e, 0L, mVar.c());
            i15 = i13 + 1;
            mVar2 = this;
            pVar2 = pVar;
            d7 = j1122;
            i14 = 0;
        }
    }

    @Override // d3.InterfaceC2859j
    public final void a() {
        C1558b c1558b = this.m;
        if (c1558b != null) {
            throw c1558b;
        }
        this.f9628a.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0049, code lost:
    
        if (r3 < (((r10.C() + r8) + r11) - 1)) goto L15;
     */
    @Override // d3.InterfaceC2859j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long b(long r20, I2.v0 r22) {
        /*
            r19 = this;
            r1 = r20
            r7 = r19
            L2.k[] r0 = r7.f9636i
            int r3 = r0.length
            r4 = 0
        L8:
            if (r4 >= r3) goto L60
            r5 = r0[r4]
            L2.j r6 = r5.f9623d
            long r8 = r5.f9625f
            L2.j r10 = r5.f9623d
            if (r6 == 0) goto L5b
            long r11 = r5.c()
            r13 = 0
            int r6 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r6 != 0) goto L1f
            goto L5b
        L1f:
            r10.getClass()
            long r3 = r5.f9624e
            long r3 = r10.m(r1, r3)
            long r3 = r3 + r8
            r13 = r3
            long r3 = r5.e(r13)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L54
            r15 = -1
            int r0 = (r11 > r15 ? 1 : (r11 == r15 ? 0 : -1))
            r15 = 1
            if (r0 == 0) goto L4b
            r10.getClass()
            long r17 = r10.C()
            long r17 = r17 + r8
            long r17 = r17 + r11
            long r17 = r17 - r15
            int r0 = (r13 > r17 ? 1 : (r13 == r17 ? 0 : -1))
            if (r0 >= 0) goto L54
        L4b:
            long r8 = r13 + r15
            long r5 = r5.e(r8)
        L51:
            r0 = r22
            goto L56
        L54:
            r5 = r3
            goto L51
        L56:
            long r0 = r0.a(r1, r3, r5)
            return r0
        L5b:
            int r4 = r4 + 1
            r1 = r20
            goto L8
        L60:
            return r20
        */
        throw new UnsupportedOperationException("Method not decompiled: L2.m.b(long, I2.v0):long");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d3.InterfaceC2859j
    public final void c(W w6, long j10, List list, Dc.c cVar) {
        long j11;
        long j12;
        List list2;
        d3.m mVar;
        k[] kVarArr;
        long j13;
        long j14;
        long j15;
        long j16;
        int i10;
        long j17;
        long k10;
        Object c2860k;
        long Q7;
        long k11;
        boolean z5;
        if (this.m != null) {
            return;
        }
        long j18 = w6.f7108a;
        long j19 = j10 - j18;
        long Q10 = P.Q(this.f9638k.b(this.f9639l).f10095b) + P.Q(this.f9638k.f10063a) + j10;
        int i11 = 0;
        p pVar = this.f9635h;
        if (pVar != null) {
            q qVar = pVar.f9654e;
            M2.c cVar2 = qVar.f9660f;
            j12 = -9223372036854775807L;
            e eVar = qVar.f9656b;
            if (!cVar2.f10066d) {
                j11 = j18;
                z5 = false;
            } else if (qVar.f9662h) {
                j11 = j18;
                z5 = true;
            } else {
                j11 = j18;
                Map.Entry ceilingEntry = qVar.f9659e.ceilingEntry(Long.valueOf(cVar2.f10070h));
                if (ceilingEntry == null || ((Long) ceilingEntry.getValue()).longValue() >= Q10) {
                    z5 = false;
                } else {
                    long longValue = ((Long) ceilingEntry.getKey()).longValue();
                    i iVar = eVar.f9574a;
                    long j20 = iVar.f9600M;
                    if (j20 == -9223372036854775807L || j20 < longValue) {
                        iVar.f9600M = longValue;
                    }
                    z5 = true;
                }
                if (z5 && qVar.f9661g) {
                    qVar.f9662h = true;
                    qVar.f9661g = false;
                    i iVar2 = eVar.f9574a;
                    iVar2.f9591D.removeCallbacks(iVar2.f9616w);
                    iVar2.D();
                }
            }
            if (z5) {
                return;
            }
        } else {
            j11 = j18;
            j12 = -9223372036854775807L;
        }
        long Q11 = P.Q(P.D(this.f9633f));
        M2.c cVar3 = this.f9638k;
        long j21 = cVar3.f10063a;
        long Q12 = j21 == j12 ? j12 : Q11 - P.Q(j21 + cVar3.b(this.f9639l).f10095b);
        if (list.isEmpty()) {
            list2 = list;
            mVar = null;
        } else {
            list2 = list;
            mVar = (d3.m) list2.get(list.size() - 1);
        }
        int length = this.f9637j.length();
        d3.n[] nVarArr = new d3.n[length];
        int i12 = 0;
        while (true) {
            kVarArr = this.f9636i;
            if (i12 >= length) {
                break;
            }
            k kVar = kVarArr[i12];
            int i13 = i11;
            j jVar = kVar.f9623d;
            long j22 = Q12;
            long j23 = kVar.f9625f;
            long j24 = kVar.f9624e;
            y0 y0Var = d3.n.f41810v0;
            if (jVar == null) {
                nVarArr[i12] = y0Var;
            } else {
                jVar.getClass();
                long g8 = jVar.g(j24, Q11) + j23;
                long b7 = kVar.b(Q11);
                if (mVar != null) {
                    k11 = mVar.a();
                } else {
                    j jVar2 = kVar.f9623d;
                    jVar2.getClass();
                    k11 = P.k(jVar2.m(j10, j24) + j23, g8, b7);
                }
                long j25 = k11;
                if (j25 < g8) {
                    nVarArr[i12] = y0Var;
                } else {
                    nVarArr[i12] = new l(i(i12), j25, b7);
                }
            }
            i12++;
            i11 = i13;
            Q12 = j22;
        }
        long j26 = Q12;
        int i14 = i11;
        if (!this.f9638k.f10066d || kVarArr[i14].c() == 0) {
            j13 = j19;
            j14 = 0;
            j15 = j12;
        } else {
            long d7 = kVarArr[i14].d(kVarArr[i14].b(Q11));
            M2.c cVar4 = this.f9638k;
            long j27 = cVar4.f10063a;
            if (j27 == j12) {
                j13 = j19;
                Q7 = j12;
            } else {
                j13 = j19;
                Q7 = Q11 - P.Q(j27 + cVar4.b(this.f9639l).f10095b);
            }
            long min = Math.min(Q7, d7) - j11;
            j14 = 0;
            j15 = Math.max(0L, min);
        }
        long j28 = j14;
        this.f9637j.b(j11, j13, j15, list2, nVarArr);
        int d8 = this.f9637j.d();
        SystemClock.elapsedRealtime();
        k i15 = i(d8);
        long j29 = i15.f9624e;
        long j30 = i15.f9625f;
        j jVar3 = i15.f9623d;
        M2.b bVar = i15.f9622c;
        C2854e c2854e = i15.f9620a;
        M2.m mVar2 = i15.f9621b;
        if (c2854e != null) {
            i10 = 1;
            M2.j jVar4 = c2854e.f41763j == null ? mVar2.f10114e : null;
            j16 = j30;
            M2.j d10 = jVar3 == null ? mVar2.d() : null;
            if (jVar4 != null || d10 != null) {
                androidx.media3.common.b s6 = this.f9637j.s();
                int t9 = this.f9637j.t();
                Object j31 = this.f9637j.j();
                if (jVar4 != null) {
                    M2.j a2 = jVar4.a(d10, bVar.f10059a);
                    if (a2 != null) {
                        jVar4 = a2;
                    }
                } else {
                    d10.getClass();
                    jVar4 = d10;
                }
                cVar.f3498c = new C2861l(this.f9632e, io.sentry.config.a.t(mVar2, bVar.f10059a, jVar4, i14), s6, t9, j31, i15.f9620a);
                return;
            }
        } else {
            j16 = j30;
            i10 = 1;
        }
        M2.c cVar5 = this.f9638k;
        int i16 = (cVar5.f10066d && this.f9639l == cVar5.m.size() + (-1)) ? i10 : i14;
        boolean z6 = (i16 == 0 || j29 != j12) ? i10 : i14;
        if (i15.c() == j28) {
            cVar.f3497b = z6;
            return;
        }
        jVar3.getClass();
        long g9 = jVar3.g(j29, Q11) + j16;
        long b8 = i15.b(Q11);
        boolean z10 = z6;
        if (i16 != 0) {
            long d11 = i15.d(b8);
            z10 = (z6 ? 1 : 0) & ((d11 - i15.e(b8)) + d11 >= j29 ? i10 : i14);
        }
        if (mVar != null) {
            k10 = mVar.a();
            j17 = b8;
        } else {
            jVar3.getClass();
            j17 = b8;
            k10 = P.k(jVar3.m(j10, j29) + j16, g9, j17);
        }
        long j32 = k10;
        if (j32 < g9) {
            this.m = new C1558b();
            return;
        }
        if (j32 > j17 || (this.n && j32 >= j17)) {
            cVar.f3497b = z10;
            return;
        }
        if (z10 != 0 && i15.e(j32) >= j29) {
            cVar.f3497b = i10;
            return;
        }
        int min2 = (int) Math.min(this.f9634g, (j17 - j32) + 1);
        int i17 = 1;
        if (j29 != j12) {
            while (min2 > 1 && i15.e((min2 + j32) - 1) >= j29) {
                min2--;
            }
        }
        long j33 = list.isEmpty() ? j10 : j12;
        androidx.media3.common.b s10 = this.f9637j.s();
        int t10 = this.f9637j.t();
        Object j34 = this.f9637j.j();
        long e10 = i15.e(j32);
        jVar3.getClass();
        M2.j i18 = jVar3.i(j32 - j16);
        InterfaceC0375h interfaceC0375h = this.f9632e;
        if (c2854e == null) {
            c2860k = new d3.o(interfaceC0375h, io.sentry.config.a.t(mVar2, bVar.f10059a, i18, i15.f(j32, j26) ? 0 : 8), s10, t10, j34, e10, i15.d(j32), j32, this.f9631d, s10);
        } else {
            M2.j jVar5 = i18;
            int i19 = 1;
            while (i17 < min2) {
                int i20 = min2;
                jVar3.getClass();
                M2.j a10 = jVar5.a(jVar3.i((j32 + i17) - j16), bVar.f10059a);
                if (a10 == null) {
                    break;
                }
                i19++;
                i17++;
                jVar5 = a10;
                min2 = i20;
            }
            long j35 = (j32 + i19) - 1;
            long d12 = i15.d(j35);
            long j36 = (j29 == j12 || j29 > d12) ? j12 : j29;
            F2.l t11 = io.sentry.config.a.t(mVar2, bVar.f10059a, jVar5, i15.f(j35, j26) ? 0 : 8);
            long j37 = -mVar2.f10112c;
            if (E.m(s10.n)) {
                j37 += e10;
            }
            c2860k = new C2860k(interfaceC0375h, t11, s10, t10, j34, e10, d12, j33, j36, j32, i19, j37, i15.f9620a);
        }
        cVar.f3498c = c2860k;
    }

    @Override // d3.InterfaceC2859j
    public final boolean d(long j10, AbstractC2855f abstractC2855f, List list) {
        if (this.m != null) {
            return false;
        }
        return this.f9637j.m(j10, abstractC2855f, list);
    }

    @Override // d3.InterfaceC2859j
    public final boolean e(AbstractC2855f abstractC2855f, boolean z5, C3.h hVar, x5.f fVar) {
        long j10;
        if (z5) {
            p pVar = this.f9635h;
            if (pVar != null) {
                long j11 = pVar.f9653d;
                boolean z6 = j11 != -9223372036854775807L && j11 < abstractC2855f.f41770g;
                q qVar = pVar.f9654e;
                if (qVar.f9660f.f10066d) {
                    if (!qVar.f9662h) {
                        if (z6) {
                            if (qVar.f9661g) {
                                qVar.f9662h = true;
                                qVar.f9661g = false;
                                i iVar = qVar.f9656b.f9574a;
                                iVar.f9591D.removeCallbacks(iVar.f9616w);
                                iVar.D();
                                return true;
                            }
                        }
                    }
                    return true;
                }
            }
            boolean z10 = this.f9638k.f10066d;
            k[] kVarArr = this.f9636i;
            if (!z10 && (abstractC2855f instanceof d3.m)) {
                IOException iOException = (IOException) hVar.f2541c;
                if ((iOException instanceof y) && ((y) iOException).f4887c == 404) {
                    k kVar = kVarArr[this.f9637j.c(abstractC2855f.f41767d)];
                    long c2 = kVar.c();
                    if (c2 != -1 && c2 != 0) {
                        j jVar = kVar.f9623d;
                        jVar.getClass();
                        if (((d3.m) abstractC2855f).a() > ((jVar.C() + kVar.f9625f) + c2) - 1) {
                            this.n = true;
                            return true;
                        }
                    }
                }
            }
            k kVar2 = kVarArr[this.f9637j.c(abstractC2855f.f41767d)];
            M2.m mVar = kVar2.f9621b;
            M2.b bVar = kVar2.f9622c;
            J j12 = mVar.f10111b;
            V0 v02 = this.f9629b;
            M2.b J10 = v02.J(j12);
            if (J10 == null || bVar.equals(J10)) {
                t tVar = this.f9637j;
                J j13 = kVar2.f9621b.f10111b;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                int length = tVar.length();
                int i10 = 0;
                for (int i11 = 0; i11 < length; i11++) {
                    if (tVar.a(i11, elapsedRealtime)) {
                        i10++;
                    }
                }
                HashSet hashSet = new HashSet();
                for (int i12 = 0; i12 < j13.size(); i12++) {
                    hashSet.add(Integer.valueOf(((M2.b) j13.get(i12)).f10061c));
                }
                int size = hashSet.size();
                HashSet hashSet2 = new HashSet();
                ArrayList e10 = v02.e(j13);
                for (int i13 = 0; i13 < e10.size(); i13++) {
                    hashSet2.add(Integer.valueOf(((M2.b) e10.get(i13)).f10061c));
                }
                g3.h hVar2 = new g3.h(size, size - hashSet2.size(), length, i10);
                if (hVar2.a(2) || hVar2.a(1)) {
                    fVar.getClass();
                    S3.f f6 = x5.f.f(hVar2, hVar);
                    if (f6 != null) {
                        long j14 = f6.f14989a;
                        int i14 = f6.f14990b;
                        if (hVar2.a(i14)) {
                            if (i14 == 2) {
                                t tVar2 = this.f9637j;
                                return tVar2.h(tVar2.c(abstractC2855f.f41767d), j14);
                            }
                            if (i14 == 1) {
                                long elapsedRealtime2 = SystemClock.elapsedRealtime() + j14;
                                String str = bVar.f10060b;
                                HashMap hashMap = (HashMap) v02.f1080e;
                                if (hashMap.containsKey(str)) {
                                    Long l10 = (Long) hashMap.get(str);
                                    String str2 = P.f2293a;
                                    j10 = Math.max(elapsedRealtime2, l10.longValue());
                                } else {
                                    j10 = elapsedRealtime2;
                                }
                                hashMap.put(str, Long.valueOf(j10));
                                int i15 = bVar.f10061c;
                                if (i15 != Integer.MIN_VALUE) {
                                    Integer valueOf = Integer.valueOf(i15);
                                    HashMap hashMap2 = (HashMap) v02.f1077b;
                                    if (hashMap2.containsKey(valueOf)) {
                                        Long l11 = (Long) hashMap2.get(valueOf);
                                        String str3 = P.f2293a;
                                        elapsedRealtime2 = Math.max(elapsedRealtime2, l11.longValue());
                                    }
                                    hashMap2.put(valueOf, Long.valueOf(elapsedRealtime2));
                                }
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // d3.InterfaceC2859j
    public final int f(long j10, List list) {
        return (this.m != null || this.f9637j.length() < 2) ? list.size() : this.f9637j.q(j10, list);
    }

    @Override // d3.InterfaceC2859j
    public final void g(AbstractC2855f abstractC2855f) {
        if (abstractC2855f instanceof C2861l) {
            int c2 = this.f9637j.c(((C2861l) abstractC2855f).f41767d);
            k[] kVarArr = this.f9636i;
            k kVar = kVarArr[c2];
            if (kVar.f9623d == null) {
                C2854e c2854e = kVar.f9620a;
                c2854e.getClass();
                k3.j a2 = c2854e.a();
                if (a2 != null) {
                    M2.m mVar = kVar.f9621b;
                    kVarArr[c2] = new k(kVar.f9624e, mVar, kVar.f9622c, kVar.f9620a, kVar.f9625f, new S0(a2, mVar.f10112c, 1));
                }
            }
        }
        p pVar = this.f9635h;
        if (pVar != null) {
            long j10 = pVar.f9653d;
            if (j10 == -9223372036854775807L || abstractC2855f.f41771h > j10) {
                pVar.f9653d = abstractC2855f.f41771h;
            }
            pVar.f9654e.f9661g = true;
        }
    }

    public final ArrayList h() {
        List list = this.f9638k.b(this.f9639l).f10096c;
        ArrayList arrayList = new ArrayList();
        for (int i10 : this.f9630c) {
            arrayList.addAll(((M2.a) list.get(i10)).f10055c);
        }
        return arrayList;
    }

    public final k i(int i10) {
        k[] kVarArr = this.f9636i;
        k kVar = kVarArr[i10];
        M2.b J10 = this.f9629b.J(kVar.f9621b.f10111b);
        if (J10 == null || J10.equals(kVar.f9622c)) {
            return kVar;
        }
        k kVar2 = new k(kVar.f9624e, kVar.f9621b, J10, kVar.f9620a, kVar.f9625f, kVar.f9623d);
        kVarArr[i10] = kVar2;
        return kVar2;
    }

    @Override // d3.InterfaceC2859j
    public final void release() {
        for (k kVar : this.f9636i) {
            C2854e c2854e = kVar.f9620a;
            if (c2854e != null) {
                c2854e.f41754a.release();
            }
        }
    }
}
