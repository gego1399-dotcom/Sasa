package z2;

import C2.AbstractC0209b;
import android.text.TextUtils;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class S {

    /* renamed from: a, reason: collision with root package name */
    public final int f58807a;

    /* renamed from: b, reason: collision with root package name */
    public final String f58808b;

    /* renamed from: c, reason: collision with root package name */
    public final int f58809c;

    /* renamed from: d, reason: collision with root package name */
    public final androidx.media3.common.b[] f58810d;

    /* renamed from: e, reason: collision with root package name */
    public int f58811e;

    static {
        C2.P.L(0);
        C2.P.L(1);
    }

    public S(String str, androidx.media3.common.b... bVarArr) {
        P4.y.k(bVarArr.length > 0);
        this.f58808b = str;
        this.f58810d = bVarArr;
        this.f58807a = bVarArr.length;
        String str2 = bVarArr[0].n;
        this.f58809c = TextUtils.isEmpty(str2) ? E.i(bVarArr[0].m) : E.i(str2);
        String str3 = bVarArr[0].f21800d;
        str3 = (str3 == null || str3.equals("und")) ? "" : str3;
        int i10 = bVarArr[0].f21802f | 16384;
        for (int i11 = 1; i11 < bVarArr.length; i11++) {
            String str4 = bVarArr[i11].f21800d;
            if (!str3.equals((str4 == null || str4.equals("und")) ? "" : str4)) {
                b("languages", i11, bVarArr[0].f21800d, bVarArr[i11].f21800d);
                return;
            } else {
                if (i10 != (bVarArr[i11].f21802f | 16384)) {
                    b("role flags", i11, Integer.toBinaryString(bVarArr[0].f21802f), Integer.toBinaryString(bVarArr[i11].f21802f));
                    return;
                }
            }
        }
    }

    public static void b(String str, int i10, String str2, String str3) {
        StringBuilder p10 = j0.f.p("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        p10.append(str3);
        p10.append("' (track ");
        p10.append(i10);
        p10.append(")");
        AbstractC0209b.d("TrackGroup", "", new IllegalStateException(p10.toString()));
    }

    public final int a(androidx.media3.common.b bVar) {
        int i10 = 0;
        while (true) {
            androidx.media3.common.b[] bVarArr = this.f58810d;
            if (i10 >= bVarArr.length) {
                return -1;
            }
            if (bVar == bVarArr[i10]) {
                return i10;
            }
            i10++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && S.class == obj.getClass()) {
            S s6 = (S) obj;
            if (this.f58808b.equals(s6.f58808b) && Arrays.equals(this.f58810d, s6.f58810d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f58811e == 0) {
            this.f58811e = Arrays.hashCode(this.f58810d) + Rh.C.e(527, 31, this.f58808b);
        }
        return this.f58811e;
    }

    public final String toString() {
        return this.f58808b + ": " + Arrays.toString(this.f58810d);
    }
}
