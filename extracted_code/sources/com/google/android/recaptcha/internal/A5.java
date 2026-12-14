package com.google.android.recaptcha.internal;

import A0.C0065i;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/* loaded from: classes3.dex */
public final /* synthetic */ class A5 implements H1 {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ A5 f31522b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ A5 f31523c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ A5 f31524d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ A5 f31525e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ A5 f31526f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ A5 f31527g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ A5 f31528h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ A5 f31529i;

    /* renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ A5 f31530j;

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ A5 f31531k;

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ A5 f31532l;
    public static final /* synthetic */ A5 m;
    public static final /* synthetic */ A5 n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ A5 f31533o;

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ A5 f31534p;

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ A5 f31535q;

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ A5 f31536r;

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ A5 f31537s;

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ A5 f31538t;
    public static final /* synthetic */ A5 u;

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ A5 f31539v;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31540a;

    static {
        int i10 = (((((~1163384280) & 546336878) | 505597078) + ((1163384280 & 546323048) | 358992768)) - 1346988615) ^ (1124734562 % 530406424);
        int i11 = (((((~86086317) & 1644315690) | 229847203) + ((86086317 & 1644710940) | 145693589)) - 1464982814) ^ (2016408437 % 730832933);
        int i12 = (((((~306851320) & 1264822912) | 1640587974) + ((306851320 & 171608133) | 77403775)) - 1652838498) ^ (1764892438 % 764851988);
        int i13 = (((((~1245644428) & 268473443) | 2019232271) + ((1245644428 & 2266720) | 1693582210)) - (-827594177)) ^ (1308581515 % 354367395);
        int i14 = (((((~1659373349) & 67158599) | 37727454) + ((1659373349 & 1158693377) | 1765350732)) - 1760416061) ^ (1773595097 % 554602408);
        int i15 = (((((~1702943003) & 814688134) | 1149507933) + ((1702943003 & 806043266) | 1183897648)) - (-1377255939)) ^ (1704572553 % 1482841197);
        int i16 = (((((~263043320) & 60114514) | 41169773) + ((263043320 & (-2122202061)) | (-1707691999))) - 2084316433) ^ (1802491982 % 1233114544);
        f31539v = new A5((((((~1183912267) & 781500502) | 1683555200) + ((1183912267 & 180666614) | 541077665)) - (-1949988631)) ^ (1527793660 % 245277883));
        u = new A5((((((~960188534) & 168264392) | 75092503) + ((960188534 & 171312328) | 1886434865)) - 1988142396) ^ (2097657371 % 978053418));
        f31538t = new A5((((((~2113556942) & 940077738) | 1775573937) + ((2113556942 & 269019163) | 1630701617)) - (-641336821)) ^ (1412017135 % 1390387708));
        f31537s = new A5(i16);
        f31536r = new A5(i13);
        f31535q = new A5(i14);
        A5 a52 = new A5(i15);
        int i17 = (((((~1173002606) & 1578625684) | 461390155) + ((1173002606 & 1150790292) | 63439977)) - 1301607397) ^ (1316505735 % 950881304);
        int i18 = (((((~1701475883) & 1167691919) | 1798790684) + ((1701475883 & 617250947) | 846663956)) - (-1618778093)) ^ (118993446 % 73673339);
        int i19 = (((((~1389079342) & 405954796) | 5768195) + ((1389079342 & 967468028) | 1640566546)) - 1618010498) ^ (1588695568 % 1155465115);
        int i20 = (((((~338346092) & 646267921) | 2030210832) + ((338346092 & 109431171) | 1768591350)) - (-956795161)) ^ (1912163036 % 671068506);
        int i21 = (((((~2107654819) & 15073922) | 1957914701) + ((2107654819 & (-2142502266)) | (-1902504939))) - (-100222276)) ^ (1835342733 % 837626799);
        int i22 = (((((~1666231349) & 289538435) | 621649448) + ((1666231349 & 406985107) | 264059440)) - 1093855299) ^ (1698487330 % 272312086);
        int i23 = (((((~1111088131) & 1881672162) | 1222111317) + ((1111088131 & 807995811) | 38123093)) - 1508183853) ^ (1348361729 % 788380902);
        int i24 = (((((~592456289) & 122915509) | 1765820355) + ((592456289 & (-1911322572)) | (-1735916853))) - (-404346116)) ^ (1987235624 % 1451042659);
        int i25 = (((((~1020406649) & 1025610818) | 1309027208) + ((1020406649 & 1931582530) | 1180322452)) - (-1047179772)) ^ (1444311956 % 153162844);
        f31534p = a52;
        f31533o = new A5(i12);
        n = new A5(i17);
        m = new A5(i18);
        f31532l = new A5(i19);
        f31531k = new A5(i11);
        f31530j = new A5(i20);
        f31529i = new A5(i21);
        f31528h = new A5(i22);
        f31527g = new A5(i10);
        f31526f = new A5(i23);
        f31525e = new A5(i24);
        f31524d = new A5(i25);
        f31523c = new A5(1);
        f31522b = new A5(0);
    }

    public /* synthetic */ A5(int i10) {
        this.f31540a = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        E2 e22;
        long j10 = 1;
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        switch (this.f31540a) {
                                            case 0:
                                                C2502o2 c2502o2 = (C2502o2) obj;
                                                Ig.J j11 = c2502o2.f32561a;
                                                long m6 = j11.l().m();
                                                if (j11.l().m() != 0) {
                                                    c2502o2.f32563c.q(m6);
                                                }
                                                return Optional.empty();
                                            case 1:
                                                try {
                                                    Ig.J j12 = ((C2502o2) obj).f32561a;
                                                    long m8 = j12.l().m();
                                                    C2537s2 l10 = j12.l();
                                                    C2537s2 l11 = j12.l();
                                                    List o3 = l11.o();
                                                    if (m8 < 0) {
                                                        m8 += ((ArrayList) o3).size() + 1;
                                                    }
                                                    if (m8 >= 0) {
                                                        ArrayList arrayList = (ArrayList) o3;
                                                        if (m8 < arrayList.size() + 1) {
                                                            arrayList.add((int) m8, l10);
                                                            j12.k(l11);
                                                            return Optional.empty();
                                                        }
                                                    }
                                                    throw new C2528r2();
                                                } catch (C2528r2 unused) {
                                                    e22 = E2.f31605J;
                                                    break;
                                                }
                                            case 2:
                                                C2502o2 c2502o22 = (C2502o2) obj;
                                                Ig.J j13 = c2502o22.f32561a;
                                                long m10 = j13.l().m();
                                                if (j13.l().m() == 0) {
                                                    c2502o22.f32563c.q(m10);
                                                }
                                                return Optional.empty();
                                            case 3:
                                                ((C2502o2) obj).f32561a.k(C2537s2.b(((ArrayList) r12.l().o()).size()));
                                                return Optional.empty();
                                            case 4:
                                                ((C2502o2) obj).f32561a.k(C2537s2.b(r12.l().n().f32480a.length));
                                                return Optional.empty();
                                            case 5:
                                                Ig.J j14 = ((C2502o2) obj).f32561a;
                                                j14.k(C2537s2.c(Math.log(j14.l().q())));
                                                return Optional.empty();
                                            case 6:
                                                Ig.J j15 = ((C2502o2) obj).f32561a;
                                                long m11 = j15.l().m();
                                                long m12 = j15.l().m();
                                                if (m11 == 0 || m12 == 0) {
                                                    j10 = 0;
                                                }
                                                j15.k(C2537s2.b(j10));
                                                return Optional.empty();
                                            case 7:
                                                Ig.J j16 = ((C2502o2) obj).f32561a;
                                                if (j16.l().m() != 0) {
                                                    j10 = 0;
                                                }
                                                j16.k(C2537s2.b(j10));
                                                return Optional.empty();
                                            case 8:
                                                Ig.J j17 = ((C2502o2) obj).f32561a;
                                                long m13 = j17.l().m();
                                                long m14 = j17.l().m();
                                                if (m13 == 0 && m14 == 0) {
                                                    j10 = 0;
                                                }
                                                j17.k(C2537s2.b(j10));
                                                return Optional.empty();
                                            case 9:
                                                C2502o2 c2502o23 = (C2502o2) obj;
                                                Ig.J j18 = c2502o23.f32561a;
                                                try {
                                                    int compare = new C2511p2(false).compare(j18.l(), j18.l());
                                                    Ig.J j19 = c2502o23.f32561a;
                                                    if (compare >= 0) {
                                                        j10 = 0;
                                                    }
                                                    j19.k(C2537s2.b(j10));
                                                    return Optional.empty();
                                                } catch (IllegalArgumentException unused2) {
                                                    return Optional.of(E2.f31611e);
                                                }
                                            case 10:
                                                C2502o2 c2502o24 = (C2502o2) obj;
                                                try {
                                                    Ig.J j20 = c2502o24.f32561a;
                                                    long m15 = j20.l().m();
                                                    Ig.J j21 = new Ig.J(1);
                                                    for (int i10 = 0; i10 < j20.f7986b; i10++) {
                                                        try {
                                                            j21.k(C2537s2.j((C2537s2) j20.f7985a.get(i10)));
                                                        } catch (Q0 e10) {
                                                            throw new AssertionError(A6.a("CEiv6BFfPnitUE+D"), e10);
                                                        }
                                                    }
                                                    C0065i c0065i = c2502o24.f32563c;
                                                    C2471k7 c2471k7 = (C2471k7) c0065i.f304b;
                                                    int i11 = c0065i.f303a;
                                                    InterfaceC2414e4 c2 = ((InterfaceC2414e4) c0065i.f305c).c();
                                                    P p10 = (P) c0065i.f306d;
                                                    C0065i c0065i2 = new C0065i(c2471k7, i11, c2);
                                                    c0065i2.f306d = p10;
                                                    new C2446i0(5);
                                                    c0065i2.q(m15);
                                                    j20.k(C2537s2.a(new P(29)));
                                                    return Optional.empty();
                                                } catch (Y7 | k8 unused3) {
                                                    e22 = E2.u;
                                                    break;
                                                }
                                            case 11:
                                                try {
                                                    Ig.J j22 = ((C2502o2) obj).f32561a;
                                                    j22.k(C2537s2.a(j22.l().i((Class) j22.l().l())));
                                                    return Optional.empty();
                                                } catch (C2520q2 unused4) {
                                                    e22 = E2.f31621q;
                                                    break;
                                                }
                                            case 12:
                                                Ig.J j23 = ((C2502o2) obj).f32561a;
                                                long m16 = j23.l().m();
                                                long m17 = j23.l().m();
                                                if (m16 == 0) {
                                                    return Optional.of(E2.f31602G);
                                                }
                                                j23.k(C2537s2.b(m17 % m16));
                                                return Optional.empty();
                                            case 13:
                                                Ig.J j24 = ((C2502o2) obj).f32561a;
                                                j24.k(C2537s2.c(j24.l().q() * j24.l().q()));
                                                return Optional.empty();
                                            case 14:
                                                Ig.J j25 = ((C2502o2) obj).f32561a;
                                                j25.k(C2537s2.b(j25.l().m() * j25.l().m()));
                                                return Optional.empty();
                                            case 15:
                                                Ig.J j26 = ((C2502o2) obj).f32561a;
                                                long m18 = j26.l().m();
                                                ArrayList arrayList2 = new ArrayList();
                                                for (long j27 = 0; j27 < m18; j27++) {
                                                    arrayList2.add(j26.l());
                                                }
                                                Collections.reverse(arrayList2);
                                                j26.k(C2537s2.e(arrayList2));
                                                return Optional.empty();
                                            case 16:
                                                Ig.J j28 = ((C2502o2) obj).f32561a;
                                                j28.k(C2537s2.c(Math.pow(j28.l().q(), j28.l().q())));
                                                return Optional.empty();
                                            case 17:
                                                ((C2502o2) obj).f32561a.k(C2537s2.a(null));
                                                return Optional.empty();
                                            case 18:
                                                C2502o2 c2502o25 = (C2502o2) obj;
                                                ByteBuffer wrap = ByteBuffer.wrap(c2502o25.f32563c.v(64L).a());
                                                wrap.order(ByteOrder.LITTLE_ENDIAN);
                                                c2502o25.f32561a.k(C2537s2.c(Double.longBitsToDouble(wrap.getLong())));
                                                return Optional.empty();
                                            case 19:
                                                C2502o2 c2502o26 = (C2502o2) obj;
                                                c2502o26.f32561a.k(C2537s2.b(c2502o26.f32563c.u()));
                                                return Optional.empty();
                                            default:
                                                C2502o2 c2502o27 = (C2502o2) obj;
                                                C0065i c0065i3 = c2502o27.f32563c;
                                                long u6 = c0065i3.u();
                                                if (u6 >= 0 && u6 <= 2147483647L) {
                                                    if ((7 & u6) != 0) {
                                                        return Optional.of(E2.f31612f);
                                                    }
                                                    c2502o27.f32561a.k(C2537s2.d(c0065i3.v(u6)));
                                                    return Optional.empty();
                                                }
                                                return Optional.of(E2.f31596A);
                                        }
                                    } catch (Q0 unused5) {
                                        e22 = E2.f31608b;
                                    }
                                } catch (C2520q2 unused6) {
                                    e22 = E2.f31629z;
                                }
                            } catch (Q0 e11) {
                                e = e11;
                                throw new AssertionError(A6.a("CEiv6BFfPnitUE+D"), e);
                            }
                        } catch (k8 unused7) {
                            e22 = E2.f31596A;
                        }
                    } catch (C2598z0 unused8) {
                        e22 = E2.f31628y;
                    }
                } catch (Y7 | k8 unused9) {
                    e22 = E2.f31616j;
                }
            } catch (R7 unused10) {
                e22 = E2.f31600E;
            }
            return Optional.of(e22);
        } catch (Y7 e12) {
            e = e12;
            throw new AssertionError(A6.a("CEiv6BFfPnitUE+D"), e);
        }
    }
}
