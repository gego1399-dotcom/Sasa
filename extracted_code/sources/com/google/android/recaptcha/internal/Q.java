package com.google.android.recaptcha.internal;

import java.util.List;

/* loaded from: classes3.dex */
public abstract class Q implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public final T f31924a;

    /* renamed from: b, reason: collision with root package name */
    public T f31925b;

    public Q(T t9) {
        this.f31924a = t9;
        if (t9.v()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f31925b = t9.h();
    }

    public static void a(int i10, List list) {
        int size = list.size() - i10;
        String t9 = Rh.C.t(new StringBuilder(String.valueOf(size).length() + 26), "Element at index ", size, " is null.");
        int size2 = list.size();
        while (true) {
            size2--;
            if (size2 < i10) {
                throw new NullPointerException(t9);
            }
            list.remove(size2);
        }
    }

    public final void b() {
        if (this.f31925b.v()) {
            return;
        }
        c();
    }

    public final void c() {
        T h6 = this.f31924a.h();
        C2535s0.f32620c.a(h6.getClass()).a(h6, this.f31925b);
        this.f31925b = h6;
    }

    public final Object clone() {
        Q q5 = (Q) this.f31924a.u(5);
        q5.f31925b = d();
        return q5;
    }

    public final T d() {
        if (!this.f31925b.v()) {
            return this.f31925b;
        }
        T t9 = this.f31925b;
        t9.getClass();
        C2535s0.f32620c.a(t9.getClass()).d(t9);
        t9.g();
        return this.f31925b;
    }

    public final T e() {
        T d7 = d();
        d7.getClass();
        if (T.r(d7, true)) {
            return d7;
        }
        throw new C0();
    }

    public final void f(T t9) {
        if (this.f31924a.equals(t9)) {
            return;
        }
        if (!this.f31925b.v()) {
            c();
        }
        T t10 = this.f31925b;
        C2535s0.f32620c.a(t10.getClass()).a(t10, t9);
    }
}
