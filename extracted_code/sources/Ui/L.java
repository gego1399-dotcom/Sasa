package ui;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class L {

    /* renamed from: a, reason: collision with root package name */
    public Long f55871a;

    /* renamed from: b, reason: collision with root package name */
    public Long f55872b;

    /* renamed from: c, reason: collision with root package name */
    public Long f55873c;

    static {
        kotlin.jvm.internal.w.f50902a.b(L.class);
        try {
            kotlin.jvm.internal.w.a(L.class);
        } catch (Throwable unused) {
        }
        if (StringsKt.G1("TimeoutConfiguration")) {
            throw new IllegalArgumentException("Name can't be blank");
        }
    }

    public L() {
        this.f55871a = 0L;
        this.f55872b = 0L;
        this.f55873c = 0L;
        this.f55871a = null;
        this.f55872b = null;
        this.f55873c = null;
    }

    public static void a(Long l10) {
        if (l10 != null && l10.longValue() <= 0) {
            throw new IllegalArgumentException("Only positive timeout values are allowed, for infinite timeout use HttpTimeoutConfig.INFINITE_TIMEOUT_MS");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || L.class != obj.getClass()) {
            return false;
        }
        L l10 = (L) obj;
        return Intrinsics.areEqual(this.f55871a, l10.f55871a) && Intrinsics.areEqual(this.f55872b, l10.f55872b) && Intrinsics.areEqual(this.f55873c, l10.f55873c);
    }

    public final int hashCode() {
        Long l10 = this.f55871a;
        int hashCode = (l10 != null ? l10.hashCode() : 0) * 31;
        Long l11 = this.f55872b;
        int hashCode2 = (hashCode + (l11 != null ? l11.hashCode() : 0)) * 31;
        Long l12 = this.f55873c;
        return hashCode2 + (l12 != null ? l12.hashCode() : 0);
    }
}
