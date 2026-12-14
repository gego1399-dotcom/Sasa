package io.ktor.utils.io;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: io.ktor.utils.io.n, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3791n extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f47695j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C3794q f47696k;

    /* renamed from: l, reason: collision with root package name */
    public int f47697l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3791n(C3794q c3794q, Cj.c cVar) {
        super(cVar);
        this.f47696k = c3794q;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f47695j = obj;
        this.f47697l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f47696k.a(this);
    }
}
