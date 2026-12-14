package bl;

import E6.v;
import com.adjust.sdk.Constants;
import com.huawei.hms.android.HwBuildEx;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class d implements Comparable, Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final d f23228c = new d(-31557014167219200L, 0);

    /* renamed from: d, reason: collision with root package name */
    public static final d f23229d = new d(31556889864403199L, 999999999);

    /* renamed from: a, reason: collision with root package name */
    public final long f23230a;

    /* renamed from: b, reason: collision with root package name */
    public final int f23231b;

    public d(long j10, int i10) {
        this.f23230a = j10;
        this.f23231b = i10;
        if (-31557014167219200L > j10 || j10 >= 31556889864403200L) {
            throw new IllegalArgumentException("Instant exceeds minimum or maximum instant");
        }
    }

    private final void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        v vVar = e.f23232a;
        h hVar = new h();
        hVar.f23237a = this.f23230a;
        hVar.f23238b = this.f23231b;
        return hVar;
    }

    public final long a(d other) {
        Intrinsics.d(other, "other");
        io.sentry.util.g gVar = C1543a.f23213b;
        return C1543a.g(za.f.B0(this.f23230a - other.f23230a, c.f23222e), za.f.A0(this.f23231b - other.f23231b, c.f23219b));
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        d other = (d) obj;
        Intrinsics.d(other, "other");
        int f6 = Intrinsics.f(this.f23230a, other.f23230a);
        return f6 != 0 ? f6 : Intrinsics.e(this.f23231b, other.f23231b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f23230a == dVar.f23230a && this.f23231b == dVar.f23231b;
    }

    public final int hashCode() {
        return (this.f23231b * 51) + Long.hashCode(this.f23230a);
    }

    public final String toString() {
        long j10;
        int[] iArr;
        StringBuilder sb2 = new StringBuilder();
        long j11 = this.f23230a;
        long j12 = j11 / 86400;
        long j13 = 0;
        if ((j11 ^ 86400) < 0 && j12 * 86400 != j11) {
            j12--;
        }
        long j14 = j11 % 86400;
        int i10 = (int) (j14 + (86400 & (((j14 ^ 86400) & ((-j14) | j14)) >> 63)));
        long j15 = (j12 + 719528) - 60;
        if (j15 < 0) {
            long j16 = 146097;
            long j17 = ((j15 + 1) / j16) - 1;
            j10 = 0;
            j13 = Constants.MINIMAL_ERROR_STATUS_CODE * j17;
            j15 += (-j17) * j16;
        } else {
            j10 = 0;
        }
        long j18 = Constants.MINIMAL_ERROR_STATUS_CODE;
        long j19 = ((j18 * j15) + 591) / 146097;
        long j20 = 365;
        long j21 = 4;
        long j22 = 100;
        long j23 = j15 - ((j19 / j18) + (((j19 / j21) + (j20 * j19)) - (j19 / j22)));
        if (j23 < j10) {
            j19--;
            j23 = j15 - ((j19 / j18) + (((j19 / j21) + (j20 * j19)) - (j19 / j22)));
        }
        int i11 = (int) j23;
        int i12 = ((i11 * 5) + 2) / 153;
        int i13 = ((i12 + 2) % 12) + 1;
        int i14 = (i11 - (((i12 * 306) + 5) / 10)) + 1;
        int i15 = (int) (j19 + j13 + (i12 / 10));
        int i16 = i10 / 3600;
        int i17 = i10 - (i16 * 3600);
        int i18 = i17 / 60;
        int i19 = i17 - (i18 * 60);
        int i20 = 0;
        if (Math.abs(i15) < 1000) {
            StringBuilder sb3 = new StringBuilder();
            if (i15 >= 0) {
                sb3.append(i15 + HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
                Intrinsics.c(sb3.deleteCharAt(0), "deleteCharAt(...)");
            } else {
                sb3.append(i15 - HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
                Intrinsics.c(sb3.deleteCharAt(1), "deleteCharAt(...)");
            }
            sb2.append((CharSequence) sb3);
        } else {
            if (i15 >= 10000) {
                sb2.append('+');
            }
            sb2.append(i15);
        }
        sb2.append('-');
        f.a(sb2, sb2, i13);
        sb2.append('-');
        f.a(sb2, sb2, i14);
        sb2.append('T');
        f.a(sb2, sb2, i16);
        sb2.append(':');
        f.a(sb2, sb2, i18);
        sb2.append(':');
        f.a(sb2, sb2, i19);
        int i21 = this.f23231b;
        if (i21 != 0) {
            sb2.append('.');
            while (true) {
                int i22 = i20 + 1;
                iArr = f.f23233a;
                if (i21 % iArr[i22] != 0) {
                    break;
                }
                i20 = i22;
            }
            int i23 = i20 - (i20 % 3);
            String valueOf = String.valueOf((i21 / iArr[i23]) + iArr[9 - i23]);
            Intrinsics.b(valueOf, "null cannot be cast to non-null type java.lang.String");
            String substring = valueOf.substring(1);
            Intrinsics.c(substring, "substring(...)");
            sb2.append(substring);
        }
        sb2.append('Z');
        return sb2.toString();
    }
}
