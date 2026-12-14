package com.shakebugs.shake.internal;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.shakebugs.shake.internal.n7;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class H1 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public n7 f40101j;

    /* renamed from: k, reason: collision with root package name */
    public String f40102k;

    /* renamed from: l, reason: collision with root package name */
    public String f40103l;
    public /* synthetic */ Object m;
    public final /* synthetic */ n7 n;

    /* renamed from: o, reason: collision with root package name */
    public int f40104o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H1(n7 n7Var, Continuation continuation) {
        super(continuation);
        this.n = n7Var;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.f40104o |= LinearLayoutManager.INVALID_OFFSET;
        return this.n.a((n7.a) null, (Continuation) this);
    }
}
