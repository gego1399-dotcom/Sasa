package Mg;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes.dex */
public final class l extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f10292j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ n f10293k;

    /* renamed from: l, reason: collision with root package name */
    public int f10294l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(n nVar, Cj.c cVar) {
        super(cVar);
        this.f10293k = nVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f10292j = obj;
        this.f10294l |= LinearLayoutManager.INVALID_OFFSET;
        return n.a(this.f10293k, this);
    }
}
