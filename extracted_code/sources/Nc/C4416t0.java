package nc;

import android.os.Bundle;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.EnumMap;
import java.util.Iterator;

/* renamed from: nc.t0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4416t0 {

    /* renamed from: c, reason: collision with root package name */
    public static final C4416t0 f52833c = new C4416t0(100);

    /* renamed from: a, reason: collision with root package name */
    public final EnumMap f52834a;

    /* renamed from: b, reason: collision with root package name */
    public final int f52835b;

    public C4416t0(int i10) {
        EnumMap enumMap = new EnumMap(EnumC4414s0.class);
        this.f52834a = enumMap;
        EnumC4414s0 enumC4414s0 = EnumC4414s0.AD_STORAGE;
        EnumC4411q0 enumC4411q0 = EnumC4411q0.UNINITIALIZED;
        enumMap.put((EnumMap) enumC4414s0, (EnumC4414s0) enumC4411q0);
        enumMap.put((EnumMap) EnumC4414s0.ANALYTICS_STORAGE, (EnumC4414s0) enumC4411q0);
        this.f52835b = i10;
    }

    public static String a(int i10) {
        return i10 != -30 ? i10 != -20 ? i10 != -10 ? i10 != 0 ? i10 != 30 ? i10 != 90 ? i10 != 100 ? "OTHER" : GrsBaseInfo.CountryCodeSource.UNKNOWN : "REMOTE_CONFIG" : "1P_INIT" : "1P_API" : "MANIFEST" : "API" : "TCF";
    }

    public static C4416t0 b(int i10, Bundle bundle) {
        if (bundle == null) {
            return new C4416t0(i10);
        }
        EnumMap enumMap = new EnumMap(EnumC4414s0.class);
        for (EnumC4414s0 enumC4414s0 : EnumC4412r0.STORAGE.f52802a) {
            enumMap.put((EnumMap) enumC4414s0, (EnumC4414s0) d(bundle.getString(enumC4414s0.f52819a)));
        }
        return new C4416t0(enumMap, i10);
    }

    public static C4416t0 c(int i10, String str) {
        EnumMap enumMap = new EnumMap(EnumC4414s0.class);
        EnumC4414s0[] enumC4414s0Arr = EnumC4412r0.STORAGE.f52802a;
        for (int i11 = 0; i11 < enumC4414s0Arr.length; i11++) {
            String str2 = str == null ? "" : str;
            EnumC4414s0 enumC4414s0 = enumC4414s0Arr[i11];
            int i12 = i11 + 2;
            if (i12 < str2.length()) {
                enumMap.put((EnumMap) enumC4414s0, (EnumC4414s0) e(str2.charAt(i12)));
            } else {
                enumMap.put((EnumMap) enumC4414s0, (EnumC4414s0) EnumC4411q0.UNINITIALIZED);
            }
        }
        return new C4416t0(enumMap, i10);
    }

    public static EnumC4411q0 d(String str) {
        EnumC4411q0 enumC4411q0 = EnumC4411q0.UNINITIALIZED;
        return str == null ? enumC4411q0 : str.equals("granted") ? EnumC4411q0.GRANTED : str.equals("denied") ? EnumC4411q0.DENIED : enumC4411q0;
    }

    public static EnumC4411q0 e(char c2) {
        return c2 != '+' ? c2 != '0' ? c2 != '1' ? EnumC4411q0.UNINITIALIZED : EnumC4411q0.GRANTED : EnumC4411q0.DENIED : EnumC4411q0.POLICY;
    }

    public static char h(EnumC4411q0 enumC4411q0) {
        if (enumC4411q0 == null) {
            return '-';
        }
        int ordinal = enumC4411q0.ordinal();
        if (ordinal == 1) {
            return '+';
        }
        if (ordinal != 2) {
            return ordinal != 3 ? '-' : '1';
        }
        return '0';
    }

    public static boolean l(int i10, int i11) {
        int i12 = -30;
        if (i10 == -20) {
            if (i11 == -30) {
                return true;
            }
            i10 = -20;
        }
        if (i10 != -30) {
            i12 = i10;
        } else if (i11 == -20) {
            return true;
        }
        return i12 == i11 || i10 < i11;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C4416t0)) {
            return false;
        }
        C4416t0 c4416t0 = (C4416t0) obj;
        for (EnumC4414s0 enumC4414s0 : EnumC4412r0.STORAGE.f52802a) {
            if (this.f52834a.get(enumC4414s0) != c4416t0.f52834a.get(enumC4414s0)) {
                return false;
            }
        }
        return this.f52835b == c4416t0.f52835b;
    }

    public final String f() {
        int ordinal;
        StringBuilder sb2 = new StringBuilder("G1");
        for (EnumC4414s0 enumC4414s0 : EnumC4412r0.STORAGE.f52802a) {
            EnumC4411q0 enumC4411q0 = (EnumC4411q0) this.f52834a.get(enumC4414s0);
            char c2 = '-';
            if (enumC4411q0 != null && (ordinal = enumC4411q0.ordinal()) != 0) {
                if (ordinal != 1) {
                    if (ordinal == 2) {
                        c2 = '0';
                    } else if (ordinal != 3) {
                    }
                }
                c2 = '1';
            }
            sb2.append(c2);
        }
        return sb2.toString();
    }

    public final String g() {
        StringBuilder sb2 = new StringBuilder("G1");
        for (EnumC4414s0 enumC4414s0 : EnumC4412r0.STORAGE.f52802a) {
            sb2.append(h((EnumC4411q0) this.f52834a.get(enumC4414s0)));
        }
        return sb2.toString();
    }

    public final int hashCode() {
        Iterator it = this.f52834a.values().iterator();
        int i10 = this.f52835b * 17;
        while (it.hasNext()) {
            i10 = (i10 * 31) + ((EnumC4411q0) it.next()).hashCode();
        }
        return i10;
    }

    public final boolean i(EnumC4414s0 enumC4414s0) {
        return ((EnumC4411q0) this.f52834a.get(enumC4414s0)) != EnumC4411q0.DENIED;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0045 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final nc.C4416t0 j(nc.C4416t0 r9) {
        /*
            r8 = this;
            java.util.EnumMap r0 = new java.util.EnumMap
            java.lang.Class<nc.s0> r1 = nc.EnumC4414s0.class
            r0.<init>(r1)
            nc.r0 r1 = nc.EnumC4412r0.STORAGE
            nc.s0[] r1 = r1.f52802a
            int r2 = r1.length
            r3 = 0
        Ld:
            if (r3 >= r2) goto L48
            r4 = r1[r3]
            java.util.EnumMap r5 = r8.f52834a
            java.lang.Object r5 = r5.get(r4)
            nc.q0 r5 = (nc.EnumC4411q0) r5
            java.util.EnumMap r6 = r9.f52834a
            java.lang.Object r6 = r6.get(r4)
            nc.q0 r6 = (nc.EnumC4411q0) r6
            if (r5 != 0) goto L24
            goto L31
        L24:
            if (r6 == 0) goto L40
            nc.q0 r7 = nc.EnumC4411q0.UNINITIALIZED
            if (r5 != r7) goto L2b
            goto L31
        L2b:
            if (r6 == r7) goto L40
            nc.q0 r7 = nc.EnumC4411q0.POLICY
            if (r5 != r7) goto L33
        L31:
            r5 = r6
            goto L40
        L33:
            if (r6 == r7) goto L40
            nc.q0 r7 = nc.EnumC4411q0.DENIED
            if (r5 == r7) goto L3f
            if (r6 != r7) goto L3c
            goto L3f
        L3c:
            nc.q0 r5 = nc.EnumC4411q0.GRANTED
            goto L40
        L3f:
            r5 = r7
        L40:
            if (r5 == 0) goto L45
            r0.put(r4, r5)
        L45:
            int r3 = r3 + 1
            goto Ld
        L48:
            nc.t0 r9 = new nc.t0
            r1 = 100
            r9.<init>(r0, r1)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.C4416t0.j(nc.t0):nc.t0");
    }

    public final C4416t0 k(C4416t0 c4416t0) {
        EnumMap enumMap = new EnumMap(EnumC4414s0.class);
        for (EnumC4414s0 enumC4414s0 : EnumC4412r0.STORAGE.f52802a) {
            EnumC4411q0 enumC4411q0 = (EnumC4411q0) this.f52834a.get(enumC4414s0);
            if (enumC4411q0 == EnumC4411q0.UNINITIALIZED) {
                enumC4411q0 = (EnumC4411q0) c4416t0.f52834a.get(enumC4414s0);
            }
            if (enumC4411q0 != null) {
                enumMap.put((EnumMap) enumC4414s0, (EnumC4414s0) enumC4411q0);
            }
        }
        return new C4416t0(enumMap, this.f52835b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("source=");
        sb2.append(a(this.f52835b));
        for (EnumC4414s0 enumC4414s0 : EnumC4412r0.STORAGE.f52802a) {
            sb2.append(",");
            sb2.append(enumC4414s0.f52819a);
            sb2.append(ContainerUtils.KEY_VALUE_DELIMITER);
            EnumC4411q0 enumC4411q0 = (EnumC4411q0) this.f52834a.get(enumC4414s0);
            if (enumC4411q0 == null) {
                enumC4411q0 = EnumC4411q0.UNINITIALIZED;
            }
            sb2.append(enumC4411q0);
        }
        return sb2.toString();
    }

    public C4416t0(EnumMap enumMap, int i10) {
        EnumMap enumMap2 = new EnumMap(EnumC4414s0.class);
        this.f52834a = enumMap2;
        enumMap2.putAll(enumMap);
        this.f52835b = i10;
    }
}
