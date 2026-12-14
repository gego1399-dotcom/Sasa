package A;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class f0 {

    /* renamed from: b, reason: collision with root package name */
    public static final f0 f127b = new f0(new u0((g0) null, (O) null, (l0) null, (LinkedHashMap) null, 63));

    /* renamed from: c, reason: collision with root package name */
    public static final f0 f128c = new f0(new u0((g0) null, (O) null, (l0) null, (LinkedHashMap) null, 47));

    /* renamed from: a, reason: collision with root package name */
    public final u0 f129a;

    public f0(u0 u0Var) {
        this.f129a = u0Var;
    }

    public final f0 a(f0 f0Var) {
        u0 u0Var = f0Var.f129a;
        g0 g0Var = u0Var.f203a;
        u0 u0Var2 = this.f129a;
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
        return new f0(new u0(g0Var, o3, l0Var, u0Var.f206d || u0Var2.f206d, kotlin.collections.y.t(u0Var2.f207e, u0Var.f207e)));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof f0) && Intrinsics.areEqual(((f0) obj).f129a, this.f129a);
    }

    public final int hashCode() {
        return this.f129a.hashCode();
    }

    public final String toString() {
        if (Intrinsics.areEqual(this, f127b)) {
            return "ExitTransition.None";
        }
        if (Intrinsics.areEqual(this, f128c)) {
            return "ExitTransition.KeepUntilTransitionsFinished";
        }
        StringBuilder sb2 = new StringBuilder("ExitTransition: \nFade - ");
        u0 u0Var = this.f129a;
        g0 g0Var = u0Var.f203a;
        B.z(sb2, g0Var != null ? g0Var.toString() : null, ",\nSlide - ", null, ",\nShrink - ");
        O o3 = u0Var.f204b;
        sb2.append(o3 != null ? o3.toString() : null);
        sb2.append(",\nScale - ");
        l0 l0Var = u0Var.f205c;
        sb2.append(l0Var != null ? l0Var.toString() : null);
        sb2.append(",\nKeepUntilTransitionsFinished - ");
        sb2.append(u0Var.f206d);
        return sb2.toString();
    }
}
