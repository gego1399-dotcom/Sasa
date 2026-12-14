package x7;

import Gl.r;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class e extends f {

    /* renamed from: a, reason: collision with root package name */
    public final Object f57470a;

    /* renamed from: b, reason: collision with root package name */
    public final r f57471b;

    public e(Object obj, r rVar) {
        this.f57470a = obj;
        this.f57471b = rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.areEqual(this.f57470a, eVar.f57470a) && Intrinsics.areEqual(this.f57471b, eVar.f57471b);
    }

    public final int hashCode() {
        Object obj = this.f57470a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        r rVar = this.f57471b;
        return hashCode + (rVar != null ? Arrays.hashCode(rVar.f5971a) : 0);
    }

    public final String toString() {
        return "Success(body=" + this.f57470a + ", headers=" + this.f57471b + ")";
    }
}
