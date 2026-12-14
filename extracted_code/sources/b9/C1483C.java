package b9;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import wl.AbstractC5155i0;

@sl.g
/* renamed from: b9.C, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1483C {
    public static final C1482B Companion = new C1482B();

    /* renamed from: d, reason: collision with root package name */
    public static final Lazy[] f22883d = {null, LazyKt.a(kotlin.j.f50883a, new b6.n(20)), null};

    /* renamed from: a, reason: collision with root package name */
    public final int f22884a;

    /* renamed from: b, reason: collision with root package name */
    public final EnumC1484D f22885b;

    /* renamed from: c, reason: collision with root package name */
    public final String f22886c;

    public /* synthetic */ C1483C(int i10, int i11, EnumC1484D enumC1484D, String str) {
        if (7 != (i10 & 7)) {
            AbstractC5155i0.j(i10, 7, C1481A.f22882a.getDescriptor());
            throw null;
        }
        this.f22884a = i11;
        this.f22885b = enumC1484D;
        this.f22886c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1483C)) {
            return false;
        }
        C1483C c1483c = (C1483C) obj;
        return this.f22884a == c1483c.f22884a && this.f22885b == c1483c.f22885b && Intrinsics.areEqual(this.f22886c, c1483c.f22886c);
    }

    public final int hashCode() {
        return this.f22886c.hashCode() + ((this.f22885b.hashCode() + (Integer.hashCode(this.f22884a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Hint(ordinal=");
        sb2.append(this.f22884a);
        sb2.append(", type=");
        sb2.append(this.f22885b);
        sb2.append(", value=");
        return A.B.q(sb2, this.f22886c, ")");
    }
}
