package b2;

import androidx.recyclerview.widget.LinearLayoutManager;
import nl.InterfaceC4450a;

/* loaded from: classes.dex */
public final class c0 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Em.X f22721j;

    /* renamed from: k, reason: collision with root package name */
    public InterfaceC4450a f22722k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f22723l;
    public final /* synthetic */ Em.X m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(Em.X x10, Cj.c cVar) {
        super(cVar);
        this.m = x10;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f22723l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.o(this);
    }
}
