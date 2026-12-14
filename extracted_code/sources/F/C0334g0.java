package F;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: F.g0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0334g0 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f4663j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C0336h0 f4664k;

    /* renamed from: l, reason: collision with root package name */
    public int f4665l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0334g0(C0336h0 c0336h0, Cj.c cVar) {
        super(cVar);
        this.f4664k = c0336h0;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f4663j = obj;
        this.f4665l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f4664k.f(null, null, this);
    }
}
