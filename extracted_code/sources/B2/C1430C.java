package b2;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: b2.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1430C extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public kotlin.jvm.internal.u f22635j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f22636k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C1432E f22637l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1430C(C1432E c1432e, Cj.c cVar) {
        super(cVar);
        this.f22637l = c1432e;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f22636k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f22637l.j(null, false, this);
    }
}
