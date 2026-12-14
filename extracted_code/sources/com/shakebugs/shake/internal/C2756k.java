package com.shakebugs.shake.internal;

import Rj.InterfaceC0848d;
import android.app.Application;
import com.shakebugs.shake.internal.domain.models.ShakeReport;
import kotlin.jvm.internal.Intrinsics;
import t2.AbstractC4845c;

/* renamed from: com.shakebugs.shake.internal.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2756k implements androidx.lifecycle.i0 {

    /* renamed from: a, reason: collision with root package name */
    private final Application f40752a;

    /* renamed from: b, reason: collision with root package name */
    private final ShakeReport f40753b;

    /* renamed from: c, reason: collision with root package name */
    private final xa f40754c;

    /* renamed from: d, reason: collision with root package name */
    private final u2 f40755d;

    public C2756k(Application application, ShakeReport shakeReport, xa xaVar, u2 u2Var) {
        Intrinsics.d(application, "application");
        Intrinsics.d(shakeReport, "shakeReport");
        this.f40752a = application;
        this.f40753b = shakeReport;
        this.f40754c = xaVar;
        this.f40755d = u2Var;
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
        if (modelClass.isAssignableFrom(C2752j.class)) {
            return new C2752j(this.f40752a, this.f40753b, this.f40754c, this.f40755d);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
