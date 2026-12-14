package com.braze.storage;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class z extends Cj.c {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f25322a;

    /* renamed from: b, reason: collision with root package name */
    public int f25323b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a0 f25324c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(a0 a0Var, Continuation continuation) {
        super(continuation);
        this.f25324c = a0Var;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f25322a = obj;
        this.f25323b |= LinearLayoutManager.INVALID_OFFSET;
        return this.f25324c.emit(null, this);
    }
}
