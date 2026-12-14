package com.google.gson.internal;

import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class o extends s {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Method f33308b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f33309c;

    public o(Method method, Object obj) {
        this.f33308b = method;
        this.f33309c = obj;
    }

    @Override // com.google.gson.internal.s
    public final Object a(Class cls) {
        String a2 = Eh.c.a(cls);
        if (a2 != null) {
            throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(a2));
        }
        return this.f33308b.invoke(this.f33309c, cls);
    }
}
