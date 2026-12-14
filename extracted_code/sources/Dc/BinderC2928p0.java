package dc;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Date;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;

/* renamed from: dc.p0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class BinderC2928p0 extends X {

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f42203b;

    /* renamed from: q, reason: collision with root package name */
    public final ExecutorService f42204q;

    /* renamed from: r, reason: collision with root package name */
    public final A8.a f42205r;

    /* renamed from: s, reason: collision with root package name */
    public final sc.n f42206s;

    /* renamed from: t, reason: collision with root package name */
    public final Context f42207t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC2928p0(Context context, sc.n nVar, sc.h hVar) {
        super("com.google.android.gms.tagmanager.internal.ITagManagerService");
        A8.a aVar = new A8.a(context, nVar, hVar);
        ExecutorService R5 = AbstractC2931r0.R(context);
        this.f42203b = new HashMap(1);
        Preconditions.checkNotNull(nVar);
        this.f42206s = nVar;
        this.f42205r = aVar;
        this.f42204q = R5;
        this.f42207t = context;
    }

    public final void F0(String str, String str2, String str3) {
        f0(str, str2, str3, null);
    }

    @Override // dc.W
    public final void X() {
        this.f42203b.clear();
    }

    @Override // dc.W
    public final void f0(String str, String str2, String str3, U u) {
        this.f42204q.execute(new RunnableC2930q0(this, str, str2, str3, u, 0));
    }

    @Override // dc.W
    public final void o() {
        this.f42204q.execute(new Dc.f(28, this));
    }

    @Override // dc.W
    public final void z0(String str, Bundle bundle, String str2, long j10, boolean z5) {
        this.f42204q.execute(new RunnableC2926o0(1, this, new C2894M(str, bundle, str2, new Date(j10), z5, this.f42206s)));
    }
}
