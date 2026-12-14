package com.shakebugs.shake.internal;

import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class K2 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public C2806x1 f40131j;

    /* renamed from: k, reason: collision with root package name */
    public String f40132k;

    /* renamed from: l, reason: collision with root package name */
    public Iterator f40133l;
    public /* synthetic */ Object m;
    public final /* synthetic */ C2806x1 n;

    /* renamed from: o, reason: collision with root package name */
    public int f40134o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K2(C2806x1 c2806x1, Continuation continuation) {
        super(continuation);
        this.n = c2806x1;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object a2;
        this.m = obj;
        this.f40134o |= LinearLayoutManager.INVALID_OFFSET;
        a2 = this.n.a(null, null, this);
        return a2;
    }
}
