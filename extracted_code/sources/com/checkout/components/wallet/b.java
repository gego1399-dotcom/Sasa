package com.checkout.components.wallet;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class b extends Cj.c {

    /* renamed from: a, reason: collision with root package name */
    public Object f26463a;

    /* renamed from: b, reason: collision with root package name */
    public Object f26464b;

    /* renamed from: c, reason: collision with root package name */
    public Object f26465c;

    /* renamed from: d, reason: collision with root package name */
    public Object f26466d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f26467e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ GooglePayMediator f26468f;

    /* renamed from: g, reason: collision with root package name */
    public int f26469g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(GooglePayMediator googlePayMediator, Continuation continuation) {
        super(continuation);
        this.f26468f = googlePayMediator;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f26467e = obj;
        this.f26469g |= LinearLayoutManager.INVALID_OFFSET;
        return this.f26468f.isGooglePayReady(this);
    }
}
