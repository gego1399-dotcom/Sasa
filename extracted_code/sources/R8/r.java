package R8;

import A.B;
import kotlin.jvm.internal.Intrinsics;
import wl.AbstractC5155i0;

@sl.g
/* loaded from: classes3.dex */
public final class r {
    public static final q Companion = new q();

    /* renamed from: a, reason: collision with root package name */
    public final String f13807a;

    public /* synthetic */ r(int i10, String str) {
        if (1 == (i10 & 1)) {
            this.f13807a = str;
        } else {
            AbstractC5155i0.j(i10, 1, p.f13806a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r) && Intrinsics.areEqual(this.f13807a, ((r) obj).f13807a);
    }

    public final int hashCode() {
        return this.f13807a.hashCode();
    }

    public final String toString() {
        return B.m("RespondChallengeRequest(response=", this.f13807a, ")");
    }

    public r(String response) {
        Intrinsics.d(response, "response");
        this.f13807a = response;
    }
}
