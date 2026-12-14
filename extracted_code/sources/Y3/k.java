package Y3;

import P4.y;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class k extends y {

    /* renamed from: k, reason: collision with root package name */
    public final b f18625k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(b latestEvent) {
        super(12);
        Intrinsics.d(latestEvent, "latestEvent");
        this.f18625k = latestEvent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && k.class == obj.getClass() && Intrinsics.areEqual(this.f18625k, ((k) obj).f18625k);
    }

    @Override // P4.y
    public final int hashCode() {
        return this.f18625k.hashCode() - 31;
    }

    @Override // P4.y
    public final String toString() {
        return "InProgress(latestEvent=" + this.f18625k + ", direction=-1)";
    }
}
