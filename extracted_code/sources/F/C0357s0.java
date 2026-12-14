package F;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: F.s0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0357s0 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public long f4722j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f4723k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0359t0 f4724l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0357s0(C0359t0 c0359t0, Cj.c cVar) {
        super(cVar);
        this.f4724l = c0359t0;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f4723k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f4724l.j(0L, 0L, this);
    }
}
