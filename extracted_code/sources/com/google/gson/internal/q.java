package com.google.gson.internal;

import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public final class q extends s {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Method f33312b;

    public q(Method method) {
        this.f33312b = method;
    }

    @Override // com.google.gson.internal.s
    public final Object a(Class cls) {
        String a2 = Eh.c.a(cls);
        if (a2 != null) {
            throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(a2));
        }
        return this.f33312b.invoke(null, cls, Object.class);
    }
}
