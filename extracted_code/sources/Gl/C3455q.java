package gl;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: gl.q, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3455q extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Throwable f45650j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f45651k;

    /* renamed from: l, reason: collision with root package name */
    public int f45652l;

    public C3455q(Cj.c cVar) {
        super(cVar);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f45651k = obj;
        this.f45652l |= LinearLayoutManager.INVALID_OFFSET;
        return a0.e(null, null, null, this);
    }
}
