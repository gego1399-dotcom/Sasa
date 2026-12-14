package T8;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class c extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public int f15679j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f15680k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ f f15681l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(f fVar, Cj.c cVar) {
        super(cVar);
        this.f15681l = fVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f15680k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f15681l.a(null, this);
    }
}
