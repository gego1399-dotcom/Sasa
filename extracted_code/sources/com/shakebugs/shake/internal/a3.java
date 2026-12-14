package com.shakebugs.shake.internal;

import Rj.InterfaceC0848d;
import android.app.Application;
import kotlin.jvm.internal.Intrinsics;
import t2.AbstractC4845c;

/* loaded from: classes.dex */
public final class a3 implements androidx.lifecycle.i0 {

    /* renamed from: a, reason: collision with root package name */
    private final Application f40283a;

    /* renamed from: b, reason: collision with root package name */
    private final u5 f40284b;

    /* renamed from: c, reason: collision with root package name */
    private final h9 f40285c;

    /* renamed from: d, reason: collision with root package name */
    private final C2806x1 f40286d;

    /* renamed from: e, reason: collision with root package name */
    private final j5 f40287e;

    /* renamed from: f, reason: collision with root package name */
    private final h5 f40288f;

    /* renamed from: g, reason: collision with root package name */
    private final k5 f40289g;

    /* renamed from: h, reason: collision with root package name */
    private final u8 f40290h;

    public a3(Application application, u5 u5Var, h9 h9Var, C2806x1 c2806x1, j5 j5Var, h5 h5Var, k5 k5Var, u8 u8Var) {
        Intrinsics.d(application, "application");
        this.f40283a = application;
        this.f40284b = u5Var;
        this.f40285c = h9Var;
        this.f40286d = c2806x1;
        this.f40287e = j5Var;
        this.f40288f = h5Var;
        this.f40289g = k5Var;
        this.f40290h = u8Var;
    }

    @Override // androidx.lifecycle.i0
    public /* bridge */ /* synthetic */ androidx.lifecycle.f0 create(InterfaceC0848d interfaceC0848d, AbstractC4845c abstractC4845c) {
        return super.create(interfaceC0848d, abstractC4845c);
    }

    @Override // androidx.lifecycle.i0
    public /* bridge */ /* synthetic */ androidx.lifecycle.f0 create(Class cls, AbstractC4845c abstractC4845c) {
        return super.create(cls, abstractC4845c);
    }

    @Override // androidx.lifecycle.i0
    public androidx.lifecycle.f0 create(Class modelClass) {
        Intrinsics.d(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(z2.class)) {
            return new z2(this.f40283a, this.f40284b, this.f40285c, this.f40286d, this.f40287e, this.f40288f, this.f40289g, this.f40290h);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
