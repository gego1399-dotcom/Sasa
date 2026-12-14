package com.shakebugs.shake.internal;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.shakebugs.shake.internal.s8;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class V1 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Object f40245j;

    /* renamed from: k, reason: collision with root package name */
    public String f40246k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f40247l;
    public final /* synthetic */ s8 m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V1(s8 s8Var, Continuation continuation) {
        super(continuation);
        this.m = s8Var;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f40247l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.a((s8.a) null, (Continuation) this);
    }
}
