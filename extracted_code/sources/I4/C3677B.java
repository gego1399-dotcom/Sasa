package i4;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: i4.B, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3677B extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public boolean f46843j;

    /* renamed from: k, reason: collision with root package name */
    public C3689h f46844k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f46845l;
    public final /* synthetic */ C3680E m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3677B(C3680E c3680e, Cj.c cVar) {
        super(cVar);
        this.m = c3680e;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f46845l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.f(false, this);
    }
}
