package fl;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes.dex */
public final class g extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f44800j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ i f44801k;

    /* renamed from: l, reason: collision with root package name */
    public int f44802l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar, Cj.c cVar) {
        super(cVar);
        this.f44801k = iVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f44800j = obj;
        this.f44802l |= LinearLayoutManager.INVALID_OFFSET;
        Object E10 = i.E(this.f44801k, this);
        return E10 == Bj.h.getCOROUTINE_SUSPENDED() ? E10 : new p(E10);
    }
}
