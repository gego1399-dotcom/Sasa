package com.google.gson.internal;

import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public final class p extends s {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Method f33310b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f33311c;

    public p(int i10, Method method) {
        this.f33310b = method;
        this.f33311c = i10;
    }

    @Override // com.google.gson.internal.s
    public final Object a(Class cls) {
        String a2 = Eh.c.a(cls);
        if (a2 != null) {
            throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(a2));
        }
        return this.f33310b.invoke(null, cls, Integer.valueOf(this.f33311c));
    }
}
