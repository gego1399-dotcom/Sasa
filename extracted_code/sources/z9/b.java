package Z9;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final long f19180a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f19181b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f19182c;

    /* renamed from: d, reason: collision with root package name */
    public final W9.h f19183d;

    public b(long j10, Integer num, Integer num2, W9.h hVar) {
        this.f19180a = j10;
        this.f19181b = num;
        this.f19182c = num2;
        this.f19183d = hVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f19180a == bVar.f19180a && Intrinsics.areEqual(this.f19181b, bVar.f19181b) && Intrinsics.areEqual(this.f19182c, bVar.f19182c) && Intrinsics.areEqual(this.f19183d, bVar.f19183d);
    }

    public final int hashCode() {
        int hashCode = Long.hashCode(this.f19180a) * 31;
        Integer num = this.f19181b;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f19182c;
        int hashCode3 = (hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        W9.h hVar = this.f19183d;
        return hashCode3 + (hVar != null ? hVar.hashCode() : 0);
    }

    public final String toString() {
        return "ContainerStyle(color=" + this.f19180a + ", width=" + this.f19181b + ", height=" + this.f19182c + ", padding=" + this.f19183d + ")";
    }

    public /* synthetic */ b(W9.h hVar, int i10) {
        this(0L, null, null, (i10 & 8) != 0 ? null : hVar);
    }
}
