package ai;

import h1.AbstractC3533l;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* loaded from: classes4.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final Object f19986a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f19987b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f19988c;

    public r(Object obj, boolean z5, boolean z6) {
        this.f19986a = obj;
        this.f19987b = z5;
        this.f19988c = z6;
    }

    public final List a() {
        return CollectionsKt.listOf(this.f19986a, Boolean.valueOf(this.f19987b), Boolean.valueOf(this.f19988c));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof r)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return kc.d.t(a(), ((r) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TransactionHandlerResult(value=");
        sb2.append(this.f19986a);
        sb2.append(", aborted=");
        sb2.append(this.f19987b);
        sb2.append(", exception=");
        return AbstractC3533l.l(sb2, this.f19988c, ")");
    }
}
