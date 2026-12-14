package R8;

import A.B;
import Rh.C;
import kotlin.jvm.internal.Intrinsics;
import wl.AbstractC5155i0;

@sl.g
/* loaded from: classes3.dex */
public final class f {
    public static final e Companion = new e();

    /* renamed from: a, reason: collision with root package name */
    public final String f13792a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13793b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13794c;

    /* renamed from: d, reason: collision with root package name */
    public final int f13795d;

    public /* synthetic */ f(String str, int i10, int i11, int i12, String str2) {
        if (15 != (i10 & 15)) {
            AbstractC5155i0.j(i10, 15, d.f13791a.getDescriptor());
            throw null;
        }
        this.f13792a = str;
        this.f13793b = str2;
        this.f13794c = i11;
        this.f13795d = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.areEqual(this.f13792a, fVar.f13792a) && Intrinsics.areEqual(this.f13793b, fVar.f13793b) && this.f13794c == fVar.f13794c && this.f13795d == fVar.f13795d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f13795d) + B.e(this.f13794c, C.e(this.f13792a.hashCode() * 31, 31, this.f13793b), 31);
    }

    public final String toString() {
        StringBuilder p10 = j0.f.p("CreateChallengeResponse(id=", this.f13792a, ", expiresAt=", this.f13793b, ", attemptCount=");
        p10.append(this.f13794c);
        p10.append(", maxAttemptCount=");
        p10.append(this.f13795d);
        p10.append(")");
        return p10.toString();
    }
}
