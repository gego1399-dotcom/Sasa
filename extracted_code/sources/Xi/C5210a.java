package xi;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: xi.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5210a extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f57559j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C5213d f57560k;

    /* renamed from: l, reason: collision with root package name */
    public int f57561l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5210a(C5213d c5213d, Cj.c cVar) {
        super(cVar);
        this.f57560k = c5213d;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f57559j = obj;
        this.f57561l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f57560k.b(this);
    }
}
