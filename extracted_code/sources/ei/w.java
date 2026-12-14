package ei;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final Long f44181a;

    public w(Long l10) {
        this.f44181a = l10;
    }

    public final Long a() {
        return this.f44181a;
    }

    public final List b() {
        return kotlin.collections.o.h(this.f44181a);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), w.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return com.bumptech.glide.c.m(this.f44181a, ((w) obj).f44181a);
    }

    public final int hashCode() {
        return com.bumptech.glide.c.n(this.f44181a) + (w.class.hashCode() * 31);
    }

    public final String toString() {
        return "VideoSelectionOptions(maxDurationSeconds=" + this.f44181a + ")";
    }
}
