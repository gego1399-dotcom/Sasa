package dh;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes.dex */
public final class h extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Object f42635j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f42636k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ i f42637l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, Cj.c cVar) {
        super(cVar);
        this.f42637l = iVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f42636k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f42637l.a(this);
    }
}
