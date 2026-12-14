package e5;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class h extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public i f43982j;

    /* renamed from: k, reason: collision with root package name */
    public g f43983k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f43984l;
    public final /* synthetic */ i m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, Cj.c cVar) {
        super(cVar);
        this.m = iVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f43984l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.b(null, this);
    }
}
