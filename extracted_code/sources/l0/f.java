package L0;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class f extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public long f9527j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f9528k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ g f9529l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, Cj.c cVar) {
        super(cVar);
        this.f9529l = gVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f9528k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f9529l.k0(0L, this);
    }
}
