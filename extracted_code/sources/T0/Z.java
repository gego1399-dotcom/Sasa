package T0;

import android.view.Choreographer;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class Z implements h0.X {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15342a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f15343b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f15344c;

    public Z(Choreographer choreographer, X x10) {
        this.f15342a = 0;
        this.f15343b = choreographer;
        this.f15344c = x10;
    }

    @Override // Aj.k
    public final Object fold(Object obj, Function2 function2) {
        switch (this.f15342a) {
        }
        return function2.invoke(obj, this);
    }

    @Override // Aj.k
    public final Aj.i get(Aj.j jVar) {
        switch (this.f15342a) {
        }
        return Rd.A0.u(this, jVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x008a, code lost:
    
        if (r8 == r2) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    @Override // h0.X
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(kotlin.jvm.functions.Function1 r7, kotlin.coroutines.Continuation r8) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: T0.Z.k(kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // Aj.k
    public final Aj.k minusKey(Aj.j jVar) {
        switch (this.f15342a) {
        }
        return Rd.A0.G(this, jVar);
    }

    @Override // Aj.k
    public final Aj.k plus(Aj.k kVar) {
        switch (this.f15342a) {
        }
        return Rd.A0.L(this, kVar);
    }

    public Z(h0.X x10) {
        this.f15342a = 1;
        this.f15343b = x10;
        this.f15344c = new A6.c(5);
    }
}
