package u8;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class k extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f55422j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ E8.a f55423k;

    /* renamed from: l, reason: collision with root package name */
    public int f55424l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(E8.a aVar, Cj.c cVar) {
        super(cVar);
        this.f55423k = aVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f55422j = obj;
        this.f55424l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f55423k.a(null, null, this);
    }
}
