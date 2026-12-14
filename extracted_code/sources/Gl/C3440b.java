package gl;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: gl.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3440b extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public fl.w f45590j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f45591k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C3441c f45592l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3440b(C3441c c3441c, Cj.c cVar) {
        super(cVar);
        this.f45592l = c3441c;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f45591k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f45592l.d(null, this);
    }
}
