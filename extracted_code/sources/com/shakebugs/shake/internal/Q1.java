package com.shakebugs.shake.internal;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class Q1 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public C2780q f40201j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f40202k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C2780q f40203l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q1(C2780q c2780q, Continuation continuation) {
        super(continuation);
        this.f40203l = c2780q;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f40202k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f40203l.a(this);
    }
}
