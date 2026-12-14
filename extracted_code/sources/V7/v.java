package V7;

import androidx.recyclerview.widget.LinearLayoutManager;
import de.C2959j;
import kotlin.Result;

/* loaded from: classes3.dex */
public final class v extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f16885j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C2959j f16886k;

    /* renamed from: l, reason: collision with root package name */
    public int f16887l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(C2959j c2959j, Cj.c cVar) {
        super(cVar);
        this.f16886k = c2959j;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f16885j = obj;
        this.f16887l |= LinearLayoutManager.INVALID_OFFSET;
        Object H4 = this.f16886k.H(this);
        return H4 == Bj.h.getCOROUTINE_SUSPENDED() ? H4 : Result.m65boximpl(H4);
    }
}
