package u8;

import androidx.recyclerview.widget.LinearLayoutManager;
import v8.l;

/* loaded from: classes3.dex */
public final class j extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public l f55419j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f55420k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ v8.e f55421l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(v8.e eVar, Cj.c cVar) {
        super(cVar);
        this.f55421l = eVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f55420k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f55421l.a(this);
    }
}
