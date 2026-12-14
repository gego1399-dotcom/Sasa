package Xh;

import java.util.Map;
import kotlin.collections.CollectionsKt;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f18359a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f18360b;

    public a(String str, Map map) {
        this.f18359a = str;
        this.f18360b = map;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        a aVar = (a) obj;
        return A2.k.l(CollectionsKt.listOf(this.f18359a, this.f18360b), CollectionsKt.listOf(aVar.f18359a, aVar.f18360b));
    }

    public final int hashCode() {
        return CollectionsKt.listOf(this.f18359a, this.f18360b).hashCode();
    }

    public final String toString() {
        return "AnalyticsEvent(name=" + this.f18359a + ", parameters=" + this.f18360b + ")";
    }
}
