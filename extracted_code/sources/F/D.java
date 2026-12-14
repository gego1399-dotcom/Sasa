package F;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class D extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f4502j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ I f4503k;

    /* renamed from: l, reason: collision with root package name */
    public int f4504l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(I i10, Cj.c cVar) {
        super(cVar);
        this.f4503k = i10;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f4502j = obj;
        this.f4504l |= LinearLayoutManager.INVALID_OFFSET;
        return I.N0(this.f4503k, this);
    }
}
