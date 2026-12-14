package com.braze.storage;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class d0 extends Cj.c {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f25153a;

    /* renamed from: b, reason: collision with root package name */
    public int f25154b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e0 f25155c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(e0 e0Var, Continuation continuation) {
        super(continuation);
        this.f25155c = e0Var;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f25153a = obj;
        this.f25154b |= LinearLayoutManager.INVALID_OFFSET;
        return this.f25155c.emit(null, this);
    }
}
