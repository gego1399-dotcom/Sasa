package F;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class E extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public C0353q f4506j;

    /* renamed from: k, reason: collision with root package name */
    public G.b f4507k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f4508l;
    public final /* synthetic */ I m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(I i10, Cj.c cVar) {
        super(cVar);
        this.m = i10;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f4508l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return I.O0(this.m, null, this);
    }
}
