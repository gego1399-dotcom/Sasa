package R8;

import A.B;
import kotlin.jvm.internal.Intrinsics;
import wl.AbstractC5155i0;

@sl.g
/* loaded from: classes3.dex */
public final class i {
    public static final h Companion = new h();

    /* renamed from: a, reason: collision with root package name */
    public final String f13797a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13798b;

    public /* synthetic */ i(int i10, String str, String str2) {
        if (3 != (i10 & 3)) {
            AbstractC5155i0.j(i10, 3, g.f13796a.getDescriptor());
            throw null;
        }
        this.f13797a = str;
        this.f13798b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.areEqual(this.f13797a, iVar.f13797a) && Intrinsics.areEqual(this.f13798b, iVar.f13798b);
    }

    public final int hashCode() {
        return this.f13798b.hashCode() + (this.f13797a.hashCode() * 31);
    }

    public final String toString() {
        return B.o("CreateHintRequest(type=", this.f13797a, ", email=", this.f13798b, ")");
    }

    public i(String email) {
        Intrinsics.d(email, "email");
        this.f13797a = "email";
        this.f13798b = email;
    }
}
