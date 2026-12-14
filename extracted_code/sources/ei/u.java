package ei;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final v f44176a;

    /* renamed from: b, reason: collision with root package name */
    public final t f44177b;

    public u(v vVar, t tVar) {
        this.f44176a = vVar;
        this.f44177b = tVar;
    }

    public final t a() {
        return this.f44177b;
    }

    public final v b() {
        return this.f44176a;
    }

    public final List c() {
        return CollectionsKt.listOf(this.f44176a, this.f44177b);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), u.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        u uVar = (u) obj;
        return com.bumptech.glide.c.m(this.f44176a, uVar.f44176a) && com.bumptech.glide.c.m(this.f44177b, uVar.f44177b);
    }

    public final int hashCode() {
        return com.bumptech.glide.c.n(this.f44177b) + ((com.bumptech.glide.c.n(this.f44176a) + (u.class.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SourceSpecification(type=" + this.f44176a + ", camera=" + this.f44177b + ")";
    }
}
