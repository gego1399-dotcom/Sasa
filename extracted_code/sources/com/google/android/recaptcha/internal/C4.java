package com.google.android.recaptcha.internal;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class C4 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f31567j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C2602z4 f31568k;

    /* renamed from: l, reason: collision with root package name */
    public int f31569l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4(C2602z4 c2602z4, Cj.c cVar) {
        super(cVar);
        this.f31568k = c2602z4;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f31567j = obj;
        this.f31569l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f31568k.a(this);
    }
}
