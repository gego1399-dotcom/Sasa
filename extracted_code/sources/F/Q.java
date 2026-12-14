package F;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class Q extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public M0.N f4589j;

    /* renamed from: k, reason: collision with root package name */
    public M0.p f4590k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f4591l;
    public int m;

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f4591l = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return K0.c.o(null, null, this);
    }
}
