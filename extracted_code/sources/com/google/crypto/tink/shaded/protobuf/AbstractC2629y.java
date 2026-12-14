package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2629y implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public final A f32985a;

    /* renamed from: b, reason: collision with root package name */
    public A f32986b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f32987c = false;

    public AbstractC2629y(A a2) {
        this.f32985a = a2;
        this.f32986b = (A) a2.f(4);
    }

    public static void d(A a2, A a10) {
        a0 a0Var = a0.f32911c;
        a0Var.getClass();
        a0Var.a(a2.getClass()).j(a2, a10);
    }

    public final A a() {
        A b7 = b();
        if (b7.i()) {
            return b7;
        }
        throw new g0();
    }

    public final A b() {
        if (this.f32987c) {
            return this.f32986b;
        }
        A a2 = this.f32986b;
        a2.getClass();
        a0 a0Var = a0.f32911c;
        a0Var.getClass();
        a0Var.a(a2.getClass()).a(a2);
        this.f32987c = true;
        return this.f32986b;
    }

    public final void c() {
        if (this.f32987c) {
            A a2 = (A) this.f32986b.f(4);
            d(a2, this.f32986b);
            this.f32986b = a2;
            this.f32987c = false;
        }
    }

    public final Object clone() {
        AbstractC2629y abstractC2629y = (AbstractC2629y) this.f32985a.f(5);
        A b7 = b();
        abstractC2629y.c();
        d(abstractC2629y.f32986b, b7);
        return abstractC2629y;
    }
}
