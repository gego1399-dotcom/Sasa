package b2;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: b2.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1456t extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public C1432E f22795j;

    /* renamed from: k, reason: collision with root package name */
    public int f22796k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f22797l;
    public final /* synthetic */ C1432E m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1456t(C1432E c1432e, Cj.c cVar) {
        super(cVar);
        this.m = c1432e;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f22797l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.h(this);
    }
}
