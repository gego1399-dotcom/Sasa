package com.shakebugs.shake.internal;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.shakebugs.shake.internal.x8;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class L2 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public x8 f40143j;

    /* renamed from: k, reason: collision with root package name */
    public Object f40144k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f40145l;
    public final /* synthetic */ x8 m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L2(x8 x8Var, Continuation continuation) {
        super(continuation);
        this.m = x8Var;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f40145l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.a((x8.a) null, (Continuation) this);
    }
}
