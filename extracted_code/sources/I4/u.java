package i4;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
public final class u extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public long f46922j;

    /* renamed from: k, reason: collision with root package name */
    public Function0 f46923k;

    /* renamed from: l, reason: collision with root package name */
    public Ref.ObjectRef f46924l;
    public /* synthetic */ Object m;
    public final /* synthetic */ w n;

    /* renamed from: o, reason: collision with root package name */
    public int f46925o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(w wVar, Cj.c cVar) {
        super(cVar);
        this.n = wVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.f46925o |= LinearLayoutManager.INVALID_OFFSET;
        return this.n.b(0L, null, this);
    }
}
