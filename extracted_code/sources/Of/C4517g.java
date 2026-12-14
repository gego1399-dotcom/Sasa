package of;

import a.AbstractC1046a;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import java.util.EnumMap;
import kf.C4039b;

/* renamed from: of.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4517g extends AbstractC1046a {

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f53496b = {1, 1, 1, 1};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f53497c = {3, 1, 1};

    /* renamed from: d, reason: collision with root package name */
    public static final int[][] f53498d = {new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53499a;

    public /* synthetic */ C4517g(int i10) {
        this.f53499a = i10;
    }

    public static void Y(boolean[] zArr, int i10, int[] iArr) {
        int length = iArr.length;
        int i11 = 0;
        while (i11 < length) {
            int i12 = i10 + 1;
            zArr[i10] = iArr[i11] != 0;
            i11++;
            i10 = i12;
        }
    }

    public static int Z(int i10, String str) {
        int i11 = 0;
        int i12 = 1;
        for (int length = str.length() - 1; length >= 0; length--) {
            i11 += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(str.charAt(length)) * i12;
            i12++;
            if (i12 > i10) {
                i12 = 1;
            }
        }
        return i11 % 47;
    }

    public static int a0(int i10, String str) {
        char charAt;
        int length = str.length();
        if (i10 < length) {
            char charAt2 = str.charAt(i10);
            if (charAt2 == 241) {
                return 4;
            }
            if (charAt2 >= '0' && charAt2 <= '9') {
                int i11 = i10 + 1;
                return (i11 < length && (charAt = str.charAt(i11)) >= '0' && charAt <= '9') ? 3 : 2;
            }
        }
        return 1;
    }

    public static void b0(int i10, int[] iArr) {
        for (int i11 = 0; i11 < 9; i11++) {
            int i12 = 1;
            if (((1 << (8 - i11)) & i10) != 0) {
                i12 = 2;
            }
            iArr[i11] = i12;
        }
    }

    public static void c0(int i10, int[] iArr) {
        for (int i11 = 0; i11 < 9; i11++) {
            int i12 = 1;
            if (((1 << (8 - i11)) & i10) == 0) {
                i12 = 0;
            }
            iArr[i11] = i12;
        }
    }

    @Override // a.AbstractC1046a, gf.d
    public final C4039b g(String str, int i10, EnumMap enumMap) {
        switch (this.f53499a) {
            case 0:
                if (i10 == 9) {
                    return super.g(str, i10, enumMap);
                }
                throw new IllegalArgumentException("Can only encode ITF, but got ".concat(AbstractC1704b.x(i10)));
            case 1:
                if (i10 == 5) {
                    return super.g(str, i10, enumMap);
                }
                throw new IllegalArgumentException("Can only encode CODE_128, but got ".concat(AbstractC1704b.x(i10)));
            case 2:
                if (i10 == 3) {
                    return super.g(str, i10, enumMap);
                }
                throw new IllegalArgumentException("Can only encode CODE_39, but got ".concat(AbstractC1704b.x(i10)));
            default:
                if (i10 == 4) {
                    return super.g(str, i10, enumMap);
                }
                throw new IllegalArgumentException("Can only encode CODE_93, but got ".concat(AbstractC1704b.x(i10)));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:185:0x029c, code lost:
    
        if (a0(r7 + 3, r1) == 3) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x029e, code lost:
    
        r13 = 99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x02ac, code lost:
    
        if (r15 == 2) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x02b7, code lost:
    
        if (r12 == 3) goto L134;
     */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0311 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x024f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02f6  */
    @Override // a.AbstractC1046a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean[] u(java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 1022
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: of.C4517g.u(java.lang.String):boolean[]");
    }
}
