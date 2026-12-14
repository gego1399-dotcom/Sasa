package com.incognia.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.incognia.internal.G2;

/* loaded from: classes.dex */
public final class G2 extends BroadcastReceiver {

    /* renamed from: W, reason: collision with root package name */
    public final Svj f35533W;

    /* renamed from: b, reason: collision with root package name */
    public final pl2 f35534b;

    public G2(pl2 pl2Var, Svj svj) {
        this.f35534b = pl2Var;
        this.f35533W = svj;
    }

    public static final void W(G2 g22) {
        g22.f35533W.invoke();
    }

    public static final void b(G2 g22) {
        g22.f35533W.invoke();
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent != null ? intent.getAction() : null;
        if (action != null) {
            int hashCode = action.hashCode();
            if (hashCode != -1875733435) {
                if (hashCode == 1878357501 && action.equals("android.net.wifi.SCAN_RESULTS")) {
                    final int i10 = 0;
                    this.f35534b.b(new d7p(this) { // from class: dg.g

                        /* renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ G2 f42567b;

                        {
                            this.f42567b = this;
                        }

                        @Override // com.incognia.internal.d7p
                        public final void run() {
                            switch (i10) {
                                case 0:
                                    G2.b(this.f42567b);
                                    break;
                                default:
                                    G2.W(this.f42567b);
                                    break;
                            }
                        }
                    });
                    return;
                }
                return;
            }
            if (action.equals("android.net.wifi.WIFI_STATE_CHANGED")) {
                if ((intent != null ? intent.getIntExtra("wifi_state", 0) : 0) == 1) {
                    final int i11 = 1;
                    this.f35534b.b(new d7p(this) { // from class: dg.g

                        /* renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ G2 f42567b;

                        {
                            this.f42567b = this;
                        }

                        @Override // com.incognia.internal.d7p
                        public final void run() {
                            switch (i11) {
                                case 0:
                                    G2.b(this.f42567b);
                                    break;
                                default:
                                    G2.W(this.f42567b);
                                    break;
                            }
                        }
                    });
                }
            }
        }
    }
}
