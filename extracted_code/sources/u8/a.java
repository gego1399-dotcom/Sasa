package U8;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class a extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f16167j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ b f16168k;

    /* renamed from: l, reason: collision with root package name */
    public int f16169l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, Cj.c cVar) {
        super(cVar);
        this.f16168k = bVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f16167j = obj;
        this.f16169l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f16168k.a(0, null, this);
    }
}
