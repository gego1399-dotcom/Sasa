package b2;

import androidx.recyclerview.widget.LinearLayoutManager;
import nl.C4452c;

/* loaded from: classes.dex */
public final class h0 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public C4452c f22742j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f22743k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f22744l;
    public final /* synthetic */ j0 m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(j0 j0Var, Cj.c cVar) {
        super(cVar);
        this.m = j0Var;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f22744l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.e(null, this);
    }
}
