package ji;

import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;

/* renamed from: ji.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3956f {

    /* renamed from: a, reason: collision with root package name */
    public final String f50098a;

    /* renamed from: b, reason: collision with root package name */
    public final r f50099b;

    /* renamed from: c, reason: collision with root package name */
    public final Map f50100c;

    /* renamed from: d, reason: collision with root package name */
    public final String f50101d;

    public C3956f(String str, r rVar, Map map, String str2) {
        this.f50098a = str;
        this.f50099b = rVar;
        this.f50100c = map;
        this.f50101d = str2;
    }

    public final List a() {
        return CollectionsKt.listOf(this.f50098a, this.f50099b, this.f50100c, this.f50101d);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3956f)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return kotlin.jvm.internal.j.w(a(), ((C3956f) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return "CreationOptions(uri=" + this.f50098a + ", formatHint=" + this.f50099b + ", httpHeaders=" + this.f50100c + ", userAgent=" + this.f50101d + ")";
    }
}
