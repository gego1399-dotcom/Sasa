package V3;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: V3.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0971a extends E {
    @Override // V3.E
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof C0971a) && super.equals(obj)) {
            if (Intrinsics.areEqual(null, null)) {
                return true;
            }
        }
        return false;
    }

    @Override // V3.E
    public final int hashCode() {
        return super.hashCode() * 961;
    }
}
