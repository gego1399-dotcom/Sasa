package com.shakebugs.shake.internal;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class E extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public ca f40068j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f40069k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ ca f40070l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(ca caVar, Continuation continuation) {
        super(continuation);
        this.f40070l = caVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f40069k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f40070l.a((Unit) null, (Continuation) this);
    }
}
