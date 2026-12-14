package jk;

import Uj.o0;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final EnumC3964F f50268a;

    /* renamed from: b, reason: collision with root package name */
    public final EnumC3964F f50269b;

    /* renamed from: c, reason: collision with root package name */
    public final Map f50270c = kotlin.collections.t.f50853a;

    /* renamed from: d, reason: collision with root package name */
    public final Lazy f50271d = LazyKt.lazy(new o0(19, this));

    /* renamed from: e, reason: collision with root package name */
    public final boolean f50272e;

    public z(EnumC3964F enumC3964F, EnumC3964F enumC3964F2) {
        this.f50268a = enumC3964F;
        this.f50269b = enumC3964F2;
        EnumC3964F enumC3964F3 = EnumC3964F.IGNORE;
        this.f50272e = enumC3964F == enumC3964F3 && enumC3964F2 == enumC3964F3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return this.f50268a == zVar.f50268a && this.f50269b == zVar.f50269b && Intrinsics.areEqual(this.f50270c, zVar.f50270c);
    }

    public final int hashCode() {
        int hashCode = this.f50268a.hashCode() * 31;
        EnumC3964F enumC3964F = this.f50269b;
        return this.f50270c.hashCode() + ((hashCode + (enumC3964F == null ? 0 : enumC3964F.hashCode())) * 31);
    }

    public final String toString() {
        return "Jsr305Settings(globalLevel=" + this.f50268a + ", migrationLevel=" + this.f50269b + ", userDefinedLevelForSpecificAnnotation=" + this.f50270c + ')';
    }
}
