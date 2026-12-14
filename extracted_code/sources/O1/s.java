package o1;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class s {

    /* renamed from: c, reason: collision with root package name */
    public static final s f53352c = new s(2, false);

    /* renamed from: d, reason: collision with root package name */
    public static final s f53353d = new s(1, true);

    /* renamed from: a, reason: collision with root package name */
    public final int f53354a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f53355b;

    public s(int i10, boolean z5) {
        this.f53354a = i10;
        this.f53355b = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f53354a == sVar.f53354a && this.f53355b == sVar.f53355b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f53355b) + (Integer.hashCode(this.f53354a) * 31);
    }

    public final String toString() {
        return Intrinsics.areEqual(this, f53352c) ? "TextMotion.Static" : Intrinsics.areEqual(this, f53353d) ? "TextMotion.Animated" : "Invalid";
    }
}
