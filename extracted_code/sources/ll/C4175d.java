package ll;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: ll.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4175d extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public C4176e f51545j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f51546k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C4176e f51547l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4175d(C4176e c4176e, Cj.c cVar) {
        super(cVar);
        this.f51547l = c4176e;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f51546k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f51547l.d(this);
    }
}
