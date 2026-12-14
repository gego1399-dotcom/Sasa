package Qk;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class G extends F {

    /* renamed from: b, reason: collision with root package name */
    public final Q f12981b;

    /* renamed from: c, reason: collision with root package name */
    public final List f12982c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f12983d;

    /* renamed from: e, reason: collision with root package name */
    public final Jk.o f12984e;

    /* renamed from: f, reason: collision with root package name */
    public final Function1 f12985f;

    public G(Q constructor, List arguments, boolean z5, Jk.o memberScope, Function1 function1) {
        Intrinsics.d(constructor, "constructor");
        Intrinsics.d(arguments, "arguments");
        Intrinsics.d(memberScope, "memberScope");
        this.f12981b = constructor;
        this.f12982c = arguments;
        this.f12983d = z5;
        this.f12984e = memberScope;
        this.f12985f = function1;
        if (!(memberScope instanceof Sk.e) || (memberScope instanceof Sk.j)) {
            return;
        }
        throw new IllegalStateException("SimpleTypeImpl should not be created for error type: " + memberScope + '\n' + constructor);
    }

    @Override // Qk.e0
    public final e0 D(Rk.f kotlinTypeRefiner) {
        Intrinsics.d(kotlinTypeRefiner, "kotlinTypeRefiner");
        F f6 = (F) this.f12985f.invoke(kotlinTypeRefiner);
        return f6 == null ? this : f6;
    }

    @Override // Qk.F
    /* renamed from: F */
    public final F B(boolean z5) {
        return z5 == this.f12983d ? this : z5 ? new E(this, 1) : new E(this, 0);
    }

    @Override // Qk.F
    /* renamed from: G */
    public final F E(M newAttributes) {
        Intrinsics.d(newAttributes, "newAttributes");
        return newAttributes.isEmpty() ? this : new H(this, newAttributes);
    }

    @Override // Qk.AbstractC0744z
    public final Jk.o n0() {
        return this.f12984e;
    }

    @Override // Qk.AbstractC0744z
    public final List t() {
        return this.f12982c;
    }

    @Override // Qk.AbstractC0744z
    public final M w() {
        M.f12994b.getClass();
        return M.f12995c;
    }

    @Override // Qk.AbstractC0744z
    public final Q x() {
        return this.f12981b;
    }

    @Override // Qk.AbstractC0744z
    public final boolean y() {
        return this.f12983d;
    }

    @Override // Qk.AbstractC0744z
    /* renamed from: z */
    public final AbstractC0744z D(Rk.f kotlinTypeRefiner) {
        Intrinsics.d(kotlinTypeRefiner, "kotlinTypeRefiner");
        F f6 = (F) this.f12985f.invoke(kotlinTypeRefiner);
        return f6 == null ? this : f6;
    }
}
