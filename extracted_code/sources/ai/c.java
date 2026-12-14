package ai;

import java.util.List;
import kotlin.collections.CollectionsKt;

/* loaded from: classes4.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final Boolean f19945a;

    /* renamed from: b, reason: collision with root package name */
    public final Long f19946b;

    /* renamed from: c, reason: collision with root package name */
    public final Boolean f19947c;

    /* renamed from: d, reason: collision with root package name */
    public final String f19948d;

    /* renamed from: e, reason: collision with root package name */
    public final Long f19949e;

    public c(Boolean bool, Long l10, Boolean bool2, String str, Long l11) {
        this.f19945a = bool;
        this.f19946b = l10;
        this.f19947c = bool2;
        this.f19948d = str;
        this.f19949e = l11;
    }

    public final Long a() {
        return this.f19946b;
    }

    public final String b() {
        return this.f19948d;
    }

    public final Long c() {
        return this.f19949e;
    }

    public final Boolean d() {
        return this.f19947c;
    }

    public final Boolean e() {
        return this.f19945a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return kc.d.t(f(), ((c) obj).f());
    }

    public final List f() {
        return CollectionsKt.listOf(this.f19945a, this.f19946b, this.f19947c, this.f19948d, this.f19949e);
    }

    public final int hashCode() {
        return f().hashCode();
    }

    public final String toString() {
        return "DatabasePigeonSettings(persistenceEnabled=" + this.f19945a + ", cacheSizeBytes=" + this.f19946b + ", loggingEnabled=" + this.f19947c + ", emulatorHost=" + this.f19948d + ", emulatorPort=" + this.f19949e + ")";
    }
}
