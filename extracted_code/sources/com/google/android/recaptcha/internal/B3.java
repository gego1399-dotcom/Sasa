package com.google.android.recaptcha.internal;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class B3 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public long f31543j;

    /* renamed from: k, reason: collision with root package name */
    public double f31544k;

    /* renamed from: l, reason: collision with root package name */
    public Function1 f31545l;
    public int m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f31546o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ P f31547p;

    /* renamed from: q, reason: collision with root package name */
    public int f31548q;

    /* renamed from: r, reason: collision with root package name */
    public kotlin.jvm.internal.v f31549r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B3(P p10, Cj.c cVar) {
        super(cVar);
        this.f31547p = p10;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f31546o = obj;
        this.f31548q |= LinearLayoutManager.INVALID_OFFSET;
        return this.f31547p.l(0, 0L, 0L, 0.0d, null, this);
    }
}
