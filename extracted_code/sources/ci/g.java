package Ci;

import androidx.recyclerview.widget.LinearLayoutManager;
import dl.G;

/* loaded from: classes4.dex */
public final class g extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public G f2758j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f2759k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ io.sentry.internal.debugmeta.b f2760l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(io.sentry.internal.debugmeta.b bVar, Cj.c cVar) {
        super(cVar);
        this.f2760l = bVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f2759k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f2760l.F(this);
    }
}
