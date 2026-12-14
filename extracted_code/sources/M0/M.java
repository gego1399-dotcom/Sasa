package M0;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class M extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f9955j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ N f9956k;

    /* renamed from: l, reason: collision with root package name */
    public int f9957l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(N n, Cj.a aVar) {
        super(aVar);
        this.f9956k = n;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f9955j = obj;
        this.f9957l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f9956k.g(0L, null, this);
    }
}
