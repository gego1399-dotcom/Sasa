package i4;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.room.Q;

/* renamed from: i4.A, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3676A extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Q f46840j;

    /* renamed from: k, reason: collision with root package name */
    public C3689h f46841k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f46842l;
    public final /* synthetic */ C3680E m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3676A(C3680E c3680e, Cj.c cVar) {
        super(cVar);
        this.m = c3680e;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f46842l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.e(null, this);
    }
}
