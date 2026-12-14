package Ke;

import androidx.recyclerview.widget.LinearLayoutManager;
import nl.InterfaceC4450a;

/* loaded from: classes.dex */
public final class b extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Object f9136j;

    /* renamed from: k, reason: collision with root package name */
    public InterfaceC4450a f9137k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f9138l;
    public final /* synthetic */ d m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, Cj.c cVar) {
        super(cVar);
        this.m = dVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f9138l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.d(this);
    }
}
