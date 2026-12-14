package Z0;

import androidx.recyclerview.widget.LinearLayoutManager;
import q1.p;

/* loaded from: classes3.dex */
public final class a extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Object f19048j;

    /* renamed from: k, reason: collision with root package name */
    public p f19049k;

    /* renamed from: l, reason: collision with root package name */
    public int f19050l;
    public int m;
    public /* synthetic */ Object n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ d f19051o;

    /* renamed from: p, reason: collision with root package name */
    public int f19052p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(d dVar, Cj.c cVar) {
        super(cVar);
        this.f19051o = dVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.f19052p |= LinearLayoutManager.INVALID_OFFSET;
        return d.a(this.f19051o, null, null, this);
    }
}
