package com.shakebugs.shake.internal;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.shakebugs.shake.internal.data.db.models.DbUser;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class U0 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public ja f40237j;

    /* renamed from: k, reason: collision with root package name */
    public DbUser f40238k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f40239l;
    public final /* synthetic */ ja m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U0(ja jaVar, Continuation continuation) {
        super(continuation);
        this.m = jaVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f40239l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.e(this);
    }
}
