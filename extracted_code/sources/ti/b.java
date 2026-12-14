package Ti;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes4.dex */
public final class b extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public int f15829j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f15830k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ c f15831l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, Cj.c cVar2) {
        super(cVar2);
        this.f15831l = cVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f15830k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f15831l.c(0, this);
    }
}
