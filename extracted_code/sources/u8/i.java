package u8;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class i extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public fl.c f55416j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f55417k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ v8.e f55418l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(v8.e eVar, Cj.c cVar) {
        super(cVar);
        this.f55418l = eVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f55417k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return v8.e.b(this.f55418l, this);
    }
}
