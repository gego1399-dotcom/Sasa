package b2;

import androidx.recyclerview.widget.LinearLayoutManager;
import nl.C4452c;

/* renamed from: b2.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1455s extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public C1432E f22792j;

    /* renamed from: k, reason: collision with root package name */
    public C4452c f22793k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f22794l;
    public final /* synthetic */ C1432E m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1455s(C1432E c1432e, Cj.c cVar) {
        super(cVar);
        this.m = c1432e;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f22794l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return C1432E.d(this.m, this);
    }
}
