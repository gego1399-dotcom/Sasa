package com.shakebugs.shake.internal;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.shakebugs.shake.internal.f5;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class K extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public f5 f40123j;

    /* renamed from: k, reason: collision with root package name */
    public String f40124k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f40125l;
    public final /* synthetic */ f5 m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(f5 f5Var, Continuation continuation) {
        super(continuation);
        this.m = f5Var;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f40125l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.a((f5.a) null, (Continuation) this);
    }
}
