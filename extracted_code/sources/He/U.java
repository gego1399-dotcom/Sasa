package He;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes.dex */
public final class U extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public V f6360j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f6361k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ V f6362l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U(V v10, Cj.c cVar) {
        super(cVar);
        this.f6362l = v10;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f6361k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return V.a(this.f6362l, this);
    }
}
