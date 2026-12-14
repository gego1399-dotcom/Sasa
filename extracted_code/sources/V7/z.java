package V7;

import androidx.recyclerview.widget.LinearLayoutManager;
import de.C2959j;

/* loaded from: classes3.dex */
public final class z extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f16897j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C2959j f16898k;

    /* renamed from: l, reason: collision with root package name */
    public int f16899l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(C2959j c2959j, Cj.c cVar) {
        super(cVar);
        this.f16898k = c2959j;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f16897j = obj;
        this.f16899l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f16898k.J(null, this);
    }
}
