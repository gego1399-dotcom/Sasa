package T8;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class e extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public int f15685j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f15686k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ f f15687l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, Cj.c cVar) {
        super(cVar);
        this.f15687l = fVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f15686k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f15687l.c(null, null, this);
    }
}
