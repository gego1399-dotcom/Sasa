package h0;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class Q {

    /* renamed from: a, reason: collision with root package name */
    public final Integer f45760a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f45761b;

    public Q(Integer num, Object obj) {
        this.f45760a = num;
        this.f45761b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q)) {
            return false;
        }
        Q q5 = (Q) obj;
        return Intrinsics.areEqual(this.f45760a, q5.f45760a) && Intrinsics.areEqual(this.f45761b, q5.f45761b);
    }

    public final int hashCode() {
        int hashCode = this.f45760a.hashCode() * 31;
        Object obj = this.f45761b;
        return (obj instanceof Enum ? ((Enum) obj).ordinal() : obj != null ? obj.hashCode() : 0) + hashCode;
    }

    public final String toString() {
        return "JoinedKey(left=" + this.f45760a + ", right=" + this.f45761b + ')';
    }
}
