package M0;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: M0.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0582a implements t {

    /* renamed from: b, reason: collision with root package name */
    public final int f9973b;

    public C0582a(int i10) {
        this.f9973b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(C0582a.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.b(obj, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.AndroidPointerIconType");
        return this.f9973b == ((C0582a) obj).f9973b;
    }

    public final int hashCode() {
        return this.f9973b;
    }

    public final String toString() {
        return j0.f.j(new StringBuilder("AndroidPointerIcon(type="), this.f9973b, ')');
    }
}
