package i4;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: i4.C, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3678C extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Object f46846j;

    /* renamed from: k, reason: collision with root package name */
    public Throwable f46847k;

    /* renamed from: l, reason: collision with root package name */
    public int f46848l;
    public /* synthetic */ Object m;
    public final /* synthetic */ C3680E n;

    /* renamed from: o, reason: collision with root package name */
    public int f46849o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3678C(C3680E c3680e, Cj.c cVar) {
        super(cVar);
        this.n = c3680e;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.f46849o |= LinearLayoutManager.INVALID_OFFSET;
        return this.n.g(null, null, this);
    }
}
