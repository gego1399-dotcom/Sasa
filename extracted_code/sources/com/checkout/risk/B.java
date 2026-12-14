package com.checkout.risk;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class B extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public C f26571j;

    /* renamed from: k, reason: collision with root package name */
    public Object f26572k;

    /* renamed from: l, reason: collision with root package name */
    public long f26573l;
    public double m;
    public /* synthetic */ Object n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C f26574o;

    /* renamed from: p, reason: collision with root package name */
    public int f26575p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(C c2, Cj.c cVar) {
        super(cVar);
        this.f26574o = c2;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.f26575p |= LinearLayoutManager.INVALID_OFFSET;
        return this.f26574o.a(null, this);
    }
}
