package oi;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: oi.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4525a extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f53537j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C4526b f53538k;

    /* renamed from: l, reason: collision with root package name */
    public int f53539l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4525a(C4526b c4526b, Cj.c cVar) {
        super(cVar);
        this.f53538k = c4526b;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f53537j = obj;
        this.f53539l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f53538k.a(null, this);
    }
}
