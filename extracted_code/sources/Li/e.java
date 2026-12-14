package Li;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes4.dex */
public final class e extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f9861j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ i f9862k;

    /* renamed from: l, reason: collision with root package name */
    public int f9863l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(i iVar, Cj.c cVar) {
        super(cVar);
        this.f9862k = iVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f9861j = obj;
        this.f9863l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f9862k.b(null, null, null, this);
    }
}
