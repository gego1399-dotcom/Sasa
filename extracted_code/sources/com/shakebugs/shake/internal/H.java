package com.shakebugs.shake.internal;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.shakebugs.shake.internal.da;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class H extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public da f40096j;

    /* renamed from: k, reason: collision with root package name */
    public String f40097k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f40098l;
    public final /* synthetic */ da m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(da daVar, Continuation continuation) {
        super(continuation);
        this.m = daVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f40098l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.a((da.a) null, (Continuation) this);
    }
}
