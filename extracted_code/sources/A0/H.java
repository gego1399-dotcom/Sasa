package A0;

import kotlin.jvm.internal.Intrinsics;
import z0.C5365c;

/* loaded from: classes3.dex */
public final class H extends M {

    /* renamed from: e, reason: collision with root package name */
    public final C5365c f234e;

    public H(C5365c c5365c) {
        this.f234e = c5365c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof H) {
            return Intrinsics.areEqual(this.f234e, ((H) obj).f234e);
        }
        return false;
    }

    public final int hashCode() {
        return this.f234e.hashCode();
    }

    @Override // A0.M
    public final C5365c n() {
        return this.f234e;
    }
}
