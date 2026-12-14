package b2;

import androidx.recyclerview.widget.LinearLayoutManager;
import nl.C4452c;

/* renamed from: b2.q, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1454q extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public C1432E f22785j;

    /* renamed from: k, reason: collision with root package name */
    public C4452c f22786k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f22787l;
    public final /* synthetic */ C1432E m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1454q(C1432E c1432e, Cj.c cVar) {
        super(cVar);
        this.m = c1432e;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f22787l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return C1432E.b(this.m, this);
    }
}
