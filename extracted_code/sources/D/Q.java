package D;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class Q extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f2854j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ T f2855k;

    /* renamed from: l, reason: collision with root package name */
    public int f2856l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(T t9, Cj.c cVar) {
        super(cVar);
        this.f2855k = t9;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f2854j = obj;
        this.f2856l |= LinearLayoutManager.INVALID_OFFSET;
        return T.L0(this.f2855k, this);
    }
}
