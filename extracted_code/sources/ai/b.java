package ai;

import java.util.List;
import kotlin.collections.CollectionsKt;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f19942a;

    /* renamed from: b, reason: collision with root package name */
    public final String f19943b;

    /* renamed from: c, reason: collision with root package name */
    public final c f19944c;

    public b(String str, String str2, c cVar) {
        this.f19942a = str;
        this.f19943b = str2;
        this.f19944c = cVar;
    }

    public final String a() {
        return this.f19942a;
    }

    public final String b() {
        return this.f19943b;
    }

    public final c c() {
        return this.f19944c;
    }

    public final List d() {
        return CollectionsKt.listOf(this.f19942a, this.f19943b, this.f19944c);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return kc.d.t(d(), ((b) obj).d());
    }

    public final int hashCode() {
        return d().hashCode();
    }

    public final String toString() {
        StringBuilder p10 = j0.f.p("DatabasePigeonFirebaseApp(appName=", this.f19942a, ", databaseURL=", this.f19943b, ", settings=");
        p10.append(this.f19944c);
        p10.append(")");
        return p10.toString();
    }
}
