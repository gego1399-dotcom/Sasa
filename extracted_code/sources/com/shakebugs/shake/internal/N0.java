package com.shakebugs.shake.internal;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class N0 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public i3 f40157j;

    /* renamed from: k, reason: collision with root package name */
    public com.google.gson.i f40158k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f40159l;
    public final /* synthetic */ i3 m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N0(i3 i3Var, Continuation continuation) {
        super(continuation);
        this.m = i3Var;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object a2;
        this.f40159l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        a2 = this.m.a(this);
        return a2;
    }
}
