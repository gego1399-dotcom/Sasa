package com.shakebugs.shake.internal;

import Rj.InterfaceC0848d;
import android.app.Application;
import com.shakebugs.shake.internal.domain.models.ShakeReport;
import kotlin.jvm.internal.Intrinsics;
import t2.AbstractC4845c;

/* loaded from: classes.dex */
public final class v4 implements androidx.lifecycle.i0 {

    /* renamed from: a, reason: collision with root package name */
    private final Application f41268a;

    /* renamed from: b, reason: collision with root package name */
    private final ShakeReport f41269b;

    /* renamed from: c, reason: collision with root package name */
    private final s8 f41270c;

    /* renamed from: d, reason: collision with root package name */
    private final u2 f41271d;

    /* renamed from: e, reason: collision with root package name */
    private final k5 f41272e;

    public v4(Application application, ShakeReport shakeReport, s8 s8Var, u2 u2Var, k5 k5Var) {
        Intrinsics.d(application, "application");
        Intrinsics.d(shakeReport, "shakeReport");
        this.f41268a = application;
        this.f41269b = shakeReport;
        this.f41270c = s8Var;
        this.f41271d = u2Var;
        this.f41272e = k5Var;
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
        if (modelClass.isAssignableFrom(u4.class)) {
            return new u4(this.f41268a, this.f41269b, this.f41270c, this.f41271d, this.f41272e);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
