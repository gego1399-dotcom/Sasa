package com.shakebugs.shake.internal;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.shakebugs.shake.internal.data.db.models.DbUser;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class S0 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public ja f40215j;

    /* renamed from: k, reason: collision with root package name */
    public DbUser f40216k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f40217l;
    public final /* synthetic */ ja m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S0(ja jaVar, Continuation continuation) {
        super(continuation);
        this.m = jaVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f40217l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.a(this);
    }
}
