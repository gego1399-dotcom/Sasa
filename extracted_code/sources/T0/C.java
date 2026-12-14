package T0;

import androidx.recyclerview.widget.LinearLayoutManager;
import y.C5243A;

/* loaded from: classes3.dex */
public final class C extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public C5243A f15184j;

    /* renamed from: k, reason: collision with root package name */
    public fl.c f15185k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f15186l;
    public final /* synthetic */ E m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(E e10, Cj.c cVar) {
        super(cVar);
        this.m = e10;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f15186l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.m(this);
    }
}
