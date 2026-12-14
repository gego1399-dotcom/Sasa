package Yg;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final a f18896a;

    /* renamed from: b, reason: collision with root package name */
    public final Double f18897b;

    /* renamed from: c, reason: collision with root package name */
    public final Double f18898c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f18899d;

    /* renamed from: e, reason: collision with root package name */
    public final Boolean f18900e;

    public o(a aVar, Double d7, Double d8, Integer num, Boolean bool) {
        this.f18896a = aVar;
        this.f18897b = d7;
        this.f18898c = d8;
        this.f18899d = num;
        this.f18900e = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.areEqual(this.f18896a, oVar.f18896a) && Intrinsics.areEqual(this.f18897b, oVar.f18897b) && Intrinsics.areEqual(this.f18898c, oVar.f18898c) && Intrinsics.areEqual(this.f18899d, oVar.f18899d) && Intrinsics.areEqual(this.f18900e, oVar.f18900e);
    }

    public final int hashCode() {
        int hashCode = this.f18896a.f18837a.hashCode() * 31;
        Double d7 = this.f18897b;
        int hashCode2 = (hashCode + (d7 == null ? 0 : d7.hashCode())) * 31;
        Double d8 = this.f18898c;
        int hashCode3 = (hashCode2 + (d8 == null ? 0 : d8.hashCode())) * 31;
        Integer num = this.f18899d;
        int hashCode4 = (hashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.f18900e;
        return hashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "SegmentConfig(icon=" + this.f18896a + ", startTimestamp=" + this.f18897b + ", endTimestamp=" + this.f18898c + ", flex=" + this.f18899d + ", isCompleted=" + this.f18900e + ")";
    }
}
