package l;

import Fi.AbstractC0388m;
import android.content.Context;
import android.content.IntentFilter;
import android.os.PowerManager;
import com.google.firebase.messaging.C2637g;

/* renamed from: l.x, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4117x extends AbstractC0388m {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f51139d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LayoutInflaterFactory2C4082A f51140e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f51141f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4117x(LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A, C2637g c2637g) {
        super(layoutInflaterFactory2C4082A);
        this.f51140e = layoutInflaterFactory2C4082A;
        this.f51141f = c2637g;
    }

    @Override // Fi.AbstractC0388m
    public final IntentFilter d() {
        switch (this.f51139d) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d3  */
    @Override // Fi.AbstractC0388m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int i() {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l.C4117x.i():int");
    }

    @Override // Fi.AbstractC0388m
    public final void p() {
        switch (this.f51139d) {
            case 0:
                this.f51140e.n(true, true);
                break;
            default:
                this.f51140e.n(true, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4117x(LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A, Context context) {
        super(layoutInflaterFactory2C4082A);
        this.f51140e = layoutInflaterFactory2C4082A;
        this.f51141f = (PowerManager) context.getApplicationContext().getSystemService("power");
    }
}
