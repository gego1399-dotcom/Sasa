package com.shakebugs.shake.internal;

import Rj.InterfaceC0848d;
import android.app.Application;
import com.shakebugs.shake.internal.domain.models.ShakeReport;
import kotlin.jvm.internal.Intrinsics;
import t2.AbstractC4845c;

/* loaded from: classes.dex */
public final class j3 implements androidx.lifecycle.i0 {

    /* renamed from: a, reason: collision with root package name */
    private final Application f40723a;

    /* renamed from: b, reason: collision with root package name */
    private final ShakeReport f40724b;

    /* renamed from: c, reason: collision with root package name */
    private final C2794t2 f40725c;

    /* renamed from: d, reason: collision with root package name */
    private final C2804x f40726d;

    /* renamed from: e, reason: collision with root package name */
    private final u2 f40727e;

    public j3(Application application, ShakeReport shakeReport, C2794t2 c2794t2, C2804x c2804x, u2 u2Var) {
        Intrinsics.d(application, "application");
        Intrinsics.d(shakeReport, "shakeReport");
        this.f40723a = application;
        this.f40724b = shakeReport;
        this.f40725c = c2794t2;
        this.f40726d = c2804x;
        this.f40727e = u2Var;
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
        if (modelClass.isAssignableFrom(i3.class)) {
            return new i3(this.f40723a, this.f40724b, this.f40725c, this.f40726d, this.f40727e);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
