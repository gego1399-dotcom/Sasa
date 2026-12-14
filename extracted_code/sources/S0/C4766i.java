package s0;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: s0.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4766i {

    /* renamed from: a, reason: collision with root package name */
    public final int f54723a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f54724b;

    public C4766i(int i10, Integer num) {
        this.f54723a = i10;
        this.f54724b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4766i)) {
            return false;
        }
        C4766i c4766i = (C4766i) obj;
        return this.f54723a == c4766i.f54723a && Intrinsics.areEqual(this.f54724b, c4766i.f54724b);
    }

    public final int hashCode() {
        int hashCode = Integer.hashCode(this.f54723a) * 31;
        Integer num = this.f54724b;
        return hashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "ObjectLocation(group=" + this.f54723a + ", dataOffset=" + this.f54724b + ')';
    }
}
