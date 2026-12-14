package com.google.android.gms.internal.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.common.api.internal.StatusCallback;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.location.n;
import tc.C4874j;

/* renamed from: com.google.android.gms.internal.location.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2099e implements RemoteCall {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29513a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PendingIntent f29514b;

    public /* synthetic */ C2099e(int i10, PendingIntent pendingIntent) {
        this.f29513a = i10;
        this.f29514b = pendingIntent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public final void accept(Object obj, Object obj2) {
        int i10 = this.f29513a;
        PendingIntent pendingIntent = this.f29514b;
        C4874j c4874j = (C4874j) obj2;
        switch (i10) {
            case 0:
                P p10 = (P) obj;
                Api api = C2098d.m;
                p10.getClass();
                Preconditions.checkNotNull(pendingIntent);
                T t9 = (T) p10.getService();
                Parcel I02 = t9.I0();
                AbstractC2105k.b(I02, pendingIntent);
                t9.L0(6, I02);
                c4874j.b(null);
                break;
            case 1:
                Api api2 = C2098d.m;
                C2097c c2097c = new C2097c(c4874j);
                Preconditions.checkNotNull(c2097c, "ResultHolder not provided.");
                StatusCallback statusCallback = new StatusCallback(c2097c);
                T t10 = (T) ((P) obj).getService();
                Parcel I03 = t10.I0();
                AbstractC2105k.b(I03, pendingIntent);
                AbstractC2105k.c(I03, statusCallback);
                t10.L0(73, I03);
                break;
            case 2:
                Api api3 = C2098d.m;
                C2097c c2097c2 = new C2097c(c4874j);
                Preconditions.checkNotNull(pendingIntent, "PendingIntent must be specified.");
                Preconditions.checkNotNull(c2097c2, "ResultHolder not provided.");
                StatusCallback statusCallback2 = new StatusCallback(c2097c2);
                T t11 = (T) ((P) obj).getService();
                Parcel I04 = t11.I0();
                AbstractC2105k.b(I04, pendingIntent);
                AbstractC2105k.c(I04, statusCallback2);
                t11.L0(69, I04);
                break;
            case 3:
                F f6 = (F) obj;
                Api api4 = C2104j.m;
                f6.getClass();
                boolean i11 = f6.i(n.f30648f);
                PendingIntent pendingIntent2 = this.f29514b;
                if (!i11) {
                    ((T) f6.getService()).N0(new zzei(2, null, null, null, pendingIntent2, new r(null, c4874j), null));
                    break;
                } else {
                    T t12 = (T) f6.getService();
                    zzee c0 = zzee.c0(pendingIntent2);
                    u uVar = new u(null, c4874j);
                    Parcel I05 = t12.I0();
                    AbstractC2105k.b(I05, c0);
                    AbstractC2105k.c(I05, uVar);
                    t12.L0(89, I05);
                    break;
                }
            default:
                Preconditions.checkNotNull(pendingIntent, "PendingIntent can not be null.");
                ((F) obj).h(new zzem(null, pendingIntent, ""), c4874j);
                break;
        }
    }
}
