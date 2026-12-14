package com.google.android.recaptcha.internal;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class Q4 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public U4 f31931j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f31932k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ R4 f31933l;
    public int m;
    public String n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q4(R4 r42, Cj.c cVar) {
        super(cVar);
        this.f31933l = r42;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f31932k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return R4.b(this.f31933l, null, null, this);
    }
}
