package jk;

import A.AbstractC0032a;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import rk.C4736h;
import rk.EnumC4735g;

/* renamed from: jk.r, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3989r {

    /* renamed from: a, reason: collision with root package name */
    public final C4736h f50248a;

    /* renamed from: b, reason: collision with root package name */
    public final Collection f50249b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f50250c;

    public C3989r(C4736h c4736h, Collection collection) {
        this(c4736h, collection, c4736h.f54658a == EnumC4735g.f54656c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3989r)) {
            return false;
        }
        C3989r c3989r = (C3989r) obj;
        return Intrinsics.areEqual(this.f50248a, c3989r.f50248a) && Intrinsics.areEqual(this.f50249b, c3989r.f50249b) && this.f50250c == c3989r.f50250c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int hashCode = (this.f50249b.hashCode() + (this.f50248a.hashCode() * 31)) * 31;
        boolean z5 = this.f50250c;
        int i10 = z5;
        if (z5 != 0) {
            i10 = 1;
        }
        return hashCode + i10;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("JavaDefaultQualifiers(nullabilityQualifier=");
        sb2.append(this.f50248a);
        sb2.append(", qualifierApplicabilityTypes=");
        sb2.append(this.f50249b);
        sb2.append(", definitelyNotNull=");
        return AbstractC0032a.h(sb2, this.f50250c, ')');
    }

    public C3989r(C4736h c4736h, Collection qualifierApplicabilityTypes, boolean z5) {
        Intrinsics.d(qualifierApplicabilityTypes, "qualifierApplicabilityTypes");
        this.f50248a = c4736h;
        this.f50249b = qualifierApplicabilityTypes;
        this.f50250c = z5;
    }
}
