package hl;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class h extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public i f46448j;

    /* renamed from: k, reason: collision with root package name */
    public Object f46449k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f46450l;
    public final /* synthetic */ i m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, Continuation continuation) {
        super(continuation);
        this.m = iVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f46450l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.emit(null, this);
    }
}
