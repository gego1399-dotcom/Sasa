package am;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f20161a;

    public v(ArrayList arrayList) {
        this.f20161a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v) && Intrinsics.areEqual(this.f20161a, ((v) obj).f20161a);
    }

    public final int hashCode() {
        return this.f20161a.hashCode();
    }

    public final String toString() {
        return "Array(items=" + this.f20161a + ")";
    }
}
