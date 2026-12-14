package com.google.android.recaptcha.internal;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class D4 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f31589j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C2602z4 f31590k;

    /* renamed from: l, reason: collision with root package name */
    public int f31591l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D4(C2602z4 c2602z4, Cj.c cVar) {
        super(cVar);
        this.f31590k = c2602z4;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f31589j = obj;
        this.f31591l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f31590k.b(null, null, this);
    }
}
