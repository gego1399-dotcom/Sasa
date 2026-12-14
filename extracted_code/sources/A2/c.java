package A2;

import C2.K;
import I2.C;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes.dex */
public final class c extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final C f523a;

    /* renamed from: b, reason: collision with root package name */
    public final K f524b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f525c;

    public c(d dVar, K k10, C c2) {
        this.f525c = dVar;
        this.f524b = k10;
        this.f523a = c2;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.f524b.c(new b(0, this));
        }
    }
}
