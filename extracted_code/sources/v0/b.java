package v0;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class b extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public fl.c f56552j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f56553k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ c f56554l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, Cj.c cVar2) {
        super(cVar2);
        this.f56554l = cVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f56553k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f56554l.b(this);
    }
}
