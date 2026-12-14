package io.ktor.utils.io;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: io.ktor.utils.io.i, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3786i extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public C3790m f47680j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f47681k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C3790m f47682l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3786i(C3790m c3790m, Cj.c cVar) {
        super(cVar);
        this.f47682l = c3790m;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f47681k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f47682l.h(this);
    }
}
