package com.shakebugs.shake.internal;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.shakebugs.shake.internal.o7;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class K1 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public o7 f40128j;

    /* renamed from: k, reason: collision with root package name */
    public String f40129k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f40130l;
    public final /* synthetic */ o7 m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K1(o7 o7Var, Continuation continuation) {
        super(continuation);
        this.m = o7Var;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f40130l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.a((o7.a) null, (Continuation) this);
    }
}
