package gi;

import androidx.recyclerview.widget.LinearLayoutManager;
import f2.C3255e;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes4.dex */
public final class s extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Set f45434j;

    /* renamed from: k, reason: collision with root package name */
    public Map f45435k;

    /* renamed from: l, reason: collision with root package name */
    public Iterator f45436l;
    public C3255e m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f45437o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C3380C f45438p;

    /* renamed from: q, reason: collision with root package name */
    public int f45439q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(C3380C c3380c, Cj.c cVar) {
        super(cVar);
        this.f45438p = c3380c;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f45437o = obj;
        this.f45439q |= LinearLayoutManager.INVALID_OFFSET;
        return C3380C.e(this.f45438p, null, this);
    }
}
