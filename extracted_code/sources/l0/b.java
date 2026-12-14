package L0;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class b extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f9514j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ d f9515k;

    /* renamed from: l, reason: collision with root package name */
    public int f9516l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, Cj.c cVar) {
        super(cVar);
        this.f9515k = dVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f9514j = obj;
        this.f9516l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f9515k.a(0L, 0L, this);
    }
}
