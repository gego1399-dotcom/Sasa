package m7;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class t extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public U.f f51698j;

    /* renamed from: k, reason: collision with root package name */
    public s7.h f51699k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f51700l;
    public final /* synthetic */ I7.a m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(I7.a aVar, Cj.c cVar) {
        super(cVar);
        this.m = aVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f51700l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return I7.a.K(this.m, null, this);
    }
}
