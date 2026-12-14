package com.google.android.recaptcha.internal;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class P4 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f31914j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ R4 f31915k;

    /* renamed from: l, reason: collision with root package name */
    public int f31916l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P4(R4 r42, Cj.c cVar) {
        super(cVar);
        this.f31915k = r42;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f31914j = obj;
        this.f31916l |= LinearLayoutManager.INVALID_OFFSET;
        return R4.c(this.f31915k, null, this);
    }
}
