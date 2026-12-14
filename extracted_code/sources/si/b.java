package si;

import Aj.k;
import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes4.dex */
public final class b extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public k f54893j;

    /* renamed from: k, reason: collision with root package name */
    public Bi.d f54894k;

    /* renamed from: l, reason: collision with root package name */
    public Oi.d f54895l;
    public /* synthetic */ Object m;
    public final /* synthetic */ c n;

    /* renamed from: o, reason: collision with root package name */
    public int f54896o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, Cj.c cVar2) {
        super(cVar2);
        this.n = cVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.f54896o |= LinearLayoutManager.INVALID_OFFSET;
        return this.n.b(null, null, null, null, this);
    }
}
