package F;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: F.k0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0342k0 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f4697j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C0344l0 f4698k;

    /* renamed from: l, reason: collision with root package name */
    public int f4699l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0342k0(C0344l0 c0344l0, Cj.c cVar) {
        super(cVar);
        this.f4698k = c0344l0;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f4697j = obj;
        this.f4699l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f4698k.e(this);
    }
}
