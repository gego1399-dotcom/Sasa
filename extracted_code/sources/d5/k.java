package d5;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class k extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f41831j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ m f41832k;

    /* renamed from: l, reason: collision with root package name */
    public int f41833l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(m mVar, Cj.c cVar) {
        super(cVar);
        this.f41832k = mVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f41831j = obj;
        this.f41833l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f41832k.b(null, this);
    }
}
