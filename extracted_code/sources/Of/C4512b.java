package of;

import a.AbstractC1046a;

/* renamed from: of.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4512b extends AbstractC1046a {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f53486a;

    /* renamed from: b, reason: collision with root package name */
    public static final char[] f53487b = {'T', 'N', '*', 'E'};

    /* renamed from: c, reason: collision with root package name */
    public static final char[] f53488c = {'/', ':', '+', '.'};

    /* renamed from: d, reason: collision with root package name */
    public static final char f53489d;

    static {
        char[] cArr = {'A', 'B', 'C', 'D'};
        f53486a = cArr;
        f53489d = cArr[0];
    }

    @Override // a.AbstractC1046a
    public final boolean[] u(String str) {
        int i10;
        int length = str.length();
        char c2 = f53489d;
        if (length < 2) {
            str = c2 + str + c2;
        } else {
            char upperCase = Character.toUpperCase(str.charAt(0));
            char upperCase2 = Character.toUpperCase(str.charAt(str.length() - 1));
            char[] cArr = f53486a;
            boolean R5 = AbstractC4511a.R(cArr, upperCase);
            boolean R10 = AbstractC4511a.R(cArr, upperCase2);
            char[] cArr2 = f53487b;
            boolean R11 = AbstractC4511a.R(cArr2, upperCase);
            boolean R12 = AbstractC4511a.R(cArr2, upperCase2);
            if (R5) {
                if (!R10) {
                    throw new IllegalArgumentException("Invalid start/end guards: ".concat(str));
                }
            } else if (!R11) {
                if (R10 || R12) {
                    throw new IllegalArgumentException("Invalid start/end guards: ".concat(str));
                }
                str = c2 + str + c2;
            } else if (!R12) {
                throw new IllegalArgumentException("Invalid start/end guards: ".concat(str));
            }
        }
        int i11 = 20;
        for (int i12 = 1; i12 < str.length() - 1; i12++) {
            if (Character.isDigit(str.charAt(i12)) || str.charAt(i12) == '-' || str.charAt(i12) == '$') {
                i11 += 9;
            } else {
                if (!AbstractC4511a.R(f53488c, str.charAt(i12))) {
                    throw new IllegalArgumentException("Cannot encode : '" + str.charAt(i12) + '\'');
                }
                i11 += 10;
            }
        }
        boolean[] zArr = new boolean[(str.length() - 1) + i11];
        int i13 = 0;
        for (int i14 = 0; i14 < str.length(); i14++) {
            char upperCase3 = Character.toUpperCase(str.charAt(i14));
            if (i14 == 0 || i14 == str.length() - 1) {
                if (upperCase3 == '*') {
                    upperCase3 = 'C';
                } else if (upperCase3 == 'E') {
                    upperCase3 = 'D';
                } else if (upperCase3 == 'N') {
                    upperCase3 = 'B';
                } else if (upperCase3 == 'T') {
                    upperCase3 = 'A';
                }
            }
            int i15 = 0;
            while (true) {
                char[] cArr3 = AbstractC4511a.f53484a;
                if (i15 >= cArr3.length) {
                    i10 = 0;
                    break;
                }
                if (upperCase3 == cArr3[i15]) {
                    i10 = AbstractC4511a.f53485b[i15];
                    break;
                }
                i15++;
            }
            int i16 = 0;
            int i17 = 0;
            boolean z5 = true;
            while (i16 < 7) {
                zArr[i13] = z5;
                i13++;
                if (((i10 >> (6 - i16)) & 1) == 0 || i17 == 1) {
                    z5 = !z5;
                    i16++;
                    i17 = 0;
                } else {
                    i17++;
                }
            }
            if (i14 < str.length() - 1) {
                zArr[i13] = false;
                i13++;
            }
        }
        return zArr;
    }
}
