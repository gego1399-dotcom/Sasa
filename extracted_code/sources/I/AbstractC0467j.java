package I;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* renamed from: I.j, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0467j {

    /* renamed from: a, reason: collision with root package name */
    public static final C0460c f6825a = new C0460c(3);

    /* renamed from: b, reason: collision with root package name */
    public static final C0460c f6826b = new C0460c(2);

    /* renamed from: c, reason: collision with root package name */
    public static final C0462e f6827c = new C0462e(1);

    /* renamed from: d, reason: collision with root package name */
    public static final C0462e f6828d = new C0462e(0);

    /* renamed from: e, reason: collision with root package name */
    public static final C0463f f6829e = new C0463f(0);

    /* renamed from: f, reason: collision with root package name */
    public static final C0463f f6830f;

    /* renamed from: g, reason: collision with root package name */
    public static final C0463f f6831g;

    static {
        new C0463f(3);
        f6830f = new C0463f(2);
        f6831g = new C0463f(1);
    }

    public static void a(int i10, int[] iArr, int[] iArr2, boolean z5) {
        int i11 = 0;
        int i12 = 0;
        for (int i13 : iArr) {
            i12 += i13;
        }
        float f6 = (i10 - i12) / 2;
        if (!z5) {
            int length = iArr.length;
            int i14 = 0;
            while (i11 < length) {
                int i15 = iArr[i11];
                iArr2[i14] = Math.round(f6);
                f6 += i15;
                i11++;
                i14++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i16 = iArr[length2];
            iArr2[length2] = Math.round(f6);
            f6 += i16;
        }
    }

    public static void b(int[] iArr, int[] iArr2, boolean z5) {
        int i10 = 0;
        if (!z5) {
            int length = iArr.length;
            int i11 = 0;
            int i12 = 0;
            while (i10 < length) {
                int i13 = iArr[i10];
                iArr2[i11] = i12;
                i12 += i13;
                i10++;
                i11++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i14 = iArr[length2];
            iArr2[length2] = i10;
            i10 += i14;
        }
    }

    public static void c(int i10, int[] iArr, int[] iArr2, boolean z5) {
        int i11 = 0;
        int i12 = 0;
        for (int i13 : iArr) {
            i12 += i13;
        }
        int i14 = i10 - i12;
        if (!z5) {
            int length = iArr.length;
            int i15 = 0;
            while (i11 < length) {
                int i16 = iArr[i11];
                iArr2[i15] = i14;
                i14 += i16;
                i11++;
                i15++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i17 = iArr[length2];
            iArr2[length2] = i14;
            i14 += i17;
        }
    }

    public static void d(int i10, int[] iArr, int[] iArr2, boolean z5) {
        int i11 = 0;
        int i12 = 0;
        for (int i13 : iArr) {
            i12 += i13;
        }
        float length = iArr.length == 0 ? BitmapDescriptorFactory.HUE_RED : (i10 - i12) / iArr.length;
        float f6 = length / 2;
        if (!z5) {
            int length2 = iArr.length;
            int i14 = 0;
            while (i11 < length2) {
                int i15 = iArr[i11];
                iArr2[i14] = Math.round(f6);
                f6 += i15 + length;
                i11++;
                i14++;
            }
            return;
        }
        int length3 = iArr.length;
        while (true) {
            length3--;
            if (-1 >= length3) {
                return;
            }
            int i16 = iArr[length3];
            iArr2[length3] = Math.round(f6);
            f6 += i16 + length;
        }
    }

    public static void e(int i10, int[] iArr, int[] iArr2, boolean z5) {
        if (iArr.length == 0) {
            return;
        }
        int i11 = 0;
        int i12 = 0;
        for (int i13 : iArr) {
            i12 += i13;
        }
        float max = (i10 - i12) / Math.max(iArr.length - 1, 1);
        float f6 = (z5 && iArr.length == 1) ? max : BitmapDescriptorFactory.HUE_RED;
        if (z5) {
            for (int length = iArr.length - 1; -1 < length; length--) {
                int i14 = iArr[length];
                iArr2[length] = Math.round(f6);
                f6 += i14 + max;
            }
            return;
        }
        int length2 = iArr.length;
        int i15 = 0;
        while (i11 < length2) {
            int i16 = iArr[i11];
            iArr2[i15] = Math.round(f6);
            f6 += i16 + max;
            i11++;
            i15++;
        }
    }

    public static void f(int i10, int[] iArr, int[] iArr2, boolean z5) {
        int i11 = 0;
        int i12 = 0;
        for (int i13 : iArr) {
            i12 += i13;
        }
        float length = (i10 - i12) / (iArr.length + 1);
        if (z5) {
            float f6 = length;
            for (int length2 = iArr.length - 1; -1 < length2; length2--) {
                int i14 = iArr[length2];
                iArr2[length2] = Math.round(f6);
                f6 += i14 + length;
            }
            return;
        }
        int length3 = iArr.length;
        float f10 = length;
        int i15 = 0;
        while (i11 < length3) {
            int i16 = iArr[i11];
            iArr2[i15] = Math.round(f10);
            f10 += i16 + length;
            i11++;
            i15++;
        }
    }

    public static C0465h g(float f6) {
        return new C0465h(f6, true, new Aj.c(4, (byte) 0));
    }
}
