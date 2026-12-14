package M0;

import androidx.recyclerview.widget.LinearLayoutManager;
import dl.E0;

/* loaded from: classes3.dex */
public final class K extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public E0 f9949j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f9950k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ N f9951l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(N n, Cj.c cVar) {
        super(cVar);
        this.f9951l = n;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f9950k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f9951l.f(0L, null, this);
    }
}
