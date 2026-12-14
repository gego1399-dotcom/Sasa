package Ie;

import Rh.C;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f7939a;

    public e(String sessionId) {
        Intrinsics.d(sessionId, "sessionId");
        this.f7939a = sessionId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.areEqual(this.f7939a, ((e) obj).f7939a);
    }

    public final int hashCode() {
        return this.f7939a.hashCode();
    }

    public final String toString() {
        return C.s(new StringBuilder("SessionDetails(sessionId="), this.f7939a, ')');
    }
}
