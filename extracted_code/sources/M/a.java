package M;

import androidx.recyclerview.widget.LinearLayoutManager;
import z0.C5365c;

/* loaded from: classes3.dex */
public final class a extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public C5365c f9916j;

    /* renamed from: k, reason: collision with root package name */
    public Object[] f9917k;

    /* renamed from: l, reason: collision with root package name */
    public int f9918l;
    public int m;
    public /* synthetic */ Object n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ b f9919o;

    /* renamed from: p, reason: collision with root package name */
    public int f9920p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, Cj.c cVar) {
        super(cVar);
        this.f9919o = bVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.f9920p |= LinearLayoutManager.INVALID_OFFSET;
        return this.f9919o.a(null, this);
    }
}
