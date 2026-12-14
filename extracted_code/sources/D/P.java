package D;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class P extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public G.g f2851j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f2852k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ T f2853l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(T t9, Cj.c cVar) {
        super(cVar);
        this.f2853l = t9;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f2852k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return T.K0(this.f2853l, this);
    }
}
