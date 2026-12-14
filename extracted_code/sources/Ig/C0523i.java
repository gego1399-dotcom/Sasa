package Ig;

import java.lang.reflect.Method;

/* renamed from: Ig.i, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0523i extends S {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Method f8044k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f8045l;
    public final /* synthetic */ Class m;

    public C0523i(Method method, Object obj, Class cls) {
        this.f8044k = method;
        this.f8045l = obj;
        this.m = cls;
    }

    @Override // Ig.S
    public final Object e() {
        return this.f8044k.invoke(this.f8045l, this.m);
    }

    public final String toString() {
        return this.m.getName();
    }
}
