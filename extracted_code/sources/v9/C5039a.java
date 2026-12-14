package v9;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: v9.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5039a extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public F9.i f56720j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f56721k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ R9.b f56722l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5039a(R9.b bVar, Cj.c cVar) {
        super(cVar);
        this.f56722l = bVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f56721k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f56722l.c(this);
    }
}
