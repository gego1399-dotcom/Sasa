package Of;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes4.dex */
public final class i extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11420a;

    public /* synthetic */ i(int i10) {
        this.f11420a = i10;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean z5;
        boolean z6;
        switch (this.f11420a) {
            case 0:
                j jVar = j.f11421d;
                if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                    z5 = jVar.f11424c;
                    z6 = true;
                } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                    z5 = jVar.f11424c;
                    z6 = false;
                }
                jVar.a(z6, z5);
                jVar.f11423b = z6;
                break;
            default:
                if (intent.getAction() == "android.media.action.HDMI_AUDIO_PLUG") {
                    int intExtra = intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", -1);
                    if (intExtra != 0) {
                        if (intExtra == 1) {
                            com.bumptech.glide.d.f25489c = 2;
                            break;
                        }
                    } else {
                        com.bumptech.glide.d.f25489c = 1;
                        break;
                    }
                }
                break;
        }
    }
}
