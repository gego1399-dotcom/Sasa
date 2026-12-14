package b2;

import Rd.A0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class n0 implements Aj.i {

    /* renamed from: a, reason: collision with root package name */
    public final n0 f22777a;

    /* renamed from: b, reason: collision with root package name */
    public final C1432E f22778b;

    public n0(n0 n0Var, C1432E c1432e) {
        this.f22777a = n0Var;
        this.f22778b = c1432e;
    }

    public final void a(C1432E c1432e) {
        if (this.f22778b == c1432e) {
            throw new IllegalStateException("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
        }
        n0 n0Var = this.f22777a;
        if (n0Var != null) {
            n0Var.a(c1432e);
        }
    }

    @Override // Aj.k
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // Aj.k
    public final Aj.i get(Aj.j jVar) {
        return A0.u(this, jVar);
    }

    @Override // Aj.i
    public final Aj.j getKey() {
        return m0.f22773a;
    }

    @Override // Aj.k
    public final Aj.k minusKey(Aj.j jVar) {
        return A0.G(this, jVar);
    }

    @Override // Aj.k
    public final Aj.k plus(Aj.k kVar) {
        return A0.L(this, kVar);
    }
}
