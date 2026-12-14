package ei;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final q f44172a;

    public r(q qVar) {
        this.f44172a = qVar;
    }

    public final q a() {
        return this.f44172a;
    }

    public final List b() {
        return kotlin.collections.o.h(this.f44172a);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), r.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return com.bumptech.glide.c.m(this.f44172a, ((r) obj).f44172a);
    }

    public final int hashCode() {
        return com.bumptech.glide.c.n(this.f44172a) + (r.class.hashCode() * 31);
    }

    public final String toString() {
        return "MediaSelectionOptions(imageSelectionOptions=" + this.f44172a + ")";
    }
}
