package jk;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: jk.v, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3993v {

    /* renamed from: d, reason: collision with root package name */
    public static final C3993v f50259d = new C3993v(EnumC3964F.STRICT, 6);

    /* renamed from: a, reason: collision with root package name */
    public final EnumC3964F f50260a;

    /* renamed from: b, reason: collision with root package name */
    public final kotlin.i f50261b;

    /* renamed from: c, reason: collision with root package name */
    public final EnumC3964F f50262c;

    public C3993v(EnumC3964F enumC3964F, kotlin.i iVar, EnumC3964F enumC3964F2) {
        this.f50260a = enumC3964F;
        this.f50261b = iVar;
        this.f50262c = enumC3964F2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3993v)) {
            return false;
        }
        C3993v c3993v = (C3993v) obj;
        return this.f50260a == c3993v.f50260a && Intrinsics.areEqual(this.f50261b, c3993v.f50261b) && this.f50262c == c3993v.f50262c;
    }

    public final int hashCode() {
        int hashCode = this.f50260a.hashCode() * 31;
        kotlin.i iVar = this.f50261b;
        return this.f50262c.hashCode() + ((hashCode + (iVar == null ? 0 : iVar.f50866d)) * 31);
    }

    public final String toString() {
        return "JavaNullabilityAnnotationsStatus(reportLevelBefore=" + this.f50260a + ", sinceVersion=" + this.f50261b + ", reportLevelAfter=" + this.f50262c + ')';
    }

    public C3993v(EnumC3964F enumC3964F, int i10) {
        this(enumC3964F, (i10 & 2) != 0 ? new kotlin.i(1, 0, 0) : null, enumC3964F);
    }
}
