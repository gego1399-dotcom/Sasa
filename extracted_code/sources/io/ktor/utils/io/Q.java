package io.ktor.utils.io;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes4.dex */
public final class Q extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f47653j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ S f47654k;

    /* renamed from: l, reason: collision with root package name */
    public int f47655l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(S s6, Cj.c cVar) {
        super(cVar);
        this.f47654k = s6;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f47653j = obj;
        this.f47655l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f47654k.c(0, this);
    }
}
