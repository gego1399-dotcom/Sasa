package com.shakebugs.shake.internal;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class D2 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public u8 f40065j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f40066k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ u8 f40067l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D2(u8 u8Var, Continuation continuation) {
        super(continuation);
        this.f40067l = u8Var;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f40066k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f40067l.a((Unit) null, (Continuation) this);
    }
}
