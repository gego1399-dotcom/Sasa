package T8;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class d extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public int f15682j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f15683k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ f f15684l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar, Cj.c cVar) {
        super(cVar);
        this.f15684l = fVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f15683k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f15684l.b(null, this);
    }
}
