package Li;

import androidx.recyclerview.widget.LinearLayoutManager;
import io.ktor.utils.io.G;
import java.nio.charset.Charset;

/* loaded from: classes4.dex */
public final class h extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Object f9873j;

    /* renamed from: k, reason: collision with root package name */
    public Object f9874k;

    /* renamed from: l, reason: collision with root package name */
    public Charset f9875l;
    public G m;
    public a n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f9876o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ i f9877p;

    /* renamed from: q, reason: collision with root package name */
    public int f9878q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, Cj.c cVar) {
        super(cVar);
        this.f9877p = iVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f9876o = obj;
        this.f9878q |= LinearLayoutManager.INVALID_OFFSET;
        return i.a(this.f9877p, null, null, null, null, this);
    }
}
