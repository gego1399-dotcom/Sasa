package v9;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: v9.B, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5034B extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f56691j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ O9.a f56692k;

    /* renamed from: l, reason: collision with root package name */
    public int f56693l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5034B(O9.a aVar, Cj.c cVar) {
        super(cVar);
        this.f56692k = aVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f56691j = obj;
        this.f56693l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f56692k.b(null, this);
    }
}
