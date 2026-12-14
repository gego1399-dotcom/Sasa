package com.checkout.risk;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import ci.y0;

/* loaded from: classes3.dex */
public final class v extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Context f26628j;

    /* renamed from: k, reason: collision with root package name */
    public E f26629k;

    /* renamed from: l, reason: collision with root package name */
    public V2.r f26630l;
    public long m;
    public /* synthetic */ Object n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ y0 f26631o;

    /* renamed from: p, reason: collision with root package name */
    public int f26632p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(y0 y0Var, Cj.c cVar) {
        super(cVar);
        this.f26631o = y0Var;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.f26632p |= LinearLayoutManager.INVALID_OFFSET;
        return this.f26631o.f(null, null, this);
    }
}
