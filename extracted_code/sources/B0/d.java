package B0;

import A0.x;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final float[] f1337a;

    /* renamed from: b, reason: collision with root package name */
    public static final float[] f1338b;

    /* renamed from: c, reason: collision with root package name */
    public static final r f1339c;

    /* renamed from: d, reason: collision with root package name */
    public static final r f1340d;

    /* renamed from: e, reason: collision with root package name */
    public static final q f1341e;

    /* renamed from: f, reason: collision with root package name */
    public static final q f1342f;

    /* renamed from: g, reason: collision with root package name */
    public static final q f1343g;

    /* renamed from: h, reason: collision with root package name */
    public static final q f1344h;

    /* renamed from: i, reason: collision with root package name */
    public static final q f1345i;

    /* renamed from: j, reason: collision with root package name */
    public static final q f1346j;

    /* renamed from: k, reason: collision with root package name */
    public static final q f1347k;

    /* renamed from: l, reason: collision with root package name */
    public static final q f1348l;
    public static final q m;
    public static final q n;

    /* renamed from: o, reason: collision with root package name */
    public static final q f1349o;

    /* renamed from: p, reason: collision with root package name */
    public static final q f1350p;

    /* renamed from: q, reason: collision with root package name */
    public static final q f1351q;

    /* renamed from: r, reason: collision with root package name */
    public static final q f1352r;

    /* renamed from: s, reason: collision with root package name */
    public static final k f1353s;

    /* renamed from: t, reason: collision with root package name */
    public static final k f1354t;
    public static final q u;

    /* renamed from: v, reason: collision with root package name */
    public static final q f1355v;

    /* renamed from: w, reason: collision with root package name */
    public static final q f1356w;

    /* renamed from: x, reason: collision with root package name */
    public static final l f1357x;

    /* renamed from: y, reason: collision with root package name */
    public static final c[] f1358y;

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        f1337a = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        f1338b = fArr2;
        float[] fArr3 = {0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f};
        r rVar = new r(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        r rVar2 = new r(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        r rVar3 = new r(-3.0d, 2.0d, 2.0d, 5.591816309728916d, 0.28466892d, 0.55991073d, -0.685490157d);
        f1339c = rVar3;
        r rVar4 = new r(-2.0d, -1.555223d, 1.860454d, 0.012683313515655966d, 18.8515625d, -18.6875d, 6.277394636015326d);
        f1340d = rVar4;
        s sVar = j.f1370d;
        q qVar = new q("sRGB IEC61966-2.1", fArr, sVar, rVar, 0);
        f1341e = qVar;
        q qVar2 = new q("sRGB IEC61966-2.1 (Linear)", fArr, sVar, 1.0d, BitmapDescriptorFactory.HUE_RED, 1.0f, 1);
        f1342f = qVar2;
        q qVar3 = new q("scRGB-nl IEC 61966-2-2:2003", fArr, sVar, null, new x(2), new x(3), -0.799f, 2.399f, rVar, 2);
        f1343g = qVar3;
        q qVar4 = new q("scRGB IEC 61966-2-2:2003", fArr, sVar, 1.0d, -0.5f, 7.499f, 3);
        f1344h = qVar4;
        q qVar5 = new q("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, sVar, new r(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 4);
        f1345i = qVar5;
        q qVar6 = new q("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, sVar, new r(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d), 5);
        f1346j = qVar6;
        q qVar7 = new q("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new s(0.314f, 0.351f), 2.6d, BitmapDescriptorFactory.HUE_RED, 1.0f, 6);
        f1347k = qVar7;
        q qVar8 = new q("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, sVar, rVar, 7);
        f1348l = qVar8;
        q qVar9 = new q("NTSC (1953)", fArr2, j.f1367a, new r(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 8);
        m = qVar9;
        q qVar10 = new q("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, sVar, new r(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 9);
        n = qVar10;
        q qVar11 = new q("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, sVar, 2.2d, BitmapDescriptorFactory.HUE_RED, 1.0f, 10);
        f1349o = qVar11;
        q qVar12 = new q("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, j.f1368b, new r(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d), 11);
        f1350p = qVar12;
        float[] fArr4 = {0.7347f, 0.2653f, BitmapDescriptorFactory.HUE_RED, 1.0f, 1.0E-4f, -0.077f};
        s sVar2 = j.f1369c;
        q qVar13 = new q("SMPTE ST 2065-1:2012 ACES", fArr4, sVar2, 1.0d, -65504.0f, 65504.0f, 12);
        f1351q = qVar13;
        q qVar14 = new q("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, sVar2, 1.0d, -65504.0f, 65504.0f, 13);
        f1352r = qVar14;
        k kVar = new k(14, 1, b.f1330b, "Generic XYZ");
        f1353s = kVar;
        long j10 = b.f1331c;
        k kVar2 = new k(15, 0, j10, "Generic L*a*b*");
        f1354t = kVar2;
        q qVar15 = new q("None", fArr, sVar, rVar2, 16);
        u = qVar15;
        q qVar16 = new q("Hybrid Log Gamma encoding", fArr3, sVar, null, new x(4), new x(5), BitmapDescriptorFactory.HUE_RED, 1.0f, rVar3, 17);
        f1355v = qVar16;
        q qVar17 = new q("Perceptual Quantizer encoding", fArr3, sVar, null, new x(6), new x(7), BitmapDescriptorFactory.HUE_RED, 1.0f, rVar4, 18);
        f1356w = qVar17;
        l lVar = new l(19, j10, "Oklab");
        f1357x = lVar;
        f1358y = new c[]{qVar, qVar2, qVar3, qVar4, qVar5, qVar6, qVar7, qVar8, qVar9, qVar10, qVar11, qVar12, qVar13, qVar14, kVar, kVar2, qVar15, qVar16, qVar17, lVar};
    }

    public static double a(r rVar, double d7) {
        double d8 = d7 < 0.0d ? -1.0d : 1.0d;
        double d10 = d7 * d8;
        double d11 = rVar.f1399b;
        double d12 = rVar.f1400c;
        double d13 = rVar.f1401d;
        double d14 = rVar.f1402e;
        double d15 = rVar.f1403f;
        double d16 = d11 * d10;
        return (rVar.f1404g + 1.0d) * d8 * (d16 <= 1.0d ? Math.pow(d16, d12) : Math.exp((d10 - d15) * d13) + d14);
    }

    public static double b(r rVar, double d7) {
        double d8 = d7 < 0.0d ? -1.0d : 1.0d;
        double d10 = 1.0d / rVar.f1399b;
        double d11 = 1.0d / rVar.f1400c;
        double d12 = 1.0d / rVar.f1401d;
        double d13 = rVar.f1402e;
        double d14 = rVar.f1403f;
        double d15 = (d7 * d8) / (rVar.f1404g + 1.0d);
        return d8 * (d15 <= 1.0d ? Math.pow(d15, d11) * d10 : (Math.log(d15 - d13) * d12) + d14);
    }

    public static double c(r rVar, double d7) {
        double d8 = d7 < 0.0d ? -1.0d : 1.0d;
        double d10 = d7 * d8;
        double d11 = rVar.f1399b;
        double d12 = rVar.f1401d;
        double pow = (Math.pow(d10, d12) * rVar.f1400c) + d11;
        return Math.pow((pow >= 0.0d ? pow : 0.0d) / ((Math.pow(d10, d12) * rVar.f1403f) + rVar.f1402e), rVar.f1404g) * d8;
    }

    public static double d(r rVar, double d7) {
        double d8 = d7 < 0.0d ? -1.0d : 1.0d;
        double d10 = d7 * d8;
        double d11 = -rVar.f1399b;
        double d12 = rVar.f1402e;
        double d13 = 1.0d / rVar.f1404g;
        return Math.pow(Math.max((Math.pow(d10, d13) * d12) + d11, 0.0d) / ((Math.pow(d10, d13) * (-rVar.f1403f)) + rVar.f1400c), 1.0d / rVar.f1401d) * d8;
    }
}
