package Q1;

import com.huawei.hms.push.constant.RemoteMessageConst;

/* loaded from: classes3.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f12711a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static char[] f12712b = new char[24];

    public static void a(long j10, StringBuilder sb2) {
        synchronized (f12711a) {
            sb2.append(f12712b, 0, b(j10));
        }
    }

    public static int b(long j10) {
        char c2;
        int i10;
        int i11;
        int i12;
        if (f12712b.length < 0) {
            f12712b = new char[0];
        }
        char[] cArr = f12712b;
        if (j10 == 0) {
            cArr[0] = '0';
            return 1;
        }
        if (j10 > 0) {
            c2 = '+';
        } else {
            j10 = -j10;
            c2 = '-';
        }
        int i13 = (int) (j10 % 1000);
        int floor = (int) Math.floor(j10 / 1000);
        if (floor > 86400) {
            i10 = floor / RemoteMessageConst.DEFAULT_TTL;
            floor -= RemoteMessageConst.DEFAULT_TTL * i10;
        } else {
            i10 = 0;
        }
        if (floor > 3600) {
            i11 = floor / 3600;
            floor -= i11 * 3600;
        } else {
            i11 = 0;
        }
        if (floor > 60) {
            int i14 = floor / 60;
            floor -= i14 * 60;
            i12 = i14;
        } else {
            i12 = 0;
        }
        cArr[0] = c2;
        int c4 = c(cArr, i10, 'd', 1, false, 0);
        int c10 = c(cArr, i11, 'h', c4, c4 != 1, 0);
        int c11 = c(cArr, i12, 'm', c10, c10 != 1, 0);
        int c12 = c(cArr, i13, 'm', c(cArr, floor, 's', c11, c11 != 1, 0), true, 0);
        cArr[c12] = 's';
        return c12 + 1;
    }

    public static int c(char[] cArr, int i10, char c2, int i11, boolean z5, int i12) {
        int i13;
        if (!z5 && i10 <= 0) {
            return i11;
        }
        if ((!z5 || i12 < 3) && i10 <= 99) {
            i13 = i11;
        } else {
            int i14 = i10 / 100;
            cArr[i11] = (char) (i14 + 48);
            i13 = i11 + 1;
            i10 -= i14 * 100;
        }
        if ((z5 && i12 >= 2) || i10 > 9 || i11 != i13) {
            int i15 = i10 / 10;
            cArr[i13] = (char) (i15 + 48);
            i13++;
            i10 -= i15 * 10;
        }
        cArr[i13] = (char) (i10 + 48);
        cArr[i13 + 1] = c2;
        return i13 + 2;
    }
}
