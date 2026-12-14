package ei;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f44133a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f44134b;

    /* renamed from: c, reason: collision with root package name */
    public final Long f44135c;

    public e(boolean z5, boolean z6, Long l10) {
        this.f44133a = z5;
        this.f44134b = z6;
        this.f44135c = l10;
    }

    public final boolean a() {
        return this.f44133a;
    }

    public final boolean b() {
        return this.f44134b;
    }

    public final List c() {
        return CollectionsKt.listOf(Boolean.valueOf(this.f44133a), Boolean.valueOf(this.f44134b), this.f44135c);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), e.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        e eVar = (e) obj;
        return com.bumptech.glide.c.m(Boolean.valueOf(this.f44133a), Boolean.valueOf(eVar.f44133a)) && com.bumptech.glide.c.m(Boolean.valueOf(this.f44134b), Boolean.valueOf(eVar.f44134b)) && com.bumptech.glide.c.m(this.f44135c, eVar.f44135c);
    }

    public final int hashCode() {
        return com.bumptech.glide.c.n(this.f44135c) + ((com.bumptech.glide.c.n(Boolean.valueOf(this.f44134b)) + ((com.bumptech.glide.c.n(Boolean.valueOf(this.f44133a)) + (e.class.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "GeneralOptions(allowMultiple=" + this.f44133a + ", usePhotoPicker=" + this.f44134b + ", limit=" + this.f44135c + ")";
    }
}
