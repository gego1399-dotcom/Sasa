package com.shakebugs.shake.internal;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class R1 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public C2785r1 f40207j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f40208k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C2785r1 f40209l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R1(C2785r1 c2785r1, Continuation continuation) {
        super(continuation);
        this.f40209l = c2785r1;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f40208k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f40209l.a((Unit) null, (Continuation) this);
    }
}
