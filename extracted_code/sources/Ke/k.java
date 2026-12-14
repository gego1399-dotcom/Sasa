package Ke;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes.dex */
public final class k extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public l f9162j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f9163k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ l f9164l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, Cj.c cVar) {
        super(cVar);
        this.f9164l = lVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f9163k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f9164l.b(this);
    }
}
