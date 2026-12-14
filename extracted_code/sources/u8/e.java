package U8;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class e extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f16180j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ f f16181k;

    /* renamed from: l, reason: collision with root package name */
    public int f16182l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, Cj.c cVar) {
        super(cVar);
        this.f16181k = fVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f16180j = obj;
        this.f16182l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f16181k.a(null, null, this);
    }
}
