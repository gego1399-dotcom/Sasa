package d2;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: d2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2846b extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public C2847c f41728j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f41729k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C2847c f41730l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2846b(C2847c c2847c, Cj.c cVar) {
        super(cVar);
        this.f41730l = c2847c;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f41729k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f41730l.a(null, this);
    }
}
