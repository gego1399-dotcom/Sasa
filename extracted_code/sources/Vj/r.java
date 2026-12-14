package Vj;

import G0.C0398g;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class r extends o implements d {

    /* renamed from: g, reason: collision with root package name */
    public final Object f17081g;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public r(java.lang.reflect.Method r5, java.lang.Object r6) {
        /*
            r4 = this;
            java.lang.reflect.Type[] r0 = r5.getGenericParameterTypes()
            java.lang.String r1 = "method.genericParameterTypes"
            kotlin.jvm.internal.Intrinsics.c(r0, r1)
            int r1 = r0.length
            r2 = 0
            r3 = 1
            if (r1 > r3) goto L11
            java.lang.reflect.Type[] r0 = new java.lang.reflect.Type[r2]
            goto L16
        L11:
            int r1 = r0.length
            java.lang.Object[] r0 = kotlin.collections.ArraysKt.A(r3, r1, r0)
        L16:
            java.lang.reflect.Type[] r0 = (java.lang.reflect.Type[]) r0
            r4.<init>(r5, r2, r0)
            r4.f17081g = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Vj.r.<init>(java.lang.reflect.Method, java.lang.Object):void");
    }

    @Override // Vj.o, Vj.e
    public final Object call(Object[] args) {
        Intrinsics.d(args, "args");
        jc.g.i(this, args);
        C0398g c0398g = new C0398g(2);
        c0398g.i(this.f17081g);
        c0398g.j(args);
        ArrayList arrayList = c0398g.f5385b;
        return e(arrayList.toArray(new Object[arrayList.size()]), null);
    }
}
