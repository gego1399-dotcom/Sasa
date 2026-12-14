package Z8;

import A.B;
import d9.EnumC2872d;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: e, reason: collision with root package name */
    public static final Lazy f19165e = LazyKt.lazy(new W8.c(28));

    /* renamed from: a, reason: collision with root package name */
    public final List f19166a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f19167b;

    /* renamed from: c, reason: collision with root package name */
    public final EnumC2872d f19168c;

    /* renamed from: d, reason: collision with root package name */
    public final int f19169d;

    public d(List otpCodes, boolean z5, EnumC2872d enumC2872d, int i10) {
        Intrinsics.d(otpCodes, "otpCodes");
        this.f19166a = otpCodes;
        this.f19167b = z5;
        this.f19168c = enumC2872d;
        this.f19169d = i10;
    }

    public static d a(d dVar, List otpCodes, boolean z5, EnumC2872d enumC2872d, int i10, int i11) {
        if ((i11 & 1) != 0) {
            otpCodes = dVar.f19166a;
        }
        if ((i11 & 2) != 0) {
            z5 = dVar.f19167b;
        }
        if ((i11 & 4) != 0) {
            enumC2872d = dVar.f19168c;
        }
        if ((i11 & 8) != 0) {
            i10 = dVar.f19169d;
        }
        dVar.getClass();
        Intrinsics.d(otpCodes, "otpCodes");
        return new d(otpCodes, z5, enumC2872d, i10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.areEqual(this.f19166a, dVar.f19166a) && this.f19167b == dVar.f19167b && this.f19168c == dVar.f19168c && this.f19169d == dVar.f19169d;
    }

    public final int hashCode() {
        int h6 = B.h(this.f19166a.hashCode() * 31, 31, this.f19167b);
        EnumC2872d enumC2872d = this.f19168c;
        return Integer.hashCode(this.f19169d) + ((h6 + (enumC2872d == null ? 0 : enumC2872d.hashCode())) * 31);
    }

    public final String toString() {
        return "OTPViewState(otpCodes=" + this.f19166a + ", isLoading=" + this.f19167b + ", errorCode=" + this.f19168c + ", timeLeftInSeconds=" + this.f19169d + ")";
    }
}
