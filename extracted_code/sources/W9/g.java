package W9;

import aa.C1136b;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final Y9.b f17832a;

    /* renamed from: b, reason: collision with root package name */
    public final C1136b f17833b;

    public g(Y9.b state, C1136b style) {
        Intrinsics.d(state, "state");
        Intrinsics.d(style, "style");
        this.f17832a = state;
        this.f17833b = style;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.areEqual(this.f17832a, gVar.f17832a) && Intrinsics.areEqual(this.f17833b, gVar.f17833b);
    }

    public final int hashCode() {
        return this.f17833b.hashCode() + (this.f17832a.hashCode() * 31);
    }

    public final String toString() {
        return "InputFieldViewItem(state=" + this.f17832a + ", style=" + this.f17833b + ")";
    }
}
