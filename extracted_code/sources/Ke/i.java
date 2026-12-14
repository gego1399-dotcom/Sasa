package Ke;

import kotlin.jvm.internal.Intrinsics;
import wl.AbstractC5155i0;

@sl.g
/* loaded from: classes.dex */
public final class i {
    public static final h Companion = new h();

    /* renamed from: a, reason: collision with root package name */
    public final Boolean f9155a;

    /* renamed from: b, reason: collision with root package name */
    public final Double f9156b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f9157c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f9158d;

    /* renamed from: e, reason: collision with root package name */
    public final Long f9159e;

    public /* synthetic */ i(int i10, Boolean bool, Double d7, Integer num, Integer num2, Long l10) {
        if (31 != (i10 & 31)) {
            AbstractC5155i0.j(i10, 31, g.f9154a.getDescriptor());
            throw null;
        }
        this.f9155a = bool;
        this.f9156b = d7;
        this.f9157c = num;
        this.f9158d = num2;
        this.f9159e = l10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.areEqual(this.f9155a, iVar.f9155a) && Intrinsics.areEqual(this.f9156b, iVar.f9156b) && Intrinsics.areEqual(this.f9157c, iVar.f9157c) && Intrinsics.areEqual(this.f9158d, iVar.f9158d) && Intrinsics.areEqual(this.f9159e, iVar.f9159e);
    }

    public final int hashCode() {
        Boolean bool = this.f9155a;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Double d7 = this.f9156b;
        int hashCode2 = (hashCode + (d7 == null ? 0 : d7.hashCode())) * 31;
        Integer num = this.f9157c;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f9158d;
        int hashCode4 = (hashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l10 = this.f9159e;
        return hashCode4 + (l10 != null ? l10.hashCode() : 0);
    }

    public final String toString() {
        return "SessionConfigs(sessionsEnabled=" + this.f9155a + ", sessionSamplingRate=" + this.f9156b + ", sessionTimeoutSeconds=" + this.f9157c + ", cacheDurationSeconds=" + this.f9158d + ", cacheUpdatedTimeSeconds=" + this.f9159e + ')';
    }

    public i(Boolean bool, Double d7, Integer num, Integer num2, Long l10) {
        this.f9155a = bool;
        this.f9156b = d7;
        this.f9157c = num;
        this.f9158d = num2;
        this.f9159e = l10;
    }
}
