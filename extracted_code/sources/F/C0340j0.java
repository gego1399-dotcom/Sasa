package F;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: F.j0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0340j0 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f4690j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C0344l0 f4691k;

    /* renamed from: l, reason: collision with root package name */
    public int f4692l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0340j0(C0344l0 c0344l0, Cj.c cVar) {
        super(cVar);
        this.f4691k = c0344l0;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f4690j = obj;
        this.f4692l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f4691k.c(this);
    }
}
