package G9;

import A.B;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: e, reason: collision with root package name */
    public static final Lazy f5704e = LazyKt.lazy(new E5.c(25));

    /* renamed from: a, reason: collision with root package name */
    public final List f5705a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f5706b;

    /* renamed from: c, reason: collision with root package name */
    public final Q9.a f5707c;

    /* renamed from: d, reason: collision with root package name */
    public final int f5708d;

    public g() {
        this(P9.a.f12401b, false, null, 60);
    }

    public static g a(g gVar, List otpCodes, boolean z5, Q9.a aVar, int i10, int i11) {
        if ((i11 & 1) != 0) {
            otpCodes = gVar.f5705a;
        }
        if ((i11 & 2) != 0) {
            z5 = gVar.f5706b;
        }
        if ((i11 & 4) != 0) {
            aVar = gVar.f5707c;
        }
        if ((i11 & 8) != 0) {
            i10 = gVar.f5708d;
        }
        gVar.getClass();
        Intrinsics.d(otpCodes, "otpCodes");
        return new g(otpCodes, z5, aVar, i10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.areEqual(this.f5705a, gVar.f5705a) && this.f5706b == gVar.f5706b && this.f5707c == gVar.f5707c && this.f5708d == gVar.f5708d;
    }

    public final int hashCode() {
        int h6 = B.h(this.f5705a.hashCode() * 31, 31, this.f5706b);
        Q9.a aVar = this.f5707c;
        return Integer.hashCode(this.f5708d) + ((h6 + (aVar == null ? 0 : aVar.hashCode())) * 31);
    }

    public final String toString() {
        return "OTPViewState(otpCodes=" + this.f5705a + ", isLoading=" + this.f5706b + ", errorCode=" + this.f5707c + ", timeLeftInSeconds=" + this.f5708d + ")";
    }

    public g(List otpCodes, boolean z5, Q9.a aVar, int i10) {
        Intrinsics.d(otpCodes, "otpCodes");
        this.f5705a = otpCodes;
        this.f5706b = z5;
        this.f5707c = aVar;
        this.f5708d = i10;
    }
}
