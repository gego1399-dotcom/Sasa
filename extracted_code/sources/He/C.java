package He;

import kotlin.jvm.internal.Intrinsics;
import wl.AbstractC5155i0;

@sl.g
/* loaded from: classes.dex */
public final class C {
    public static final B Companion = new B();

    /* renamed from: a, reason: collision with root package name */
    public final int f6322a;

    /* renamed from: b, reason: collision with root package name */
    public final String f6323b;

    public /* synthetic */ C(int i10, int i11, String str) {
        if (3 != (i10 & 3)) {
            AbstractC5155i0.j(i10, 3, A.f6321a.getDescriptor());
            throw null;
        }
        this.f6322a = i11;
        this.f6323b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C)) {
            return false;
        }
        C c2 = (C) obj;
        return this.f6322a == c2.f6322a && Intrinsics.areEqual(this.f6323b, c2.f6323b);
    }

    public final int hashCode() {
        return this.f6323b.hashCode() + (Integer.hashCode(this.f6322a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProcessData(pid=");
        sb2.append(this.f6322a);
        sb2.append(", uuid=");
        return Rh.C.s(sb2, this.f6323b, ')');
    }

    public C(int i10, String uuid) {
        Intrinsics.d(uuid, "uuid");
        this.f6322a = i10;
        this.f6323b = uuid;
    }
}
