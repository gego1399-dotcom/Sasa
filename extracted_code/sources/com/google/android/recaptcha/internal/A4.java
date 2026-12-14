package com.google.android.recaptcha.internal;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class A4 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f31519j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Ve.a f31520k;

    /* renamed from: l, reason: collision with root package name */
    public int f31521l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A4(Ve.a aVar, Cj.c cVar) {
        super(cVar);
        this.f31520k = aVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f31519j = obj;
        this.f31521l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f31520k.t(null, this);
    }
}
