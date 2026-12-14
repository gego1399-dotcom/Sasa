package ei;

import Rh.C;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final Double f44169a;

    /* renamed from: b, reason: collision with root package name */
    public final Double f44170b;

    /* renamed from: c, reason: collision with root package name */
    public final long f44171c;

    public q(Double d7, Double d8, long j10) {
        this.f44169a = d7;
        this.f44170b = d8;
        this.f44171c = j10;
    }

    public final Double a() {
        return this.f44170b;
    }

    public final Double b() {
        return this.f44169a;
    }

    public final long c() {
        return this.f44171c;
    }

    public final List d() {
        return CollectionsKt.listOf(this.f44169a, this.f44170b, Long.valueOf(this.f44171c));
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), q.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        q qVar = (q) obj;
        return com.bumptech.glide.c.m(this.f44169a, qVar.f44169a) && com.bumptech.glide.c.m(this.f44170b, qVar.f44170b) && com.bumptech.glide.c.m(Long.valueOf(this.f44171c), Long.valueOf(qVar.f44171c));
    }

    public final int hashCode() {
        return com.bumptech.glide.c.n(Long.valueOf(this.f44171c)) + ((com.bumptech.glide.c.n(this.f44170b) + ((com.bumptech.glide.c.n(this.f44169a) + (q.class.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ImageSelectionOptions(maxWidth=");
        sb2.append(this.f44169a);
        sb2.append(", maxHeight=");
        sb2.append(this.f44170b);
        sb2.append(", quality=");
        return C.l(this.f44171c, ")", sb2);
    }
}
