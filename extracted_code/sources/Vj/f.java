package Vj;

import G0.C0398g;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class f extends t implements d {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f17071e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f17072f;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public f(java.lang.reflect.Constructor r4, java.lang.Object r5, int r6) {
        /*
            r3 = this;
            r3.f17071e = r6
            switch(r6) {
                case 1: goto L2f;
                default: goto L5;
            }
        L5:
            java.lang.Class r6 = r4.getDeclaringClass()
            java.lang.String r0 = "constructor.declaringClass"
            kotlin.jvm.internal.Intrinsics.c(r6, r0)
            java.lang.reflect.Type[] r0 = r4.getGenericParameterTypes()
            java.lang.String r1 = "constructor.genericParameterTypes"
            kotlin.jvm.internal.Intrinsics.c(r0, r1)
            int r1 = r0.length
            r2 = 2
            if (r1 > r2) goto L1f
            r0 = 0
            java.lang.reflect.Type[] r0 = new java.lang.reflect.Type[r0]
            goto L26
        L1f:
            int r1 = r0.length
            r2 = 1
            int r1 = r1 - r2
            java.lang.Object[] r0 = kotlin.collections.ArraysKt.A(r2, r1, r0)
        L26:
            java.lang.reflect.Type[] r0 = (java.lang.reflect.Type[]) r0
            r1 = 0
            r3.<init>(r4, r6, r1, r0)
            r3.f17072f = r5
            return
        L2f:
            java.lang.Class r6 = r4.getDeclaringClass()
            java.lang.String r0 = "constructor.declaringClass"
            kotlin.jvm.internal.Intrinsics.c(r6, r0)
            java.lang.reflect.Type[] r0 = r4.getGenericParameterTypes()
            java.lang.String r1 = "constructor.genericParameterTypes"
            kotlin.jvm.internal.Intrinsics.c(r0, r1)
            r1 = 0
            r3.<init>(r4, r6, r1, r0)
            r3.f17072f = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Vj.f.<init>(java.lang.reflect.Constructor, java.lang.Object, int):void");
    }

    @Override // Vj.e
    public final Object call(Object[] args) {
        switch (this.f17071e) {
            case 0:
                Intrinsics.d(args, "args");
                jc.g.i(this, args);
                Constructor constructor = (Constructor) this.f17083a;
                C0398g c0398g = new C0398g(3);
                c0398g.i(this.f17072f);
                c0398g.j(args);
                c0398g.i(null);
                ArrayList arrayList = c0398g.f5385b;
                return constructor.newInstance(arrayList.toArray(new Object[arrayList.size()]));
            default:
                Intrinsics.d(args, "args");
                jc.g.i(this, args);
                Constructor constructor2 = (Constructor) this.f17083a;
                C0398g c0398g2 = new C0398g(2);
                c0398g2.i(this.f17072f);
                c0398g2.j(args);
                ArrayList arrayList2 = c0398g2.f5385b;
                return constructor2.newInstance(arrayList2.toArray(new Object[arrayList2.size()]));
        }
    }
}
