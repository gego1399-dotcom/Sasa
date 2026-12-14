package si;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes4.dex */
public final class a extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Bi.d f54890j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f54891k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ c f54892l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, Cj.c cVar2) {
        super(cVar2);
        this.f54892l = cVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f54891k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f54892l.a(null, this);
    }
}
