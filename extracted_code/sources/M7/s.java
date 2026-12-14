package m7;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Result;
import y7.C5324a;

/* loaded from: classes3.dex */
public final class s extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f51695j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C5324a f51696k;

    /* renamed from: l, reason: collision with root package name */
    public int f51697l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(C5324a c5324a, Cj.c cVar) {
        super(cVar);
        this.f51696k = c5324a;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f51695j = obj;
        this.f51697l |= LinearLayoutManager.INVALID_OFFSET;
        Object d7 = this.f51696k.d(null, this);
        return d7 == Bj.h.getCOROUTINE_SUSPENDED() ? d7 : Result.m65boximpl(d7);
    }
}
