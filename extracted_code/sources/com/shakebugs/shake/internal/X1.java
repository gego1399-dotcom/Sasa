package com.shakebugs.shake.internal;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.shakebugs.shake.internal.u2;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class X1 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public u2 f40257j;

    /* renamed from: k, reason: collision with root package name */
    public String f40258k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f40259l;
    public final /* synthetic */ u2 m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X1(u2 u2Var, Continuation continuation) {
        super(continuation);
        this.m = u2Var;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f40259l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.a((u2.a) null, (Continuation) this);
    }
}
