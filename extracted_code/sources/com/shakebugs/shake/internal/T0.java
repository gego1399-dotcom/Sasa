package com.shakebugs.shake.internal;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class T0 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f40224j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ ja f40225k;

    /* renamed from: l, reason: collision with root package name */
    public int f40226l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T0(ja jaVar, Continuation continuation) {
        super(continuation);
        this.f40225k = jaVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f40224j = obj;
        this.f40226l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f40225k.c(this);
    }
}
