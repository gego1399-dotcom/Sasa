package of;

import a.AbstractC1046a;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import gf.C3374b;
import java.util.EnumMap;
import kf.C4039b;

/* renamed from: of.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4516f extends AbstractC1046a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53495a;

    public /* synthetic */ C4516f(int i10) {
        this.f53495a = i10;
    }

    @Override // a.AbstractC1046a
    public final int E() {
        return 9;
    }

    @Override // a.AbstractC1046a, gf.d
    public final C4039b g(String str, int i10, EnumMap enumMap) {
        switch (this.f53495a) {
            case 0:
                if (i10 == 8) {
                    return super.g(str, i10, enumMap);
                }
                throw new IllegalArgumentException("Can only encode EAN_13, but got ".concat(AbstractC1704b.x(i10)));
            case 1:
                if (i10 == 7) {
                    return super.g(str, i10, enumMap);
                }
                throw new IllegalArgumentException("Can only encode EAN_8, but got ".concat(AbstractC1704b.x(i10)));
            default:
                if (i10 == 16) {
                    return super.g(str, i10, enumMap);
                }
                throw new IllegalArgumentException("Can only encode UPC_E, but got ".concat(AbstractC1704b.x(i10)));
        }
    }

    @Override // a.AbstractC1046a
    public final boolean[] u(String str) {
        switch (this.f53495a) {
            case 0:
                int length = str.length();
                if (length == 12) {
                    try {
                        str = str + AbstractC4518h.S(str);
                    } catch (C3374b e10) {
                        throw new IllegalArgumentException(e10);
                    }
                } else {
                    if (length != 13) {
                        throw new IllegalArgumentException("Requested contents should be 12 or 13 digits long, but got ".concat(String.valueOf(length)));
                    }
                    try {
                        if (!AbstractC4518h.R(str)) {
                            throw new IllegalArgumentException("Contents do not pass checksum");
                        }
                    } catch (C3374b unused) {
                        throw new IllegalArgumentException("Illegal contents");
                    }
                }
                int i10 = AbstractC4515e.f53493f[Character.digit(str.charAt(0), 10)];
                boolean[] zArr = new boolean[95];
                int i11 = AbstractC1046a.i(zArr, 0, AbstractC4518h.f53500a, true);
                for (int i12 = 1; i12 <= 6; i12++) {
                    int digit = Character.digit(str.charAt(i12), 10);
                    if (((i10 >> (6 - i12)) & 1) == 1) {
                        digit += 10;
                    }
                    i11 += AbstractC1046a.i(zArr, i11, AbstractC4518h.f53504e[digit], false);
                }
                int i13 = AbstractC1046a.i(zArr, i11, AbstractC4518h.f53501b, false) + i11;
                for (int i14 = 7; i14 <= 12; i14++) {
                    i13 += AbstractC1046a.i(zArr, i13, AbstractC4518h.f53503d[Character.digit(str.charAt(i14), 10)], true);
                }
                AbstractC1046a.i(zArr, i13, AbstractC4518h.f53500a, true);
                return zArr;
            case 1:
                int length2 = str.length();
                if (length2 == 7) {
                    try {
                        str = str + AbstractC4518h.S(str);
                    } catch (C3374b e11) {
                        throw new IllegalArgumentException(e11);
                    }
                } else {
                    if (length2 != 8) {
                        throw new IllegalArgumentException("Requested contents should be 8 digits long, but got ".concat(String.valueOf(length2)));
                    }
                    try {
                        if (!AbstractC4518h.R(str)) {
                            throw new IllegalArgumentException("Contents do not pass checksum");
                        }
                    } catch (C3374b unused2) {
                        throw new IllegalArgumentException("Illegal contents");
                    }
                }
                boolean[] zArr2 = new boolean[67];
                int i15 = AbstractC1046a.i(zArr2, 0, AbstractC4518h.f53500a, true);
                for (int i16 = 0; i16 <= 3; i16++) {
                    i15 += AbstractC1046a.i(zArr2, i15, AbstractC4518h.f53503d[Character.digit(str.charAt(i16), 10)], false);
                }
                int i17 = AbstractC1046a.i(zArr2, i15, AbstractC4518h.f53501b, false) + i15;
                for (int i18 = 4; i18 <= 7; i18++) {
                    i17 += AbstractC1046a.i(zArr2, i17, AbstractC4518h.f53503d[Character.digit(str.charAt(i18), 10)], true);
                }
                AbstractC1046a.i(zArr2, i17, AbstractC4518h.f53500a, true);
                return zArr2;
            default:
                int length3 = str.length();
                if (length3 == 7) {
                    try {
                        str = str + AbstractC4518h.S(AbstractC4515e.T(str));
                    } catch (C3374b e12) {
                        throw new IllegalArgumentException(e12);
                    }
                } else {
                    if (length3 != 8) {
                        throw new IllegalArgumentException("Requested contents should be 8 digits long, but got ".concat(String.valueOf(length3)));
                    }
                    try {
                        if (!AbstractC4518h.R(str)) {
                            throw new IllegalArgumentException("Contents do not pass checksum");
                        }
                    } catch (C3374b unused3) {
                        throw new IllegalArgumentException("Illegal contents");
                    }
                }
                int digit2 = Character.digit(str.charAt(0), 10);
                if (digit2 != 0 && digit2 != 1) {
                    throw new IllegalArgumentException("Number system must be 0 or 1");
                }
                int i19 = AbstractC4515e.f53494g[digit2][Character.digit(str.charAt(7), 10)];
                boolean[] zArr3 = new boolean[51];
                int i20 = AbstractC1046a.i(zArr3, 0, AbstractC4518h.f53500a, true);
                for (int i21 = 1; i21 <= 6; i21++) {
                    int digit3 = Character.digit(str.charAt(i21), 10);
                    if (((i19 >> (6 - i21)) & 1) == 1) {
                        digit3 += 10;
                    }
                    i20 += AbstractC1046a.i(zArr3, i20, AbstractC4518h.f53504e[digit3], false);
                }
                AbstractC1046a.i(zArr3, i20, AbstractC4518h.f53502c, false);
                return zArr3;
        }
    }
}
