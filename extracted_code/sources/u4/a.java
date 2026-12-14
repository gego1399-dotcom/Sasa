package U4;

import C2.v;
import O4.y;
import android.content.Context;
import android.content.IntentFilter;

/* loaded from: classes.dex */
public final class a extends e {

    /* renamed from: f, reason: collision with root package name */
    public final v f16080f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f16081g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, Y4.b bVar, int i10) {
        super(context, bVar);
        this.f16081g = i10;
        this.f16080f = new v(3, this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        if (r0.equals("android.intent.action.DEVICE_STORAGE_OK") == false) goto L20;
     */
    @Override // U4.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a() {
        /*
            r5 = this;
            int r0 = r5.f16081g
            switch(r0) {
                case 0: goto L8c;
                case 1: goto L45;
                default: goto L5;
            }
        L5:
            r0 = 0
            android.content.IntentFilter r1 = r5.e()
            android.content.Context r2 = r5.f16086b
            android.content.Intent r0 = r2.registerReceiver(r0, r1)
            r1 = 1
            if (r0 == 0) goto L40
            java.lang.String r2 = r0.getAction()
            if (r2 != 0) goto L1a
            goto L40
        L1a:
            java.lang.String r0 = r0.getAction()
            r2 = 0
            if (r0 == 0) goto L3f
            int r3 = r0.hashCode()
            r4 = -1181163412(0xffffffffb998e06c, float:-2.9158907E-4)
            if (r3 == r4) goto L39
            r4 = -730838620(0xffffffffd47049a4, float:-4.12811054E12)
            if (r3 == r4) goto L30
            goto L3f
        L30:
            java.lang.String r3 = "android.intent.action.DEVICE_STORAGE_OK"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L40
            goto L3f
        L39:
            java.lang.String r1 = "android.intent.action.DEVICE_STORAGE_LOW"
            boolean r0 = r0.equals(r1)
        L3f:
            r1 = r2
        L40:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L45:
            android.content.IntentFilter r0 = new android.content.IntentFilter
            java.lang.String r1 = "android.intent.action.BATTERY_CHANGED"
            r0.<init>(r1)
            android.content.Context r1 = r5.f16086b
            r2 = 0
            android.content.Intent r0 = r1.registerReceiver(r2, r0)
            if (r0 != 0) goto L65
            O4.y r0 = O4.y.c()
            java.lang.String r1 = U4.c.a()
            java.lang.String r2 = "getInitialState - null intent received"
            r0.a(r1, r2)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            goto L8b
        L65:
            java.lang.String r1 = "status"
            r2 = -1
            int r1 = r0.getIntExtra(r1, r2)
            java.lang.String r3 = "level"
            int r3 = r0.getIntExtra(r3, r2)
            java.lang.String r4 = "scale"
            int r0 = r0.getIntExtra(r4, r2)
            float r2 = (float) r3
            float r0 = (float) r0
            float r2 = r2 / r0
            r0 = 1
            if (r1 == r0) goto L87
            r1 = 1041865114(0x3e19999a, float:0.15)
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 <= 0) goto L86
            goto L87
        L86:
            r0 = 0
        L87:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L8b:
            return r0
        L8c:
            android.content.IntentFilter r0 = new android.content.IntentFilter
            java.lang.String r1 = "android.intent.action.BATTERY_CHANGED"
            r0.<init>(r1)
            android.content.Context r1 = r5.f16086b
            r2 = 0
            android.content.Intent r0 = r1.registerReceiver(r2, r0)
            if (r0 != 0) goto Lac
            O4.y r0 = O4.y.c()
            java.lang.String r1 = U4.b.a()
            java.lang.String r2 = "getInitialState - null intent received"
            r0.a(r1, r2)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            goto Lc1
        Lac:
            java.lang.String r1 = "status"
            r2 = -1
            int r0 = r0.getIntExtra(r1, r2)
            r1 = 2
            if (r0 == r1) goto Lbc
            r1 = 5
            if (r0 != r1) goto Lba
            goto Lbc
        Lba:
            r0 = 0
            goto Lbd
        Lbc:
            r0 = 1
        Lbd:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        Lc1:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: U4.a.a():java.lang.Object");
    }

    @Override // U4.e
    public final void c() {
        y c2 = y.c();
        int i10 = d.f16084a;
        c2.getClass();
        this.f16086b.registerReceiver(this.f16080f, e());
    }

    @Override // U4.e
    public final void d() {
        y c2 = y.c();
        int i10 = d.f16084a;
        c2.getClass();
        this.f16086b.unregisterReceiver(this.f16080f);
    }

    public final IntentFilter e() {
        switch (this.f16081g) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.CHARGING");
                intentFilter.addAction("android.os.action.DISCHARGING");
                return intentFilter;
            case 1:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.BATTERY_OKAY");
                intentFilter2.addAction("android.intent.action.BATTERY_LOW");
                return intentFilter2;
            default:
                IntentFilter intentFilter3 = new IntentFilter();
                intentFilter3.addAction("android.intent.action.DEVICE_STORAGE_OK");
                intentFilter3.addAction("android.intent.action.DEVICE_STORAGE_LOW");
                return intentFilter3;
        }
    }
}
