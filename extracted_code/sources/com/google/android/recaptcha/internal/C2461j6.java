package com.google.android.recaptcha.internal;

import A0.C0065i;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

/* renamed from: com.google.android.recaptcha.internal.j6, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2461j6 implements H1 {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ C2461j6 f32442b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ C2461j6 f32443c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ C2461j6 f32444d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ C2461j6 f32445e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ C2461j6 f32446f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ C2461j6 f32447g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ C2461j6 f32448h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ C2461j6 f32449i;

    /* renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ C2461j6 f32450j;

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ C2461j6 f32451k;

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ C2461j6 f32452l;
    public static final /* synthetic */ C2461j6 m;
    public static final /* synthetic */ C2461j6 n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ C2461j6 f32453o;

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ C2461j6 f32454p;

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ C2461j6 f32455q;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32456a;

    static {
        int i10 = (((((~386839851) & 502322068) | 1879579667) + ((386839851 & 1341449093) | 1376723995)) - (-1804183289)) ^ (2118801173 % 1119399015);
        int i11 = (((((~310242589) & 1847460522) | 916960512) + ((310242589 & 1486357226) | 346393668)) - 2000278179) ^ (2125023787 % 550804899);
        int i12 = (((((~2025251990) & 688917531) | 1994836270) + ((2025251990 & 152053269) | 883831534)) - (-1390790891)) ^ (1069117832 % 942581876);
        int i13 = (((((~1650994571) & 1371186185) | 1050017619) + ((1650994571 & 1227505800) | 205643505)) - (-1965943233)) ^ (1992865128 % 986478257);
        int i14 = (((((~1199680559) & 1141516237) | 463752220) + ((1199680559 & 1150952403) | 43369530)) - 1260832081) ^ (1435001171 % 1047196295);
        int i15 = (((((~1456339643) & 675645608) | 1411114002) + ((1456339643 & 693897896) | 1427718916)) - (-1019776501)) ^ (1561812722 % 1322623287);
        int i16 = (((((~1978701535) & 466139520) | 1762924265) + ((1978701535 & 315141952) | 1765037774)) - (-506179056)) ^ (1934660183 % 1880346039);
        int i17 = (((((~222028828) & 1142841824) | 166034459) + ((222028828 & 1142555104) | 723801104)) - 1805567702) ^ (829570037 % 301373537);
        int i18 = (((((~1396918184) & 1248054849) | 133905852) + ((1396918184 & 1770570357) | 870268086)) - 2138058592) ^ (1934392735 % 620089368);
        int i19 = (((((~1889804310) & 69748736) | 707083889) + ((1889804310 & 604795188) | 951435263)) - 1284100921) ^ (1663080928 % 610506582);
        int i20 = (((((~672139932) & 1821026947) | 1629321417) + ((672139932 & 214090242) | 828986457)) - (-2020274916)) ^ (1579068977 % 395191309);
        int i21 = (((((~99568484) & 3432473) | 44796710) + ((99568484 & 403994653) | 1028298918)) - 934561551) ^ (1076919591 % 234262547);
        f32455q = new C2461j6((((((~1759592334) & 1334334268) | 1043988652) + ((1759592334 & 1099191056) | 509413516)) - (-1669029722)) ^ (599529154 % 33713861));
        f32454p = new C2461j6((((((~1160063179) & 1841305796) | 575720514) + ((1160063179 & 1300254868) | 1886521)) - 1545499812) ^ (1060494695 % 728149010));
        f32453o = new C2461j6(i21);
        n = new C2461j6(i12);
        m = new C2461j6(i13);
        f32452l = new C2461j6(i14);
        f32451k = new C2461j6(i11);
        f32450j = new C2461j6(i15);
        f32449i = new C2461j6(i16);
        f32448h = new C2461j6(i17);
        f32447g = new C2461j6(i10);
        f32446f = new C2461j6(i18);
        f32445e = new C2461j6(i19);
        f32444d = new C2461j6(i20);
        f32443c = new C2461j6(1);
        f32442b = new C2461j6(0);
    }

    public /* synthetic */ C2461j6(int i10) {
        this.f32456a = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        E2 e22;
        C2537s2 c2537s2;
        try {
            try {
                try {
                    try {
                        try {
                            switch (this.f32456a) {
                                case 0:
                                    return ((C2502o2) obj).a();
                                case 1:
                                    try {
                                        Ig.J j10 = ((C2502o2) obj).f32561a;
                                        long m6 = j10.l().m();
                                        C2537s2 l10 = j10.l();
                                        List o3 = l10.o();
                                        if (m6 < 0) {
                                            m6 += ((ArrayList) o3).size();
                                        }
                                        if (m6 >= 0) {
                                            ArrayList arrayList = (ArrayList) o3;
                                            if (m6 < arrayList.size()) {
                                                arrayList.remove((int) m6);
                                                j10.k(l10);
                                                return Optional.empty();
                                            }
                                        }
                                        throw new C2528r2();
                                    } catch (C2528r2 unused) {
                                        e22 = E2.f31605J;
                                        break;
                                    }
                                case 2:
                                    C2502o2 c2502o2 = (C2502o2) obj;
                                    Ig.J j11 = c2502o2.f32561a;
                                    C2537s2 l11 = j11.l();
                                    C2471k7 n3 = j11.l().n();
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                    l11.k(byteArrayOutputStream);
                                    c2502o2.f32561a.k(C2537s2.d(n3.d(C2471k7.e(byteArrayOutputStream.toByteArray()))));
                                    return Optional.empty();
                                case 3:
                                    C2502o2 c2502o22 = (C2502o2) obj;
                                    Ig.J j12 = c2502o22.f32561a;
                                    C2537s2 l12 = j12.l();
                                    C2471k7 n10 = j12.l().n();
                                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                    P.p(l12.m(), new C2446i0(byteArrayOutputStream2), false);
                                    c2502o22.f32561a.k(C2537s2.d(n10.d(C2471k7.e(byteArrayOutputStream2.toByteArray()))));
                                    return Optional.empty();
                                case 4:
                                    C2502o2 c2502o23 = (C2502o2) obj;
                                    C0065i c0065i = c2502o23.f32563c;
                                    Ig.J j13 = c2502o23.f32561a;
                                    j13.f7985a.set(j13.j(-(c2502o23.f32562b.k().f32647b + c0065i.u())), j13.l());
                                    return Optional.empty();
                                case 5:
                                    Ig.J j14 = ((C2502o2) obj).f32561a;
                                    j14.k(C2537s2.b(j14.l().m() << ((int) j14.l().m())));
                                    return Optional.empty();
                                case 6:
                                    Ig.J j15 = ((C2502o2) obj).f32561a;
                                    j15.k(C2537s2.b(j15.l().m() >>> ((int) j15.l().m())));
                                    return Optional.empty();
                                case 7:
                                    Ig.J j16 = ((C2502o2) obj).f32561a;
                                    j16.k(C2537s2.c(j16.l().q() - j16.l().q()));
                                    return Optional.empty();
                                case 8:
                                    Ig.J j17 = ((C2502o2) obj).f32561a;
                                    j17.k(C2537s2.b(j17.l().m() - j17.l().m()));
                                    return Optional.empty();
                                case 9:
                                    C2502o2 c2502o24 = (C2502o2) obj;
                                    Ig.J j18 = c2502o24.f32561a;
                                    long m8 = j18.l().m();
                                    C2537s2 l13 = j18.l();
                                    Ig.J j19 = c2502o24.f32561a;
                                    C2537s2 m10 = j19.m(m8);
                                    j19.f7985a.set(j19.j(m8), l13);
                                    j19.k(m10);
                                    return Optional.empty();
                                case 10:
                                    C2502o2 c2502o25 = (C2502o2) obj;
                                    Ig.J j20 = c2502o25.f32561a;
                                    long m11 = c2502o25.f32562b.k().f32647b + j20.l().m();
                                    C2537s2 l14 = j20.l();
                                    Ig.J j21 = c2502o25.f32561a;
                                    long j22 = -m11;
                                    C2537s2 m12 = j21.m(j22);
                                    j21.f7985a.set(j21.j(j22), l14);
                                    j21.k(m12);
                                    return Optional.empty();
                                case 11:
                                    C2502o2 c2502o26 = (C2502o2) obj;
                                    C0065i c0065i2 = c2502o26.f32563c;
                                    Ig.J j23 = c2502o26.f32561a;
                                    long u = c2502o26.f32562b.k().f32647b + c0065i2.u();
                                    C2537s2 l15 = j23.l();
                                    long j24 = -u;
                                    C2537s2 m13 = j23.m(j24);
                                    j23.f7985a.set(j23.j(j24), l15);
                                    j23.k(m13);
                                    return Optional.empty();
                                case 12:
                                    C2502o2 c2502o27 = (C2502o2) obj;
                                    long m14 = c2502o27.f32561a.l().m();
                                    try {
                                        Ig.J j25 = c2502o27.f32561a;
                                        if (m14 == 0) {
                                            c2537s2 = j25.l();
                                        } else {
                                            j25.f7986b--;
                                            c2537s2 = (C2537s2) j25.f7985a.remove(j25.j(m14));
                                        }
                                        j25.k(c2537s2);
                                        return Optional.empty();
                                    } catch (C2598z0 unused2) {
                                        e22 = E2.f31614h;
                                        break;
                                    }
                                case 13:
                                    C2502o2 c2502o28 = (C2502o2) obj;
                                    try {
                                        Ig.J j26 = c2502o28.f32561a;
                                        long m15 = j26.l().m();
                                        long m16 = j26.l().m();
                                        C2446i0 c2446i0 = c2502o28.f32562b;
                                        C0065i c0065i3 = c2502o28.f32563c;
                                        c2446i0.i(c0065i3.r(), m16, c2446i0.k().f32647b);
                                        c0065i3.q(m15);
                                        return Optional.empty();
                                    } catch (I unused3) {
                                        e22 = E2.f31598C;
                                        break;
                                    } catch (W unused4) {
                                        e22 = E2.f31627x;
                                        break;
                                    } catch (Y7 | k8 unused5) {
                                        e22 = E2.f31623s;
                                        break;
                                    }
                                case 14:
                                    C2502o2 c2502o29 = (C2502o2) obj;
                                    try {
                                        c2502o29.f32561a.k(C2537s2.g(c2502o29.f32561a.l().l()));
                                        return Optional.empty();
                                    } catch (C2520q2 unused6) {
                                        e22 = E2.f31621q;
                                        break;
                                    }
                                default:
                                    try {
                                        Ig.J j27 = ((C2502o2) obj).f32561a;
                                        Iterator it = ((ArrayList) j27.l().o()).iterator();
                                        while (it.hasNext()) {
                                            j27.k((C2537s2) it.next());
                                        }
                                        return Optional.empty();
                                    } catch (Q0 unused7) {
                                        e22 = E2.f31608b;
                                        break;
                                    }
                            }
                        } catch (Q0 e10) {
                            e = e10;
                            throw new AssertionError(A6.a("CEiv6BFfPnitUE+D"), e);
                        }
                    } catch (C2598z0 unused8) {
                        e22 = E2.f31615i;
                    }
                } catch (W | C2598z0 unused9) {
                    e22 = E2.f31628y;
                }
            } catch (R7 | k8 | C2520q2 unused10) {
                e22 = E2.f31629z;
            }
        } catch (C2520q2 unused11) {
            e22 = E2.f31618l;
        } catch (IOException e11) {
            e = e11;
            throw new AssertionError(A6.a("CEiv6BFfPnitUE+D"), e);
        }
        return Optional.of(e22);
    }
}
