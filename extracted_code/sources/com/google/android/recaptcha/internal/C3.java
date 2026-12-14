package com.google.android.recaptcha.internal;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class C3 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Function1 f31561j;

    /* renamed from: k, reason: collision with root package name */
    public Function1 f31562k;

    /* renamed from: l, reason: collision with root package name */
    public long f31563l;
    public long m;
    public double n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f31564o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ P f31565p;

    /* renamed from: q, reason: collision with root package name */
    public int f31566q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3(P p10, Cj.c cVar) {
        super(cVar);
        this.f31565p = p10;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f31564o = obj;
        this.f31566q |= LinearLayoutManager.INVALID_OFFSET;
        return this.f31565p.o(null, 0L, 0L, 0.0d, null, this);
    }
}
