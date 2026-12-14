package ai;

import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;

/* loaded from: classes4.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final String f19992a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f19993b;

    public t(String str, Map map) {
        this.f19992a = str;
        this.f19993b = map;
    }

    public final String a() {
        return this.f19992a;
    }

    public final Map b() {
        return this.f19993b;
    }

    public final List c() {
        return CollectionsKt.listOf(this.f19992a, this.f19993b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return kc.d.t(c(), ((t) obj).c());
    }

    public final int hashCode() {
        return c().hashCode();
    }

    public final String toString() {
        return "UpdateRequest(path=" + this.f19992a + ", value=" + this.f19993b + ")";
    }
}
