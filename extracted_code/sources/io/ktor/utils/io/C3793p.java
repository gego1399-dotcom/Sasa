package io.ktor.utils.io;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: io.ktor.utils.io.p, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3793p extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public boolean f47701j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f47702k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C3794q f47703l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3793p(C3794q c3794q, Cj.c cVar) {
        super(cVar);
        this.f47703l = c3794q;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f47702k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f47703l.d(false, this);
    }
}
