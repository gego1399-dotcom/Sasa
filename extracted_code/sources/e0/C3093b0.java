package e0;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: e0.b0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3093b0 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public C3090a0 f43530j;

    /* renamed from: k, reason: collision with root package name */
    public long f43531k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f43532l;
    public final /* synthetic */ C3090a0 m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3093b0(C3090a0 c3090a0, Cj.c cVar) {
        super(cVar);
        this.m = c3090a0;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f43532l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.j(0L, 0L, this);
    }
}
