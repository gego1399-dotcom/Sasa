package d5;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class l extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public m f41834j;

    /* renamed from: k, reason: collision with root package name */
    public Rf.a f41835k;

    /* renamed from: l, reason: collision with root package name */
    public Object f41836l;
    public /* synthetic */ Object m;
    public final /* synthetic */ m n;

    /* renamed from: o, reason: collision with root package name */
    public int f41837o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, Cj.c cVar) {
        super(cVar);
        this.n = mVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.f41837o |= LinearLayoutManager.INVALID_OFFSET;
        return this.n.a(this);
    }
}
