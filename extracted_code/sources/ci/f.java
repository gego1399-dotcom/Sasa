package Ci;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes4.dex */
public final class f extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f2755j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ io.sentry.internal.debugmeta.b f2756k;

    /* renamed from: l, reason: collision with root package name */
    public int f2757l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(io.sentry.internal.debugmeta.b bVar, Cj.c cVar) {
        super(cVar);
        this.f2756k = bVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f2755j = obj;
        this.f2757l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f2756k.C(null, this);
    }
}
