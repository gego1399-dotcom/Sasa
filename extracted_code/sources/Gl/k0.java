package gl;

import androidx.recyclerview.widget.LinearLayoutManager;
import dl.InterfaceC3061p0;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class k0 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public l0 f45622j;

    /* renamed from: k, reason: collision with root package name */
    public InterfaceC3448j f45623k;

    /* renamed from: l, reason: collision with root package name */
    public m0 f45624l;
    public InterfaceC3061p0 m;
    public Object n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f45625o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ l0 f45626p;

    /* renamed from: q, reason: collision with root package name */
    public int f45627q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(l0 l0Var, Continuation continuation) {
        super(continuation);
        this.f45626p = l0Var;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f45625o = obj;
        this.f45627q |= LinearLayoutManager.INVALID_OFFSET;
        return this.f45626p.collect(null, this);
    }
}
