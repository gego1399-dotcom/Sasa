package com.braze.storage;

import f2.C3255e;
import gl.InterfaceC3447i;
import gl.InterfaceC3448j;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class f0 implements InterfaceC3447i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3447i f25173a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3255e f25174b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25175c;

    public f0(InterfaceC3447i interfaceC3447i, C3255e c3255e, Object obj) {
        this.f25173a = interfaceC3447i;
        this.f25174b = c3255e;
        this.f25175c = obj;
    }

    @Override // gl.InterfaceC3447i
    public final Object collect(InterfaceC3448j interfaceC3448j, Continuation continuation) {
        Object collect = this.f25173a.collect(new e0(interfaceC3448j, this.f25174b, this.f25175c), continuation);
        return collect == Bj.h.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
    }
}
