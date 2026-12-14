package a0;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: a0.U, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1066U extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public C1067V f19477j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f19478k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C1067V f19479l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1066U(C1067V c1067v, Cj.c cVar) {
        super(cVar);
        this.f19479l = c1067v;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f19478k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f19479l.t(this);
    }
}
