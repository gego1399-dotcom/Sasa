package com.shakebugs.shake.internal;

import Rj.InterfaceC0848d;
import android.app.Application;
import kotlin.jvm.internal.Intrinsics;
import t2.AbstractC4845c;

/* renamed from: com.shakebugs.shake.internal.j0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2753j0 implements androidx.lifecycle.i0 {

    /* renamed from: a, reason: collision with root package name */
    private final Application f40711a;

    /* renamed from: b, reason: collision with root package name */
    private final String f40712b;

    /* renamed from: c, reason: collision with root package name */
    private final C2725c0 f40713c;

    /* renamed from: d, reason: collision with root package name */
    private final C2810z f40714d;

    /* renamed from: e, reason: collision with root package name */
    private final i5 f40715e;

    /* renamed from: f, reason: collision with root package name */
    private final f5 f40716f;

    /* renamed from: g, reason: collision with root package name */
    private final g5 f40717g;

    /* renamed from: h, reason: collision with root package name */
    private final u2 f40718h;

    /* renamed from: i, reason: collision with root package name */
    private final C2769n0 f40719i;

    /* renamed from: j, reason: collision with root package name */
    private final n7 f40720j;

    /* renamed from: k, reason: collision with root package name */
    private final w8 f40721k;

    /* renamed from: l, reason: collision with root package name */
    private final o7 f40722l;
    private final C2806x1 m;

    public C2753j0(Application application, String ticketId, C2725c0 c2725c0, C2810z c2810z, i5 i5Var, f5 f5Var, g5 g5Var, u2 u2Var, C2769n0 c2769n0, n7 n7Var, w8 w8Var, o7 o7Var, C2806x1 c2806x1) {
        Intrinsics.d(application, "application");
        Intrinsics.d(ticketId, "ticketId");
        this.f40711a = application;
        this.f40712b = ticketId;
        this.f40713c = c2725c0;
        this.f40714d = c2810z;
        this.f40715e = i5Var;
        this.f40716f = f5Var;
        this.f40717g = g5Var;
        this.f40718h = u2Var;
        this.f40719i = c2769n0;
        this.f40720j = n7Var;
        this.f40721k = w8Var;
        this.f40722l = o7Var;
        this.m = c2806x1;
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
        if (modelClass.isAssignableFrom(C2749i0.class)) {
            return new C2749i0(this.f40711a, this.f40712b, this.f40713c, this.f40714d, this.f40715e, this.f40716f, this.f40717g, this.f40718h, this.f40719i, this.f40720j, this.f40721k, this.f40722l, this.m);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
