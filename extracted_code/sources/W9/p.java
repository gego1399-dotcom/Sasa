package W9;

import aa.C1138d;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final C1138d f17848a;

    /* renamed from: b, reason: collision with root package name */
    public final Y9.d f17849b;

    public p(C1138d style, Y9.d state) {
        Intrinsics.d(style, "style");
        Intrinsics.d(state, "state");
        this.f17848a = style;
        this.f17849b = state;
    }

    public static p a(p pVar, C1138d style, Y9.d state, int i10) {
        if ((i10 & 1) != 0) {
            style = pVar.f17848a;
        }
        if ((i10 & 2) != 0) {
            state = pVar.f17849b;
        }
        pVar.getClass();
        Intrinsics.d(style, "style");
        Intrinsics.d(state, "state");
        return new p(style, state);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.areEqual(this.f17848a, pVar.f17848a) && Intrinsics.areEqual(this.f17849b, pVar.f17849b);
    }

    public final int hashCode() {
        return this.f17849b.hashCode() + (this.f17848a.hashCode() * 31);
    }

    public final String toString() {
        return "TextLabelViewItem(style=" + this.f17848a + ", state=" + this.f17849b + ")";
    }
}
