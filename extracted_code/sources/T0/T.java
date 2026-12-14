package T0;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class T extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f15314j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ U f15315k;

    /* renamed from: l, reason: collision with root package name */
    public int f15316l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(U u, Cj.c cVar) {
        super(cVar);
        this.f15315k = u;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f15314j = obj;
        this.f15316l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f15315k.a(null, this);
    }
}
