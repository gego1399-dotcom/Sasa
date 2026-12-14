package io.ktor.utils.io;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: io.ktor.utils.io.h, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3785h extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public int f47677j;

    /* renamed from: k, reason: collision with root package name */
    public C3790m f47678k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f47679l;
    public final /* synthetic */ C3790m m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3785h(C3790m c3790m, Cj.c cVar) {
        super(cVar);
        this.m = c3790m;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f47679l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.c(0, this);
    }
}
