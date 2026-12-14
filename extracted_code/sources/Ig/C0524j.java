package Ig;

import java.lang.reflect.Method;

/* renamed from: Ig.j, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0524j extends S {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Method f8046k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Class f8047l;
    public final /* synthetic */ int m;

    public C0524j(Method method, Class cls, int i10) {
        this.f8046k = method;
        this.f8047l = cls;
        this.m = i10;
    }

    @Override // Ig.S
    public final Object e() {
        return this.f8046k.invoke(null, this.f8047l, Integer.valueOf(this.m));
    }

    public final String toString() {
        return this.f8047l.getName();
    }
}
