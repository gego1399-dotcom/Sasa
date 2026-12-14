package com.google.android.recaptcha.internal;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class B4 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f31550j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ V2.r f31551k;

    /* renamed from: l, reason: collision with root package name */
    public int f31552l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B4(V2.r rVar, Cj.c cVar) {
        super(cVar);
        this.f31551k = rVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f31550j = obj;
        this.f31552l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f31551k.s(null, this);
    }
}
