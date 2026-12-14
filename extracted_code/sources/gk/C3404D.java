package gk;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import qk.InterfaceC4671d;

/* renamed from: gk.D, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3404D extends z {

    /* renamed from: a, reason: collision with root package name */
    public final Object f45481a;

    public C3404D(Object recordComponent) {
        Intrinsics.d(recordComponent, "recordComponent");
        this.f45481a = recordComponent;
    }

    @Override // gk.z
    public final Member b() {
        Object recordComponent = this.f45481a;
        Intrinsics.d(recordComponent, "recordComponent");
        C3406a c3406a = com.bumptech.glide.d.f25490d;
        Method method = null;
        if (c3406a == null) {
            Class<?> cls = recordComponent.getClass();
            try {
                c3406a = new C3406a(cls.getMethod("getType", null), cls.getMethod("getAccessor", null));
            } catch (NoSuchMethodException unused) {
                c3406a = new C3406a(null, null);
            }
            com.bumptech.glide.d.f25490d = c3406a;
        }
        Method method2 = c3406a.f45490b;
        if (method2 != null) {
            Object invoke = method2.invoke(recordComponent, null);
            Intrinsics.b(invoke, "null cannot be cast to non-null type java.lang.reflect.Method");
            method = (Method) invoke;
        }
        if (method != null) {
            return method;
        }
        throw new NoSuchMethodError("Can't find `getAccessor` method");
    }

    public final InterfaceC4671d f() {
        Object recordComponent = this.f45481a;
        Intrinsics.d(recordComponent, "recordComponent");
        C3406a c3406a = com.bumptech.glide.d.f25490d;
        Class cls = null;
        if (c3406a == null) {
            Class<?> cls2 = recordComponent.getClass();
            try {
                c3406a = new C3406a(cls2.getMethod("getType", null), cls2.getMethod("getAccessor", null));
            } catch (NoSuchMethodException unused) {
                c3406a = new C3406a(null, null);
            }
            com.bumptech.glide.d.f25490d = c3406a;
        }
        Method method = c3406a.f45489a;
        if (method != null) {
            Object invoke = method.invoke(recordComponent, null);
            Intrinsics.b(invoke, "null cannot be cast to non-null type java.lang.Class<*>");
            cls = (Class) invoke;
        }
        if (cls != null) {
            return new t(cls);
        }
        throw new NoSuchMethodError("Can't find `getType` method");
    }
}
