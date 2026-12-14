package h1;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: h1.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3525d {

    /* renamed from: a, reason: collision with root package name */
    public final Object f46040a;

    public final boolean equals(Object obj) {
        if (obj instanceof C3525d) {
            return Intrinsics.areEqual(this.f46040a, ((C3525d) obj).f46040a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f46040a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "AsyncTypefaceResult(result=" + this.f46040a + ')';
    }
}
