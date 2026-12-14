package com.shakebugs.shake.internal;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class T extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public g5 f40221j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f40222k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ g5 f40223l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(g5 g5Var, Continuation continuation) {
        super(continuation);
        this.f40223l = g5Var;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f40222k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f40223l.a((Unit) null, (Continuation) this);
    }
}
