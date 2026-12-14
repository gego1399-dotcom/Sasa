package l7;

import androidx.recyclerview.widget.LinearLayoutManager;
import f7.C3280a;

/* loaded from: classes3.dex */
public final class q extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f51336j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C3280a f51337k;

    /* renamed from: l, reason: collision with root package name */
    public int f51338l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(C3280a c3280a, Cj.c cVar) {
        super(cVar);
        this.f51337k = c3280a;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f51336j = obj;
        this.f51338l |= LinearLayoutManager.INVALID_OFFSET;
        return C3280a.c(this.f51337k, this);
    }
}
