package com.google.android.recaptcha.internal;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.android.recaptcha.internal.s2, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2537s2 {

    /* renamed from: a, reason: collision with root package name */
    public Object f32623a;

    /* renamed from: b, reason: collision with root package name */
    public long f32624b;

    /* renamed from: c, reason: collision with root package name */
    public double f32625c;

    /* renamed from: d, reason: collision with root package name */
    public C2471k7 f32626d;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f32627e;

    /* renamed from: f, reason: collision with root package name */
    public H1 f32628f;

    /* renamed from: g, reason: collision with root package name */
    public int f32629g = 1;

    public static C2537s2 a(Object obj) {
        C2537s2 c2537s2 = new C2537s2();
        int[] iArr = {1867107722, 219499797, 1647318768, 791628709, 1929020072, -436492773, 156903819, 1390543437, 216220853};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int u = AbstractC1704b.u((i11 & (~i10)) | i12, (i10 & i13) | i14, i15, i16);
        c2537s2.r();
        c2537s2.f32629g = (i17 % 216220853) ^ u;
        c2537s2.f32623a = obj;
        return c2537s2;
    }

    public static C2537s2 b(long j10) {
        C2537s2 c2537s2 = new C2537s2();
        int[] iArr = {1539942439, 1535257185, 1094537855, 446310416, 545003193, -1960816486, 411522957, 1143565421, 981914693};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int u = AbstractC1704b.u((i11 & (~i10)) | i12, (i10 & i13) | i14, i15, i16);
        c2537s2.r();
        c2537s2.f32629g = (i17 % 981914693) ^ u;
        c2537s2.f32624b = j10;
        return c2537s2;
    }

    public static C2537s2 c(double d7) {
        C2537s2 c2537s2 = new C2537s2();
        int[] iArr = {978587665, 1228171534, 1025392329, 1075859846, 983056097, -1399000571, 190113083, 1723578341, 672563970};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int u = AbstractC1704b.u((i11 & (~i10)) | i12, (i10 & i13) | i14, i15, i16);
        c2537s2.r();
        c2537s2.f32629g = (i17 % 672563970) ^ u;
        c2537s2.f32625c = d7;
        return c2537s2;
    }

    public static C2537s2 d(C2471k7 c2471k7) {
        C2537s2 c2537s2 = new C2537s2();
        int[] iArr = {1910210050, 1342515460, 1453014483, 168034308, 1540440520, -994065400, 318322042, 817572761, 14933990};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int u = AbstractC1704b.u((i11 & (~i10)) | i12, (i10 & i13) | i14, i15, i16);
        c2537s2.r();
        c2537s2.f32629g = (i17 % 14933990) ^ u;
        c2537s2.f32626d = c2471k7;
        return c2537s2;
    }

    public static C2537s2 e(ArrayList arrayList) {
        C2537s2 c2537s2 = new C2537s2();
        int[] iArr = {379366797, 35537464, 1403037965, -2078358863, -1757307767, -386763992, 522971726, 1554725062, 997276125};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int u = AbstractC1704b.u((i11 & (~i10)) | i12, (i10 & i13) | i14, i15, i16);
        c2537s2.r();
        c2537s2.f32629g = (i17 % 997276125) ^ u;
        c2537s2.f32627e = arrayList;
        return c2537s2;
    }

    public static C2537s2 f(H1 h12) {
        C2537s2 c2537s2 = new C2537s2();
        int[] iArr = {2021303708, 824774792, 51514445, 1009340548, 257220717, 1682859529, 597010431, 1024027583, 198628789};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int u = AbstractC1704b.u((i11 & (~i10)) | i12, (i10 & i13) | i14, i15, i16);
        c2537s2.r();
        c2537s2.f32629g = (i17 % 198628789) ^ u;
        c2537s2.f32628f = h12;
        return c2537s2;
    }

    public static C2537s2 g(Object obj) {
        if (obj instanceof Long) {
            return b(((Long) obj).longValue());
        }
        if (obj instanceof Boolean) {
            return b(true != ((Boolean) obj).booleanValue() ? 0L : 1L);
        }
        if (obj instanceof Integer) {
            return b(((Integer) obj).intValue());
        }
        if (obj instanceof Double) {
            return c(((Double) obj).doubleValue());
        }
        if (obj instanceof Float) {
            return c(((Float) obj).floatValue());
        }
        if (obj instanceof Short) {
            return b(((Short) obj).shortValue());
        }
        if (obj instanceof Byte) {
            return b(((Byte) obj).byteValue());
        }
        if (obj instanceof C2471k7) {
            return d((C2471k7) obj);
        }
        if (obj instanceof String) {
            return d(C2471k7.e(((String) obj).getBytes(Charset.forName(A6.a("Hn2H4l0=")))));
        }
        if (!(obj instanceof ArrayList)) {
            return a(obj);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) obj;
        int size = arrayList2.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(g(arrayList2.get(i10)));
        }
        return e(arrayList);
    }

    public static C2537s2 j(C2537s2 c2537s2) {
        int[] iArr = {368046387, 1524073695, 1753971274, -1235975019, -1392305918, 807149497, 27679574, 1740033621, 135813159};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int u = AbstractC1704b.u((i11 & (~i10)) | i12, (i10 & i13) | i14, i15, i16);
        int i18 = i17 % 135813159;
        try {
            int i19 = c2537s2.f32629g;
            int i20 = (i18 ^ u) + i19;
            if (i19 == 0) {
                throw null;
            }
            switch (i20) {
                case 0:
                    return new C2537s2();
                case 1:
                    return a(c2537s2.l());
                case 2:
                    return b(c2537s2.m());
                case 3:
                    return d(c2537s2.n());
                case 4:
                    ArrayList arrayList = new ArrayList();
                    Iterator it = ((ArrayList) c2537s2.o()).iterator();
                    while (it.hasNext()) {
                        arrayList.add(j((C2537s2) it.next()));
                    }
                    return e(arrayList);
                case 5:
                    return f(c2537s2.p());
                case 6:
                    return c(c2537s2.q());
                default:
                    throw new AssertionError(A6.a("HkezqgQcPni/TE/NwjgYPC5H6Q2JRdEp275wOg=="));
            }
        } catch (C2520q2 e10) {
            throw new AssertionError(A6.a("CEiv6BFfPnitUE+D"), e10);
        }
    }

    public final Object h() {
        int[] iArr = {1946855866, 1570063841, 244151099, -250444080, -1599884485, 118034294, 5125130, 1535589735, 713475737};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int u = AbstractC1704b.u((i11 & (~i10)) | i12, (i10 & i13) | i14, i15, i16);
        int i18 = this.f32629g;
        int i19 = ((i17 % 713475737) ^ u) + i18;
        if (i18 == 0) {
            throw null;
        }
        switch (i19) {
            case 0:
            case 5:
                throw new C2520q2();
            case 1:
                return l();
            case 2:
                return Long.valueOf(m());
            case 3:
                return n().a();
            case 4:
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayList) o()).iterator();
                while (it.hasNext()) {
                    arrayList.add(((C2537s2) it.next()).h());
                }
                return arrayList;
            case 6:
                return Double.valueOf(q());
            default:
                throw new AssertionError(A6.a("HkezqgQcPni/TE/NwjgYPC5H6Q2JRdEp275wOg=="));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:124:0x01f4, code lost:
    
        if (r18.equals(java.lang.Object.class) != false) goto L150;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(java.lang.Class r18) {
        /*
            Method dump skipped, instructions count: 596
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.C2537s2.i(java.lang.Class):java.lang.Object");
    }

    public final void k(ByteArrayOutputStream byteArrayOutputStream) {
        long[] jArr = {1096079422, 21345924, 206269241, 1367643268, 1352213041, 1453396557, 419974390, 1998713308, 1456575805};
        long j10 = jArr[0];
        long j11 = jArr[1];
        long j12 = jArr[2];
        long j13 = jArr[3];
        long j14 = jArr[4];
        long j15 = jArr[5];
        long j16 = jArr[6];
        long j17 = jArr[7];
        long j18 = (((((~j10) & j11) | j12) + ((j10 & j13) | j14)) - j15) + j16;
        long j19 = j17 % 1456575805;
        int i10 = this.f32629g;
        int i11 = i10 - 1;
        if (i10 == 0) {
            throw null;
        }
        switch (i11) {
            case 0:
            case 1:
            case 5:
                throw new C2520q2();
            case 2:
                P.p(m(), new C2446i0(byteArrayOutputStream), true);
                return;
            case 3:
                byte[] bArr = n().f32480a;
                P.p(bArr.length * (j18 ^ j19), new C2446i0(byteArrayOutputStream), true);
                byteArrayOutputStream.write(bArr);
                return;
            case 4:
                ArrayList arrayList = (ArrayList) o();
                P.p(arrayList.size(), new C2446i0(byteArrayOutputStream), true);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((C2537s2) it.next()).k(byteArrayOutputStream);
                }
                return;
            case 6:
                long doubleToRawLongBits = Double.doubleToRawLongBits(q());
                ByteBuffer allocate = ByteBuffer.allocate(8);
                allocate.order(ByteOrder.LITTLE_ENDIAN);
                allocate.putLong(doubleToRawLongBits);
                for (byte b7 : allocate.array()) {
                    byteArrayOutputStream.write(b7);
                }
                int length = allocate.array().length;
                return;
            default:
                return;
        }
    }

    public final Object l() {
        int[] iArr = {636453333, 363983104, 1075208227, 2146014080, 1783382730, -364134701, 775056794, 1564003050, 99885196};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        s((iArr[7] % 99885196) ^ AbstractC1704b.u((i11 & (~i10)) | i12, (i10 & i13) | i14, i15, i16));
        return this.f32623a;
    }

    public final long m() {
        int[] iArr = {30387226, 1173447944, 304523573, 1171344488, 35694692, 2069301473, 854121980, 1541417540, 1245036421};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        s((iArr[7] % 1245036421) ^ AbstractC1704b.u((i11 & (~i10)) | i12, (i10 & i13) | i14, i15, i16));
        return this.f32624b;
    }

    public final C2471k7 n() {
        int[] iArr = {1281944976, 1463473728, 847256033, 1698424322, 948255187, -1554299396, 419914800, 1727952741, 1091714937};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        s((iArr[7] % 1091714937) ^ AbstractC1704b.u((i11 & (~i10)) | i12, (i10 & i13) | i14, i15, i16));
        return this.f32626d;
    }

    public final List o() {
        int[] iArr = {1654844049, 956749401, 3147556, 1023856765, 1183918756, -1963614606, 352085974, 955798986, 791251530};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        s((iArr[7] % 791251530) ^ AbstractC1704b.u((i11 & (~i10)) | i12, (i10 & i13) | i14, i15, i16));
        return this.f32627e;
    }

    public final H1 p() {
        int[] iArr = {138700754, 1311190794, 1098494212, 235277834, 2126148, 2082044642, 778544518, 631340353, 54449299};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        s((iArr[7] % 54449299) ^ AbstractC1704b.u((i11 & (~i10)) | i12, (i10 & i13) | i14, i15, i16));
        return this.f32628f;
    }

    public final double q() {
        int[] iArr = {1360613073, 10730298, 1998148311, 682535208, 744243906, -1215447656, 441767868, 1566369633, 483689685};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        s((iArr[7] % 483689685) ^ AbstractC1704b.u((i11 & (~i10)) | i12, (i10 & i13) | i14, i15, i16));
        return this.f32625c;
    }

    public final void r() {
        this.f32629g = 1;
        this.f32624b = 0L;
        this.f32623a = null;
        this.f32626d = null;
        this.f32627e = null;
        this.f32628f = null;
    }

    public final void s(int i10) {
        if (i10 != this.f32629g) {
            throw new C2520q2();
        }
    }
}
