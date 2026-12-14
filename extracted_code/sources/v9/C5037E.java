package v9;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: v9.E, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5037E extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f56714j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ O9.a f56715k;

    /* renamed from: l, reason: collision with root package name */
    public int f56716l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5037E(O9.a aVar, Cj.c cVar) {
        super(cVar);
        this.f56715k = aVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f56714j = obj;
        this.f56716l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f56715k.b(null, this);
    }
}
