package L0;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class e extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public long f9524j;

    /* renamed from: k, reason: collision with root package name */
    public long f9525k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f9526l;
    public final /* synthetic */ g m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, Cj.c cVar) {
        super(cVar);
        this.m = gVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f9526l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.j(0L, 0L, this);
    }
}
