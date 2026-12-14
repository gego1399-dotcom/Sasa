package K;

import D.f0;
import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class r extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public f0 f8743j;

    /* renamed from: k, reason: collision with root package name */
    public Cj.i f8744k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f8745l;
    public final /* synthetic */ s m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s sVar, Cj.c cVar) {
        super(cVar);
        this.m = sVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f8745l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.a(null, null, this);
    }
}
