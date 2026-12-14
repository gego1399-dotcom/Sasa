package ai;

import java.util.List;
import kotlin.collections.CollectionsKt;

/* loaded from: classes4.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final String f19983a;

    /* renamed from: b, reason: collision with root package name */
    public final List f19984b;

    /* renamed from: c, reason: collision with root package name */
    public final Boolean f19985c;

    public q(String str, List list, Boolean bool) {
        this.f19983a = str;
        this.f19984b = list;
        this.f19985c = bool;
    }

    public final List a() {
        return this.f19984b;
    }

    public final String b() {
        return this.f19983a;
    }

    public final Boolean c() {
        return this.f19985c;
    }

    public final List d() {
        return CollectionsKt.listOf(this.f19983a, this.f19984b, this.f19985c);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof q)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return kc.d.t(d(), ((q) obj).d());
    }

    public final int hashCode() {
        return d().hashCode();
    }

    public final String toString() {
        return "QueryRequest(path=" + this.f19983a + ", modifiers=" + this.f19984b + ", value=" + this.f19985c + ")";
    }
}
