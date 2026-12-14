package com.shakebugs.shake.internal;

import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class J2 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public C2806x1 f40119j;

    /* renamed from: k, reason: collision with root package name */
    public String f40120k;

    /* renamed from: l, reason: collision with root package name */
    public List f40121l;
    public /* synthetic */ Object m;
    public final /* synthetic */ C2806x1 n;

    /* renamed from: o, reason: collision with root package name */
    public int f40122o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J2(C2806x1 c2806x1, Continuation continuation) {
        super(continuation);
        this.n = c2806x1;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.f40122o |= LinearLayoutManager.INVALID_OFFSET;
        return this.n.a((Continuation) this);
    }
}
