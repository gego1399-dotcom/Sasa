package a0;

import androidx.recyclerview.widget.LinearLayoutManager;
import nl.C4452c;

/* renamed from: a0.n, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1085n extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public CharSequence f19559j;

    /* renamed from: k, reason: collision with root package name */
    public Object f19560k;

    /* renamed from: l, reason: collision with root package name */
    public C4452c f19561l;
    public long m;
    public /* synthetic */ Object n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1088q f19562o;

    /* renamed from: p, reason: collision with root package name */
    public int f19563p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1085n(C1088q c1088q, Cj.c cVar) {
        super(cVar);
        this.f19562o = c1088q;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.f19563p |= LinearLayoutManager.INVALID_OFFSET;
        return C1088q.a(this.f19562o, null, 0L, null, this);
    }
}
