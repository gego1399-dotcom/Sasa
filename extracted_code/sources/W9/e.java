package W9;

import aa.C1135a;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final Y9.a f17818a;

    /* renamed from: b, reason: collision with root package name */
    public final C1135a f17819b;

    public e(Y9.a state, C1135a style) {
        Intrinsics.d(state, "state");
        Intrinsics.d(style, "style");
        this.f17818a = state;
        this.f17819b = style;
    }

    public static e a(e eVar) {
        Y9.a state = eVar.f17818a;
        C1135a style = eVar.f17819b;
        eVar.getClass();
        Intrinsics.d(state, "state");
        Intrinsics.d(style, "style");
        return new e(state, style);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.areEqual(this.f17818a, eVar.f17818a) && Intrinsics.areEqual(this.f17819b, eVar.f17819b);
    }

    public final int hashCode() {
        return this.f17819b.hashCode() + (this.f17818a.hashCode() * 31);
    }

    public final String toString() {
        return "InputComponentViewItem(state=" + this.f17818a + ", style=" + this.f17819b + ")";
    }
}
