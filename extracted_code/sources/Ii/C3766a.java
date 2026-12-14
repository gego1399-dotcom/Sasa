package ii;

import A.AbstractC0032a;
import java.util.List;
import kotlin.collections.o;
import kotlin.jvm.internal.Intrinsics;
import x8.AbstractC5192a;

/* renamed from: ii.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3766a {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f47181a;

    public C3766a(boolean z5) {
        this.f47181a = z5;
    }

    public final boolean a() {
        return this.f47181a;
    }

    public final List b() {
        return o.h(Boolean.valueOf(this.f47181a));
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), C3766a.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return AbstractC5192a.n(Boolean.valueOf(this.f47181a), Boolean.valueOf(((C3766a) obj).f47181a));
    }

    public final int hashCode() {
        return AbstractC5192a.o(Boolean.valueOf(this.f47181a)) + (C3766a.class.hashCode() * 31);
    }

    public final String toString() {
        return AbstractC0032a.f("BrowserOptions(showTitle=", ")", this.f47181a);
    }
}
