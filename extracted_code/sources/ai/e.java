package ai;

import java.util.List;
import kotlin.collections.CollectionsKt;

/* loaded from: classes4.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f19951a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f19952b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f19953c;

    public e(Object obj, Object obj2, String str) {
        this.f19951a = str;
        this.f19952b = obj;
        this.f19953c = obj2;
    }

    public final String a() {
        return this.f19951a;
    }

    public final Object b() {
        return this.f19953c;
    }

    public final Object c() {
        return this.f19952b;
    }

    public final List d() {
        return CollectionsKt.listOf(this.f19951a, this.f19952b, this.f19953c);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return kc.d.t(d(), ((e) obj).d());
    }

    public final int hashCode() {
        return d().hashCode();
    }

    public final String toString() {
        return "DatabaseReferenceRequest(path=" + this.f19951a + ", value=" + this.f19952b + ", priority=" + this.f19953c + ")";
    }
}
