package Ke;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes.dex */
public final class o extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f9171j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ q f9172k;

    /* renamed from: l, reason: collision with root package name */
    public int f9173l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(q qVar, Cj.c cVar) {
        super(cVar);
        this.f9172k = qVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f9171j = obj;
        this.f9173l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f9172k.c(null, this);
    }
}
