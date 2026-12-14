package androidx.room;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes.dex */
public final class b0 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public h4.a f22442j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f22443k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ d0 f22444l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(d0 d0Var, Cj.c cVar) {
        super(cVar);
        this.f22444l = d0Var;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f22443k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f22444l.f(this);
    }
}
