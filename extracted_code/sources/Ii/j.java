package ii;

import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import x8.AbstractC5192a;

/* loaded from: classes4.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f47193a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f47194b;

    /* renamed from: c, reason: collision with root package name */
    public final Map f47195c;

    public j(boolean z5, boolean z6, Map map) {
        this.f47193a = z5;
        this.f47194b = z6;
        this.f47195c = map;
    }

    public final boolean a() {
        return this.f47194b;
    }

    public final boolean b() {
        return this.f47193a;
    }

    public final Map c() {
        return this.f47195c;
    }

    public final List d() {
        return CollectionsKt.listOf(Boolean.valueOf(this.f47193a), Boolean.valueOf(this.f47194b), this.f47195c);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), j.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        j jVar = (j) obj;
        return AbstractC5192a.n(Boolean.valueOf(this.f47193a), Boolean.valueOf(jVar.f47193a)) && AbstractC5192a.n(Boolean.valueOf(this.f47194b), Boolean.valueOf(jVar.f47194b)) && AbstractC5192a.n(this.f47195c, jVar.f47195c);
    }

    public final int hashCode() {
        return AbstractC5192a.o(this.f47195c) + ((AbstractC5192a.o(Boolean.valueOf(this.f47194b)) + ((AbstractC5192a.o(Boolean.valueOf(this.f47193a)) + (j.class.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "WebViewOptions(enableJavaScript=" + this.f47193a + ", enableDomStorage=" + this.f47194b + ", headers=" + this.f47195c + ")";
    }
}
