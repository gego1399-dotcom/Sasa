package l7;

import androidx.recyclerview.widget.LinearLayoutManager;
import f7.C3280a;

/* loaded from: classes3.dex */
public final class p extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f51333j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C3280a f51334k;

    /* renamed from: l, reason: collision with root package name */
    public int f51335l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(C3280a c3280a, Cj.c cVar) {
        super(cVar);
        this.f51334k = c3280a;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f51333j = obj;
        this.f51335l |= LinearLayoutManager.INVALID_OFFSET;
        return C3280a.b(this.f51334k, this);
    }
}
