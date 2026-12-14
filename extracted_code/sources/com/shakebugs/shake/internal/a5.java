package com.shakebugs.shake.internal;

import Rj.InterfaceC0848d;
import android.app.Application;
import com.shakebugs.shake.form.ShakeForm;
import com.shakebugs.shake.internal.domain.models.ShakeReport;
import kotlin.jvm.internal.Intrinsics;
import t2.AbstractC4845c;

/* loaded from: classes.dex */
public final class a5 implements androidx.lifecycle.i0 {

    /* renamed from: a, reason: collision with root package name */
    private final Application f40291a;

    /* renamed from: b, reason: collision with root package name */
    private final ShakeReport f40292b;

    /* renamed from: c, reason: collision with root package name */
    private final ShakeForm f40293c;

    /* renamed from: d, reason: collision with root package name */
    private final h8 f40294d;

    /* renamed from: e, reason: collision with root package name */
    private final r f40295e;

    /* renamed from: f, reason: collision with root package name */
    private final u2 f40296f;

    public a5(Application application, ShakeReport shakeReport, ShakeForm shakeForm, h8 h8Var, r rVar, u2 u2Var) {
        Intrinsics.d(application, "application");
        Intrinsics.d(shakeReport, "shakeReport");
        Intrinsics.d(shakeForm, "shakeForm");
        this.f40291a = application;
        this.f40292b = shakeReport;
        this.f40293c = shakeForm;
        this.f40294d = h8Var;
        this.f40295e = rVar;
        this.f40296f = u2Var;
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
        if (modelClass.isAssignableFrom(z4.class)) {
            return new z4(this.f40291a, this.f40292b, this.f40293c, this.f40294d, this.f40295e, this.f40296f);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
