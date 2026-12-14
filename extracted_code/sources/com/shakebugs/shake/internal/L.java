package com.shakebugs.shake.internal;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.shakebugs.shake.internal.f6;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class L extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public f6 f40135j;

    /* renamed from: k, reason: collision with root package name */
    public String f40136k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f40137l;
    public final /* synthetic */ f6 m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(f6 f6Var, Continuation continuation) {
        super(continuation);
        this.m = f6Var;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f40137l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.a((f6.a) null, (Continuation) this);
    }
}
