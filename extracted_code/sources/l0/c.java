package L0;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class c extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f9517j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ d f9518k;

    /* renamed from: l, reason: collision with root package name */
    public int f9519l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, Cj.c cVar) {
        super(cVar);
        this.f9518k = dVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f9517j = obj;
        this.f9519l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f9518k.b(0L, this);
    }
}
