package com.shakebugs.shake.internal;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.shakebugs.shake.internal.i5;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class O0 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public i5 f40170j;

    /* renamed from: k, reason: collision with root package name */
    public String f40171k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f40172l;
    public final /* synthetic */ i5 m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O0(i5 i5Var, Continuation continuation) {
        super(continuation);
        this.m = i5Var;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f40172l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.a((i5.a) null, (Continuation) this);
    }
}
