package am;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public final String f20142a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f20143b;

    public m(String str, Set set) {
        this.f20142a = str;
        this.f20143b = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Intrinsics.areEqual(this.f20142a, ((m) obj).f20142a);
    }

    public final int hashCode() {
        return this.f20142a.hashCode();
    }
}
