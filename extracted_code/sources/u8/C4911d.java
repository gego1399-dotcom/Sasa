package u8;

import androidx.recyclerview.widget.LinearLayoutManager;
import dc.C2912h0;

/* renamed from: u8.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4911d extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f55405j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C2912h0 f55406k;

    /* renamed from: l, reason: collision with root package name */
    public int f55407l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4911d(C2912h0 c2912h0, Cj.c cVar) {
        super(cVar);
        this.f55406k = c2912h0;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f55405j = obj;
        this.f55407l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f55406k.u(null, this);
    }
}
