package e5;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class e extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public g f43967j;

    /* renamed from: k, reason: collision with root package name */
    public i f43968k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f43969l;
    public final /* synthetic */ g m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, Cj.c cVar) {
        super(cVar);
        this.m = gVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f43969l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.d(null, this);
    }
}
