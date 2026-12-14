package androidx.room;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes.dex */
public final class T extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Object f22391j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f22392k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ d0 f22393l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(d0 d0Var, Cj.c cVar) {
        super(cVar);
        this.f22393l = d0Var;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f22392k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return d0.a(this.f22393l, null, this);
    }
}
