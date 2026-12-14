package Y0;

import android.content.res.Resources;
import j0.f;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Resources.Theme f18582a;

    /* renamed from: b, reason: collision with root package name */
    public final int f18583b;

    public b(Resources.Theme theme, int i10) {
        this.f18582a = theme;
        this.f18583b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.areEqual(this.f18582a, bVar.f18582a) && this.f18583b == bVar.f18583b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f18583b) + (this.f18582a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Key(theme=");
        sb2.append(this.f18582a);
        sb2.append(", id=");
        return f.j(sb2, this.f18583b, ')');
    }
}
