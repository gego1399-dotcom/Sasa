package com.checkout.risk;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: com.checkout.risk.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1699c extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f26597j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C1702f f26598k;

    /* renamed from: l, reason: collision with root package name */
    public int f26599l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1699c(C1702f c1702f, Cj.c cVar) {
        super(cVar);
        this.f26598k = c1702f;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f26597j = obj;
        this.f26599l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f26598k.a(null, this);
    }
}
