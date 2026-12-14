package ei;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final c f44123a;

    /* renamed from: b, reason: collision with root package name */
    public final C3217a f44124b;

    /* renamed from: c, reason: collision with root package name */
    public final List f44125c;

    public b(c cVar, C3217a c3217a, List list) {
        this.f44123a = cVar;
        this.f44124b = c3217a;
        this.f44125c = list;
    }

    public final List a() {
        return CollectionsKt.listOf(this.f44123a, this.f44124b, this.f44125c);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), b.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        b bVar = (b) obj;
        return com.bumptech.glide.c.m(this.f44123a, bVar.f44123a) && com.bumptech.glide.c.m(this.f44124b, bVar.f44124b) && com.bumptech.glide.c.m(this.f44125c, bVar.f44125c);
    }

    public final int hashCode() {
        return com.bumptech.glide.c.n(this.f44125c) + ((com.bumptech.glide.c.n(this.f44124b) + ((com.bumptech.glide.c.n(this.f44123a) + (b.class.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CacheRetrievalResult(type=" + this.f44123a + ", error=" + this.f44124b + ", paths=" + this.f44125c + ")";
    }
}
