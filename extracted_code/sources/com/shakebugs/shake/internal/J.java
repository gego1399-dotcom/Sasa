package com.shakebugs.shake.internal;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.shakebugs.shake.internal.ea;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class J extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public ea f40112j;

    /* renamed from: k, reason: collision with root package name */
    public Map f40113k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f40114l;
    public final /* synthetic */ ea m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(ea eaVar, Continuation continuation) {
        super(continuation);
        this.m = eaVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f40114l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.a((ea.a) null, (Continuation) this);
    }
}
