package m7;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class m extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f51676j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ t7.d f51677k;

    /* renamed from: l, reason: collision with root package name */
    public int f51678l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(t7.d dVar, Cj.c cVar) {
        super(cVar);
        this.f51677k = dVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f51676j = obj;
        this.f51678l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f51677k.d(this);
    }
}
