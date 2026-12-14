package dl;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes4.dex */
public final class P extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f42960j;

    /* renamed from: k, reason: collision with root package name */
    public int f42961k;

    public P(Cj.c cVar) {
        super(cVar);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f42960j = obj;
        this.f42961k |= LinearLayoutManager.INVALID_OFFSET;
        return J.f(this);
    }
}
