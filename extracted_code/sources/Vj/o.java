package Vj;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class o extends t {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f17078e = 0;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f17079f;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ o(java.lang.reflect.Method r2, boolean r3, int r4) {
        /*
            r1 = this;
            r0 = 1
            r1.f17078e = r0
            r4 = r4 & 2
            if (r4 == 0) goto L11
            int r3 = r2.getModifiers()
            boolean r3 = java.lang.reflect.Modifier.isStatic(r3)
            r3 = r3 ^ 1
        L11:
            java.lang.reflect.Type[] r4 = r2.getGenericParameterTypes()
            java.lang.String r0 = "method.genericParameterTypes"
            kotlin.jvm.internal.Intrinsics.c(r4, r0)
            r1.<init>(r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Vj.o.<init>(java.lang.reflect.Method, boolean, int):void");
    }

    @Override // Vj.t
    public void c(Object[] args) {
        switch (this.f17078e) {
            case 0:
                Intrinsics.d(args, "args");
                jc.g.i(this, args);
                if (this.f17079f && ArraysKt.T(args) == null) {
                    throw new IllegalArgumentException("null is not allowed as a value for this property.");
                }
                return;
            default:
                super.c(args);
                return;
        }
    }

    @Override // Vj.e
    public Object call(Object[] args) {
        Intrinsics.d(args, "args");
        c(args);
        ((Field) this.f17083a).set(this.f17085c != null ? ArraysKt.H(args) : null, ArraysKt.T(args));
        return Unit.INSTANCE;
    }

    public Object e(Object[] args, Object obj) {
        Intrinsics.d(args, "args");
        return this.f17079f ? Unit.INSTANCE : ((Method) this.f17083a).invoke(obj, Arrays.copyOf(args, args.length));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public o(java.lang.reflect.Method r3, boolean r4, java.lang.reflect.Type[] r5) {
        /*
            r2 = this;
            r0 = 1
            r2.f17078e = r0
            java.lang.reflect.Type r0 = r3.getGenericReturnType()
            java.lang.String r1 = "method.genericReturnType"
            kotlin.jvm.internal.Intrinsics.c(r0, r1)
            if (r4 == 0) goto L13
            java.lang.Class r4 = r3.getDeclaringClass()
            goto L14
        L13:
            r4 = 0
        L14:
            r2.<init>(r3, r0, r4, r5)
            java.lang.Class r3 = java.lang.Void.TYPE
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            r2.f17079f = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Vj.o.<init>(java.lang.reflect.Method, boolean, java.lang.reflect.Type[]):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public o(java.lang.reflect.Field r5, boolean r6, boolean r7) {
        /*
            r4 = this;
            r0 = 0
            r4.f17078e = r0
            java.lang.String r1 = "TYPE"
            java.lang.Class r2 = java.lang.Void.TYPE
            kotlin.jvm.internal.Intrinsics.c(r2, r1)
            if (r7 == 0) goto L11
            java.lang.Class r7 = r5.getDeclaringClass()
            goto L12
        L11:
            r7 = 0
        L12:
            java.lang.reflect.Type r1 = r5.getGenericType()
            java.lang.String r3 = "field.genericType"
            kotlin.jvm.internal.Intrinsics.c(r1, r3)
            r3 = 1
            java.lang.reflect.Type[] r3 = new java.lang.reflect.Type[r3]
            r3[r0] = r1
            r4.<init>(r5, r2, r7, r3)
            r4.f17079f = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Vj.o.<init>(java.lang.reflect.Field, boolean, boolean):void");
    }
}
