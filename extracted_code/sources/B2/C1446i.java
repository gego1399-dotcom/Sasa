package b2;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: b2.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1446i extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Em.X f22745j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f22746k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Em.X f22747l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1446i(Em.X x10, Cj.c cVar) {
        super(cVar);
        this.f22747l = x10;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f22746k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f22747l.g(this);
    }
}
