package A;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class u0 {

    /* renamed from: a, reason: collision with root package name */
    public final g0 f203a;

    /* renamed from: b, reason: collision with root package name */
    public final O f204b;

    /* renamed from: c, reason: collision with root package name */
    public final l0 f205c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f206d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f207e;

    public u0(g0 g0Var, O o3, l0 l0Var, boolean z5, Map map) {
        this.f203a = g0Var;
        this.f204b = o3;
        this.f205c = l0Var;
        this.f206d = z5;
        this.f207e = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return Intrinsics.areEqual(this.f203a, u0Var.f203a) && Intrinsics.areEqual(null, null) && Intrinsics.areEqual(this.f204b, u0Var.f204b) && Intrinsics.areEqual(this.f205c, u0Var.f205c) && this.f206d == u0Var.f206d && Intrinsics.areEqual(this.f207e, u0Var.f207e);
    }

    public final int hashCode() {
        g0 g0Var = this.f203a;
        int hashCode = (g0Var == null ? 0 : g0Var.hashCode()) * 961;
        O o3 = this.f204b;
        int hashCode2 = (hashCode + (o3 == null ? 0 : o3.hashCode())) * 31;
        l0 l0Var = this.f205c;
        return this.f207e.hashCode() + B.h((hashCode2 + (l0Var != null ? l0Var.hashCode() : 0)) * 31, 31, this.f206d);
    }

    public final String toString() {
        return "TransitionData(fade=" + this.f203a + ", slide=null, changeSize=" + this.f204b + ", scale=" + this.f205c + ", hold=" + this.f206d + ", effectsMap=" + this.f207e + ')';
    }

    public /* synthetic */ u0(g0 g0Var, O o3, l0 l0Var, LinkedHashMap linkedHashMap, int i10) {
        this((i10 & 1) != 0 ? null : g0Var, (i10 & 4) != 0 ? null : o3, (i10 & 8) != 0 ? null : l0Var, (i10 & 16) == 0, (i10 & 32) != 0 ? kotlin.collections.t.f50853a : linkedHashMap);
    }
}
