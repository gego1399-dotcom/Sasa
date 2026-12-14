package V7;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.firebase.messaging.C2637g;
import kotlin.Result;

/* loaded from: classes3.dex */
public final class t extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f16879j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C2637g f16880k;

    /* renamed from: l, reason: collision with root package name */
    public int f16881l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(C2637g c2637g, Cj.c cVar) {
        super(cVar);
        this.f16880k = c2637g;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f16879j = obj;
        this.f16881l |= LinearLayoutManager.INVALID_OFFSET;
        Object f6 = this.f16880k.f(this);
        return f6 == Bj.h.getCOROUTINE_SUSPENDED() ? f6 : Result.m65boximpl(f6);
    }
}
