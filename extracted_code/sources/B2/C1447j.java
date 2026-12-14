package b2;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.jvm.internal.Ref;

/* renamed from: b2.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1447j extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Object f22749j;

    /* renamed from: k, reason: collision with root package name */
    public Object f22750k;

    /* renamed from: l, reason: collision with root package name */
    public Object f22751l;
    public Ref.ObjectRef m;
    public C1432E n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f22752o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1448k f22753p;

    /* renamed from: q, reason: collision with root package name */
    public int f22754q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1447j(C1448k c1448k, Cj.c cVar) {
        super(cVar);
        this.f22753p = c1448k;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f22752o = obj;
        this.f22754q |= LinearLayoutManager.INVALID_OFFSET;
        return this.f22753p.a(null, this);
    }
}
