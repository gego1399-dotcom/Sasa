package com.incognia.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.incognia.internal.Xqt;

/* loaded from: classes.dex */
public final class Xqt extends BroadcastReceiver {

    /* renamed from: W, reason: collision with root package name */
    public final GQ f36751W;

    /* renamed from: b, reason: collision with root package name */
    public final pl2 f36752b;

    public Xqt(pl2 pl2Var, GQ gq) {
        this.f36752b = pl2Var;
        this.f36751W = gq;
    }

    public static final void b(Xqt xqt, boolean z5) {
        xqt.f36751W.invoke(Boolean.valueOf(!z5));
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent != null ? intent.getAction() : null;
        if (action != null && action.hashCode() == -1172645946 && action.equals("android.net.conn.CONNECTIVITY_CHANGE")) {
            final boolean booleanExtra = intent != null ? intent.getBooleanExtra("noConnectivity", false) : false;
            this.f36752b.b(new d7p() { // from class: dg.B
                @Override // com.incognia.internal.d7p
                public final void run() {
                    Xqt.b(Xqt.this, booleanExtra);
                }
            });
        }
    }
}
