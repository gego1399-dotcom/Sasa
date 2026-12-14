package b2;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes.dex */
public final class K extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public L f22671j;

    /* renamed from: k, reason: collision with root package name */
    public Object f22672k;

    /* renamed from: l, reason: collision with root package name */
    public Object f22673l;
    public N m;
    public /* synthetic */ Object n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ L f22674o;

    /* renamed from: p, reason: collision with root package name */
    public int f22675p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(L l10, Cj.c cVar) {
        super(cVar);
        this.f22674o = l10;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.f22675p |= LinearLayoutManager.INVALID_OFFSET;
        return this.f22674o.b(null, this);
    }
}
