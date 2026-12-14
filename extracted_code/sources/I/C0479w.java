package I;

import kotlin.jvm.internal.Intrinsics;
import t0.C4822c;
import t0.C4828i;

/* renamed from: I.w, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0479w extends AbstractC0461d {
    @Override // I.AbstractC0461d
    public final int b(int i10, q1.t tVar) {
        return Math.round((1 - 1.0f) * ((i10 + 0) / 2.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0479w)) {
            return false;
        }
        C4828i c4828i = C4822c.f54980j;
        return Intrinsics.areEqual(c4828i, c4828i);
    }

    public final int hashCode() {
        return Float.hashCode(-1.0f);
    }

    public final String toString() {
        return "VerticalCrossAxisAlignment(vertical=" + C4822c.f54980j + ')';
    }
}
