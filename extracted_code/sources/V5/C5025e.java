package v5;

import Sh.i;
import Sh.j;
import android.content.Context;
import android.content.IntentFilter;

/* renamed from: v5.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5025e implements i {

    /* renamed from: a, reason: collision with root package name */
    public j f56640a;

    /* renamed from: b, reason: collision with root package name */
    public Context f56641b;

    /* renamed from: c, reason: collision with root package name */
    public x5.j f56642c;

    @Override // Sh.i
    public final void onCancel(Object obj) {
        x5.j jVar;
        Context context = this.f56641b;
        if (context == null || (jVar = this.f56642c) == null) {
            return;
        }
        context.unregisterReceiver(jVar);
    }

    @Override // Sh.i
    public final void onListen(Object obj, Sh.g gVar) {
        if (this.f56641b == null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter("android.location.PROVIDERS_CHANGED");
        intentFilter.addAction("android.intent.action.PROVIDER_CHANGED");
        x5.j jVar = new x5.j((Sh.h) gVar);
        this.f56642c = jVar;
        F1.b.j(this.f56641b, jVar, intentFilter, 2);
    }
}
