package pi;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: pi.e, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4594e extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Qi.a f54008j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f54009k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C4595f f54010l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4594e(C4595f c4595f, Cj.c cVar) {
        super(cVar);
        this.f54010l = c4595f;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f54009k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f54010l.a(null, this);
    }
}
