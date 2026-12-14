package F;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class F extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public r f4512j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f4513k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ I f4514l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(I i10, Cj.c cVar) {
        super(cVar);
        this.f4514l = i10;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f4513k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return I.P0(this.f4514l, null, this);
    }
}
