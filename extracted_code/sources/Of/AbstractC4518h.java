package of;

import gf.C3374b;

/* renamed from: of.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC4518h extends Zl.b {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f53500a = {1, 1, 1};

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f53501b = {1, 1, 1, 1, 1};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f53502c = {1, 1, 1, 1, 1, 1};

    /* renamed from: d, reason: collision with root package name */
    public static final int[][] f53503d;

    /* renamed from: e, reason: collision with root package name */
    public static final int[][] f53504e;

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        f53503d = iArr;
        int[][] iArr2 = new int[20][];
        f53504e = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i10 = 10; i10 < 20; i10++) {
            int[] iArr3 = f53503d[i10 - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i11 = 0; i11 < iArr3.length; i11++) {
                iArr4[i11] = iArr3[(iArr3.length - i11) - 1];
            }
            f53504e[i10] = iArr4;
        }
    }

    public static boolean R(String str) {
        int length = str.length();
        if (length != 0) {
            int i10 = length - 1;
            if (S(str.subSequence(0, i10)) == Character.digit(str.charAt(i10), 10)) {
                return true;
            }
        }
        return false;
    }

    public static int S(CharSequence charSequence) {
        int length = charSequence.length();
        int i10 = 0;
        for (int i11 = length - 1; i11 >= 0; i11 -= 2) {
            int charAt = charSequence.charAt(i11) - '0';
            if (charAt < 0 || charAt > 9) {
                throw C3374b.a();
            }
            i10 += charAt;
        }
        int i12 = i10 * 3;
        for (int i13 = length - 2; i13 >= 0; i13 -= 2) {
            int charAt2 = charSequence.charAt(i13) - '0';
            if (charAt2 < 0 || charAt2 > 9) {
                throw C3374b.a();
            }
            i12 += charAt2;
        }
        return (1000 - i12) % 10;
    }
}
