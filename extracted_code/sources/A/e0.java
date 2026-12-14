package A;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class e0 {

    /* renamed from: b, reason: collision with root package name */
    public static final e0 f116b = new e0(new u0((g0) null, (O) null, (l0) null, (LinkedHashMap) null, 63));

    /* renamed from: a, reason: collision with root package name */
    public final u0 f117a;

    public e0(u0 u0Var) {
        this.f117a = u0Var;
    }

    public final e0 a(e0 e0Var) {
        u0 u0Var = e0Var.f117a;
        g0 g0Var = u0Var.f203a;
        u0 u0Var2 = this.f117a;
        if (g0Var == null) {
            g0Var = u0Var2.f203a;
        }
        O o3 = u0Var.f204b;
        if (o3 == null) {
            o3 = u0Var2.f204b;
        }
        l0 l0Var = u0Var.f205c;
        if (l0Var == null) {
            l0Var = u0Var2.f205c;
        }
        return new e0(new u0(g0Var, o3, l0Var, kotlin.collections.y.t(u0Var2.f207e, u0Var.f207e), 16));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof e0) && Intrinsics.areEqual(((e0) obj).f117a, this.f117a);
    }

    public final int hashCode() {
        return this.f117a.hashCode();
    }

    public final String toString() {
        if (Intrinsics.areEqual(this, f116b)) {
            return "EnterTransition.None";
        }
        StringBuilder sb2 = new StringBuilder("EnterTransition: \nFade - ");
        u0 u0Var = this.f117a;
        g0 g0Var = u0Var.f203a;
        B.z(sb2, g0Var != null ? g0Var.toString() : null, ",\nSlide - ", null, ",\nShrink - ");
        O o3 = u0Var.f204b;
        sb2.append(o3 != null ? o3.toString() : null);
        sb2.append(",\nScale - ");
        l0 l0Var = u0Var.f205c;
        sb2.append(l0Var != null ? l0Var.toString() : null);
        return sb2.toString();
    }
}
