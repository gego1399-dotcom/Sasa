package b2;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: b2.J, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1437J extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public L f22667j;

    /* renamed from: k, reason: collision with root package name */
    public C1434G f22668k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f22669l;
    public /* synthetic */ Object m;
    public final /* synthetic */ L n;

    /* renamed from: o, reason: collision with root package name */
    public int f22670o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1437J(L l10, Cj.c cVar) {
        super(cVar);
        this.n = l10;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.f22670o |= LinearLayoutManager.INVALID_OFFSET;
        return this.n.a(null, this);
    }
}
