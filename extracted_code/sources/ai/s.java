package ai;

import java.util.List;
import kotlin.collections.CollectionsKt;

/* loaded from: classes4.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final String f19989a;

    /* renamed from: b, reason: collision with root package name */
    public final long f19990b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f19991c;

    public s(String str, long j10, boolean z5) {
        this.f19989a = str;
        this.f19990b = j10;
        this.f19991c = z5;
    }

    public final String a() {
        return this.f19989a;
    }

    public final long b() {
        return this.f19990b;
    }

    public final List c() {
        return CollectionsKt.listOf(this.f19989a, Long.valueOf(this.f19990b), Boolean.valueOf(this.f19991c));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return kc.d.t(c(), ((s) obj).c());
    }

    public final int hashCode() {
        return c().hashCode();
    }

    public final String toString() {
        return "TransactionRequest(path=" + this.f19989a + ", transactionKey=" + this.f19990b + ", applyLocally=" + this.f19991c + ")";
    }
}
