package b2;

import androidx.recyclerview.widget.LinearLayoutManager;
import dl.C3067t;

/* loaded from: classes.dex */
public final class r extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Object f22788j;

    /* renamed from: k, reason: collision with root package name */
    public C1432E f22789k;

    /* renamed from: l, reason: collision with root package name */
    public C3067t f22790l;
    public /* synthetic */ Object m;
    public final /* synthetic */ C1432E n;

    /* renamed from: o, reason: collision with root package name */
    public int f22791o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(C1432E c1432e, Cj.c cVar) {
        super(cVar);
        this.n = c1432e;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.f22791o |= LinearLayoutManager.INVALID_OFFSET;
        return C1432E.c(this.n, null, this);
    }
}
