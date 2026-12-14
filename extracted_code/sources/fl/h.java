package fl;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes.dex */
public final class h extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f44803j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ i f44804k;

    /* renamed from: l, reason: collision with root package name */
    public int f44805l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, Cj.c cVar) {
        super(cVar);
        this.f44804k = iVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f44803j = obj;
        this.f44805l |= LinearLayoutManager.INVALID_OFFSET;
        Object F5 = this.f44804k.F(null, 0, 0L, this);
        return F5 == Bj.h.getCOROUTINE_SUSPENDED() ? F5 : new p(F5);
    }
}
