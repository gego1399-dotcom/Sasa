package com.incognia.internal;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class mID {

    /* renamed from: f9, reason: collision with root package name */
    public static final String f37684f9 = (String) wGk.f38467Rk.getValue();

    /* renamed from: W, reason: collision with root package name */
    public final S0A f37685W;

    /* renamed from: b, reason: collision with root package name */
    public final Context f37686b;

    public mID(Context context, S0A s0a) {
        this.f37686b = context;
        this.f37685W = s0a;
    }

    public final Mh b() {
        int i10;
        int i11;
        int i12;
        double d7;
        int i13;
        Integer num;
        int intExtra;
        boolean z5 = true;
        Intent b7 = !((JSONObject) this.f37685W.f36368b.get()).optBoolean(f37684f9, true) ? null : wD.b(this.f37686b, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"), null);
        if (b7 == null) {
            return null;
        }
        boolean booleanExtra = b7.getBooleanExtra("present", false);
        int intExtra2 = b7.getIntExtra("status", -1);
        if (intExtra2 != 2 && intExtra2 != 5) {
            z5 = false;
        }
        int intExtra3 = b7.getIntExtra("plugged", 0);
        int intExtra4 = b7.getIntExtra("health", 0);
        int intExtra5 = b7.getIntExtra("level", -1);
        int intExtra6 = b7.getIntExtra("scale", -1);
        double intExtra7 = b7.getIntExtra("temperature", 0) / 10.0d;
        int intExtra8 = b7.getIntExtra("voltage", 0);
        String stringExtra = b7.getStringExtra("technology");
        if (!CnH.b(CnH.f35271b, 34, 0, 2) || (intExtra = b7.getIntExtra("android.os.extra.CYCLE_COUNT", -1)) == -1) {
            i10 = intExtra4;
            i11 = intExtra5;
            i12 = intExtra6;
            d7 = intExtra7;
            i13 = intExtra8;
            num = null;
        } else {
            i10 = intExtra4;
            i11 = intExtra5;
            i12 = intExtra6;
            d7 = intExtra7;
            i13 = intExtra8;
            num = Integer.valueOf(intExtra);
        }
        return new Mh(booleanExtra, z5, intExtra3, i10, i11, i12, d7, i13, stringExtra, num);
    }
}
