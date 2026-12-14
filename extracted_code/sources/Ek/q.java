package Ek;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class q extends r {

    /* renamed from: a, reason: collision with root package name */
    public final f f4306a;

    public q(f fVar) {
        this.f4306a = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q) && Intrinsics.areEqual(this.f4306a, ((q) obj).f4306a);
    }

    public final int hashCode() {
        return this.f4306a.hashCode();
    }

    public final String toString() {
        return "NormalClass(value=" + this.f4306a + ')';
    }
}
