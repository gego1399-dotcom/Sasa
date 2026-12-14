package i4;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class t extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f46919j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ w f46920k;

    /* renamed from: l, reason: collision with root package name */
    public int f46921l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(w wVar, Cj.c cVar) {
        super(cVar);
        this.f46920k = wVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f46919j = obj;
        this.f46921l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f46920k.a(this);
    }
}
