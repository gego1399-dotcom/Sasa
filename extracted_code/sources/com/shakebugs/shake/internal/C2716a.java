package com.shakebugs.shake.internal;

import Rj.InterfaceC0848d;
import android.app.Application;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import t2.AbstractC4845c;

/* renamed from: com.shakebugs.shake.internal.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2716a implements androidx.lifecycle.i0 {

    /* renamed from: a, reason: collision with root package name */
    private final Application f40272a;

    /* renamed from: b, reason: collision with root package name */
    private final int f40273b;

    /* renamed from: c, reason: collision with root package name */
    private final ArrayList f40274c;

    /* renamed from: d, reason: collision with root package name */
    private final wa f40275d;

    /* renamed from: e, reason: collision with root package name */
    private final u2 f40276e;

    public C2716a(Application application, int i10, ArrayList data, wa waVar, u2 u2Var) {
        Intrinsics.d(application, "application");
        Intrinsics.d(data, "data");
        this.f40272a = application;
        this.f40273b = i10;
        this.f40274c = data;
        this.f40275d = waVar;
        this.f40276e = u2Var;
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
        if (modelClass.isAssignableFrom(C2744h.class)) {
            return new C2744h(this.f40272a, this.f40273b, this.f40274c, this.f40275d, this.f40276e);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
