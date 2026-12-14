package Dk;

import Jk.o;
import Qk.AbstractC0744z;
import Qk.F;
import Qk.M;
import Qk.Q;
import Qk.U;
import Qk.e0;
import Rk.f;
import Sk.i;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class a extends F implements Tk.b {

    /* renamed from: b, reason: collision with root package name */
    public final U f3571b;

    /* renamed from: c, reason: collision with root package name */
    public final c f3572c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f3573d;

    /* renamed from: e, reason: collision with root package name */
    public final M f3574e;

    public a(U typeProjection, c cVar, boolean z5, M attributes) {
        Intrinsics.d(typeProjection, "typeProjection");
        Intrinsics.d(attributes, "attributes");
        this.f3571b = typeProjection;
        this.f3572c = cVar;
        this.f3573d = z5;
        this.f3574e = attributes;
    }

    @Override // Qk.F, Qk.e0
    public final e0 B(boolean z5) {
        if (z5 == this.f3573d) {
            return this;
        }
        return new a(this.f3571b, this.f3572c, z5, this.f3574e);
    }

    @Override // Qk.e0
    public final e0 D(f kotlinTypeRefiner) {
        Intrinsics.d(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new a(this.f3571b.d(kotlinTypeRefiner), this.f3572c, this.f3573d, this.f3574e);
    }

    @Override // Qk.F
    /* renamed from: F */
    public final F B(boolean z5) {
        if (z5 == this.f3573d) {
            return this;
        }
        return new a(this.f3571b, this.f3572c, z5, this.f3574e);
    }

    @Override // Qk.F
    /* renamed from: G */
    public final F E(M newAttributes) {
        Intrinsics.d(newAttributes, "newAttributes");
        return new a(this.f3571b, this.f3572c, this.f3573d, newAttributes);
    }

    @Override // Qk.AbstractC0744z
    public final o n0() {
        return i.b(1, new String[0], true);
    }

    @Override // Qk.AbstractC0744z
    public final List t() {
        return CollectionsKt.emptyList();
    }

    @Override // Qk.F
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Captured(");
        sb2.append(this.f3571b);
        sb2.append(')');
        sb2.append(this.f3573d ? "?" : "");
        return sb2.toString();
    }

    @Override // Qk.AbstractC0744z
    public final M w() {
        return this.f3574e;
    }

    @Override // Qk.AbstractC0744z
    public final Q x() {
        return this.f3572c;
    }

    @Override // Qk.AbstractC0744z
    public final boolean y() {
        return this.f3573d;
    }

    @Override // Qk.AbstractC0744z
    /* renamed from: z */
    public final AbstractC0744z D(f kotlinTypeRefiner) {
        Intrinsics.d(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new a(this.f3571b.d(kotlinTypeRefiner), this.f3572c, this.f3573d, this.f3574e);
    }
}
