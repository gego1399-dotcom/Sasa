package defpackage;

import java.util.List;
import kotlin.collections.o;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Boolean f22612a;

    public b(Boolean bool) {
        this.f22612a = bool;
    }

    public final Boolean a() {
        return this.f22612a;
    }

    public final List b() {
        return o.h(this.f22612a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.areEqual(this.f22612a, ((b) obj).f22612a);
    }

    public final int hashCode() {
        Boolean bool = this.f22612a;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public final String toString() {
        return "ToggleMessage(enable=" + this.f22612a + ")";
    }
}
