package Uj;

import Rj.InterfaceC0847c;
import ak.C1195n;
import ak.InterfaceC1184c;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Uj.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0961s implements InterfaceC0847c, q0 {

    /* renamed from: a, reason: collision with root package name */
    public final t0 f16373a = v0.a(null, new C0959p(this, 1));

    /* renamed from: b, reason: collision with root package name */
    public final t0 f16374b = v0.a(null, new C0959p(this, 2));

    /* renamed from: c, reason: collision with root package name */
    public final t0 f16375c = v0.a(null, new C0959p(this, 3));

    /* renamed from: d, reason: collision with root package name */
    public final t0 f16376d = v0.a(null, new C0959p(this, 4));

    /* renamed from: e, reason: collision with root package name */
    public final t0 f16377e = v0.a(null, new C0959p(this, 0));

    public static Object i(n0 n0Var) {
        Class A9 = A2.k.A(com.bumptech.glide.c.w(n0Var));
        if (A9.isArray()) {
            Object newInstance = Array.newInstance(A9.getComponentType(), 0);
            Intrinsics.c(newInstance, "type.jvmErasure.java.run…\"\n            )\n        }");
            return newInstance;
        }
        throw new r0("Cannot instantiate the default empty array of type " + A9.getSimpleName() + ", because it is not an array type");
    }

    @Override // Rj.InterfaceC0847c
    public final Object call(Object... args) {
        Intrinsics.d(args, "args");
        try {
            return j().call(args);
        } catch (IllegalAccessException e10) {
            throw new Sj.a(e10);
        }
    }

    @Override // Rj.InterfaceC0847c
    public final Object callBy(Map args) {
        int collectionSizeOrDefault;
        Object i10;
        Intrinsics.d(args, "args");
        boolean z5 = false;
        if (o()) {
            List<Object> parameters = getParameters();
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(parameters, 10);
            ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
            for (Object obj : parameters) {
                if (args.containsKey(obj)) {
                    i10 = args.get(obj);
                    if (i10 == null) {
                        throw new IllegalArgumentException("Annotation argument value cannot be null (" + obj + ')');
                    }
                } else {
                    V v10 = (V) obj;
                    if (v10.l()) {
                        i10 = null;
                    } else {
                        if (!v10.m()) {
                            throw new IllegalArgumentException("No argument provided for a required parameter: " + v10);
                        }
                        i10 = i(v10.k());
                    }
                }
                arrayList.add(i10);
            }
            Vj.e m = m();
            if (m != null) {
                try {
                    return m.call(arrayList.toArray(new Object[0]));
                } catch (IllegalAccessException e10) {
                    throw new Sj.a(e10);
                }
            }
            throw new r0("This callable does not support a default call: " + n());
        }
        List<Object> parameters2 = getParameters();
        if (parameters2.isEmpty()) {
            try {
                return j().call(isSuspend() ? new Continuation[]{null} : new Continuation[0]);
            } catch (IllegalAccessException e11) {
                throw new Sj.a(e11);
            }
        }
        int size = (isSuspend() ? 1 : 0) + parameters2.size();
        Object[] objArr = (Object[]) ((Object[]) this.f16377e.invoke()).clone();
        if (isSuspend()) {
            objArr[parameters2.size()] = null;
        }
        int i11 = 0;
        for (Object obj2 : parameters2) {
            if (args.containsKey(obj2)) {
                V v11 = (V) obj2;
                objArr[v11.i()] = args.get(v11);
            } else {
                V v12 = (V) obj2;
                if (v12.l()) {
                    int i12 = (i11 / 32) + size;
                    Object obj3 = objArr[i12];
                    Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Int");
                    objArr[i12] = Integer.valueOf(((Integer) obj3).intValue() | (1 << (i11 % 32)));
                    z5 = true;
                } else if (!v12.m()) {
                    throw new IllegalArgumentException("No argument provided for a required parameter: " + v12);
                }
            }
            if (((V) obj2).j() == Rj.n.f14582c) {
                i11++;
            }
        }
        if (!z5) {
            try {
                Vj.e j10 = j();
                Object[] copyOf = Arrays.copyOf(objArr, size);
                Intrinsics.c(copyOf, "copyOf(this, newSize)");
                return j10.call(copyOf);
            } catch (IllegalAccessException e12) {
                throw new Sj.a(e12);
            }
        }
        Vj.e m6 = m();
        if (m6 != null) {
            try {
                return m6.call(objArr);
            } catch (IllegalAccessException e13) {
                throw new Sj.a(e13);
            }
        }
        throw new r0("This callable does not support a default call: " + n());
    }

    @Override // Rj.InterfaceC0846b
    public final List getAnnotations() {
        Object invoke = this.f16373a.invoke();
        Intrinsics.c(invoke, "_annotations()");
        return (List) invoke;
    }

    @Override // Rj.InterfaceC0847c
    public final List getParameters() {
        Object invoke = this.f16374b.invoke();
        Intrinsics.c(invoke, "_parameters()");
        return (List) invoke;
    }

    @Override // Rj.InterfaceC0847c
    public final Rj.y getReturnType() {
        Object invoke = this.f16375c.invoke();
        Intrinsics.c(invoke, "_returnType()");
        return (Rj.y) invoke;
    }

    @Override // Rj.InterfaceC0847c
    public final List getTypeParameters() {
        Object invoke = this.f16376d.invoke();
        Intrinsics.c(invoke, "_typeParameters()");
        return (List) invoke;
    }

    @Override // Rj.InterfaceC0847c
    public final Rj.D getVisibility() {
        C1195n visibility = n().getVisibility();
        Intrinsics.c(visibility, "descriptor.visibility");
        return A0.m(visibility);
    }

    @Override // Rj.InterfaceC0847c
    public final boolean isAbstract() {
        return n().p() == 4;
    }

    @Override // Rj.InterfaceC0847c
    public final boolean isFinal() {
        return n().p() == 1;
    }

    @Override // Rj.InterfaceC0847c
    public final boolean isOpen() {
        return n().p() == 3;
    }

    public abstract Vj.e j();

    public abstract F l();

    public abstract Vj.e m();

    public abstract InterfaceC1184c n();

    public final boolean o() {
        return Intrinsics.areEqual(getName(), "<init>") && l().d().isAnnotation();
    }

    public abstract boolean p();
}
