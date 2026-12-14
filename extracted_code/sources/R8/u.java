package R8;

import A.B;
import kotlin.jvm.internal.Intrinsics;
import wl.AbstractC5155i0;

@sl.g
/* loaded from: classes3.dex */
public final class u {
    public static final t Companion = new t();

    /* renamed from: a, reason: collision with root package name */
    public final f f13809a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f13810b;

    /* renamed from: c, reason: collision with root package name */
    public final String f13811c;

    public /* synthetic */ u(int i10, f fVar, boolean z5, String str) {
        if (7 != (i10 & 7)) {
            AbstractC5155i0.j(i10, 7, s.f13808a.getDescriptor());
            throw null;
        }
        this.f13809a = fVar;
        this.f13810b = z5;
        this.f13811c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Intrinsics.areEqual(this.f13809a, uVar.f13809a) && this.f13810b == uVar.f13810b && Intrinsics.areEqual(this.f13811c, uVar.f13811c);
    }

    public final int hashCode() {
        int h6 = B.h(this.f13809a.hashCode() * 31, 31, this.f13810b);
        String str = this.f13811c;
        return h6 + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RespondChallengeResponse(challenge=");
        sb2.append(this.f13809a);
        sb2.append(", success=");
        sb2.append(this.f13810b);
        sb2.append(", clientToken=");
        return B.q(sb2, this.f13811c, ")");
    }
}
