package com.shakebugs.shake.internal;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.shakebugs.shake.internal.w8;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class G2 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public w8 f40093j;

    /* renamed from: k, reason: collision with root package name */
    public String f40094k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f40095l;
    public final /* synthetic */ w8 m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G2(w8 w8Var, Continuation continuation) {
        super(continuation);
        this.m = w8Var;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f40095l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.a((w8.a) null, (Continuation) this);
    }
}
