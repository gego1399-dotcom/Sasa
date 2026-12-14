package xi;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: xi.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5212c extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public String f57565j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f57566k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C5213d f57567l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5212c(C5213d c5213d, Cj.c cVar) {
        super(cVar);
        this.f57567l = c5213d;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f57566k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f57567l.e(null, this);
    }
}
