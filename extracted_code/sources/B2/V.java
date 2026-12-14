package b2;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes.dex */
public final class V extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Object f22695j;

    /* renamed from: k, reason: collision with root package name */
    public Object f22696k;

    /* renamed from: l, reason: collision with root package name */
    public Object f22697l;
    public /* synthetic */ Object m;
    public final /* synthetic */ X n;

    /* renamed from: o, reason: collision with root package name */
    public int f22698o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(X x10, Cj.c cVar) {
        super(cVar);
        this.n = x10;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.f22698o |= LinearLayoutManager.INVALID_OFFSET;
        return this.n.a(null, this);
    }
}
