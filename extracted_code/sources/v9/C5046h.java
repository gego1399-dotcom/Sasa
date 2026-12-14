package v9;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Result;

/* renamed from: v9.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5046h extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public String f56736j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f56737k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ O9.d f56738l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5046h(O9.d dVar, Cj.c cVar) {
        super(cVar);
        this.f56738l = dVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f56737k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        Object a2 = this.f56738l.a(null, this);
        return a2 == Bj.h.getCOROUTINE_SUSPENDED() ? a2 : Result.m65boximpl(a2);
    }
}
