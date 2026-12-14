package j5;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class r {

    /* renamed from: b, reason: collision with root package name */
    public static final r f49923b = new r(kotlin.collections.t.f50853a);

    /* renamed from: a, reason: collision with root package name */
    public final Map f49924a;

    public r(Map map) {
        this.f49924a = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r) {
            return Intrinsics.areEqual(this.f49924a, ((r) obj).f49924a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f49924a.hashCode();
    }

    public final String toString() {
        return "Tags(tags=" + this.f49924a + ')';
    }
}
