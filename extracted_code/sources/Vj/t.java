package Vj;

import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.List;

/* loaded from: classes4.dex */
public abstract class t implements e {

    /* renamed from: a, reason: collision with root package name */
    public final Member f17083a;

    /* renamed from: b, reason: collision with root package name */
    public final Type f17084b;

    /* renamed from: c, reason: collision with root package name */
    public final Class f17085c;

    /* renamed from: d, reason: collision with root package name */
    public final List f17086d;

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0027, code lost:
    
        if (r1 == null) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public t(java.lang.reflect.Member r1, java.lang.reflect.Type r2, java.lang.Class r3, java.lang.reflect.Type[] r4) {
        /*
            r0 = this;
            r0.<init>()
            r0.f17083a = r1
            r0.f17084b = r2
            r0.f17085c = r3
            if (r3 == 0) goto L29
            G0.g r1 = new G0.g
            r2 = 2
            r1.<init>(r2)
            java.util.ArrayList r2 = r1.f5385b
            r1.i(r3)
            r1.j(r4)
            int r1 = r2.size()
            java.lang.reflect.Type[] r1 = new java.lang.reflect.Type[r1]
            java.lang.Object[] r1 = r2.toArray(r1)
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r1)
            if (r1 != 0) goto L2d
        L29:
            java.util.List r1 = kotlin.collections.ArraysKt.k0(r4)
        L2d:
            r0.f17086d = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Vj.t.<init>(java.lang.reflect.Member, java.lang.reflect.Type, java.lang.Class, java.lang.reflect.Type[]):void");
    }

    @Override // Vj.e
    public final List a() {
        return this.f17086d;
    }

    @Override // Vj.e
    public final Member b() {
        return this.f17083a;
    }

    public void c(Object[] objArr) {
        jc.g.i(this, objArr);
    }

    public final void d(Object obj) {
        if (obj == null || !this.f17083a.getDeclaringClass().isInstance(obj)) {
            throw new IllegalArgumentException("An object member requires the object instance passed as the first argument.");
        }
    }

    @Override // Vj.e
    public final Type getReturnType() {
        return this.f17084b;
    }
}
