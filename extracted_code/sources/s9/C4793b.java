package s9;

import A.B;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: s9.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4793b extends AbstractC4795d {

    /* renamed from: a, reason: collision with root package name */
    public final String f54859a;

    public C4793b(String str) {
        this.f54859a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4793b) && Intrinsics.areEqual(this.f54859a, ((C4793b) obj).f54859a);
    }

    public final int hashCode() {
        String str = this.f54859a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return B.m("Failure(declineReason=", this.f54859a, ")");
    }
}
