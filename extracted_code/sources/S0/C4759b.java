package s0;

import kotlin.jvm.internal.Intrinsics;
import q1.q;

/* renamed from: s0.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4759b {

    /* renamed from: a, reason: collision with root package name */
    public final Integer f54717a;

    public C4759b(q qVar, Integer num) {
        this.f54717a = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4759b) {
            return Intrinsics.areEqual(null, null) && Intrinsics.areEqual(this.f54717a, ((C4759b) obj).f54717a);
        }
        return false;
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        return "ComposeStackTraceFrame(sourceInfo=" + ((Object) null) + ", groupOffset=" + this.f54717a + ')';
    }
}
