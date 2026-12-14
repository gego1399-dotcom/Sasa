package com.checkout.components.wallet;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class h extends Cj.c {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f26539a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletComponent f26540b;

    /* renamed from: c, reason: collision with root package name */
    public int f26541c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(WalletComponent walletComponent, Continuation continuation) {
        super(continuation);
        this.f26540b = walletComponent;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f26539a = obj;
        this.f26541c |= LinearLayoutManager.INVALID_OFFSET;
        return this.f26540b.isAvailable(this);
    }
}
