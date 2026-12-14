package Ki;

import Fi.C0382g;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.nio.charset.Charset;

/* loaded from: classes4.dex */
public final class g extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public C0382g f9261j;

    /* renamed from: k, reason: collision with root package name */
    public Charset f9262k;

    /* renamed from: l, reason: collision with root package name */
    public Qi.a f9263l;
    public Object m;
    public /* synthetic */ Object n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ i f9264o;

    /* renamed from: p, reason: collision with root package name */
    public int f9265p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar, Cj.c cVar) {
        super(cVar);
        this.f9264o = iVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.f9265p |= LinearLayoutManager.INVALID_OFFSET;
        return this.f9264o.b(null, null, null, null, this);
    }
}
