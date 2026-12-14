package Ib;

import ac.AbstractBinderC1140a;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.RootTelemetryConfigManager;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.zzj;

/* loaded from: classes.dex */
public final class t extends AbstractBinderC1140a implements d {

    /* renamed from: b, reason: collision with root package name */
    public BaseGmsClient f7782b;

    /* renamed from: q, reason: collision with root package name */
    public final int f7783q;

    public t(BaseGmsClient baseGmsClient, int i10) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", 1);
        this.f7782b = baseGmsClient;
        this.f7783q = i10;
    }

    @Override // ac.AbstractBinderC1140a
    public final boolean F0(int i10, Parcel parcel, Parcel parcel2) {
        if (i10 == 1) {
            int readInt = parcel.readInt();
            IBinder readStrongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) cc.j.a(parcel, Bundle.CREATOR);
            cc.j.c(parcel);
            Preconditions.checkNotNull(this.f7782b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.f7782b.onPostInitHandler(readInt, readStrongBinder, bundle, this.f7783q);
            this.f7782b = null;
        } else if (i10 == 2) {
            parcel.readInt();
            cc.j.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i10 != 3) {
                return false;
            }
            int readInt2 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            zzj zzjVar = (zzj) cc.j.a(parcel, zzj.CREATOR);
            cc.j.c(parcel);
            BaseGmsClient baseGmsClient = this.f7782b;
            Preconditions.checkNotNull(baseGmsClient, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            Preconditions.checkNotNull(zzjVar);
            baseGmsClient.f28982C = zzjVar;
            if (baseGmsClient.usesClientTelemetry()) {
                ConnectionTelemetryConfiguration connectionTelemetryConfiguration = zzjVar.f29117d;
                RootTelemetryConfigManager rootTelemetryConfigManager = RootTelemetryConfigManager.getInstance();
                RootTelemetryConfiguration rootTelemetryConfiguration = connectionTelemetryConfiguration == null ? null : connectionTelemetryConfiguration.f29023a;
                synchronized (rootTelemetryConfigManager) {
                    if (rootTelemetryConfiguration == null) {
                        rootTelemetryConfiguration = RootTelemetryConfigManager.f29072c;
                    } else {
                        RootTelemetryConfiguration rootTelemetryConfiguration2 = rootTelemetryConfigManager.f29073a;
                        if (rootTelemetryConfiguration2 != null) {
                            if (rootTelemetryConfiguration2.getVersion() < rootTelemetryConfiguration.getVersion()) {
                            }
                        }
                    }
                    rootTelemetryConfigManager.f29073a = rootTelemetryConfiguration;
                }
            }
            Bundle bundle2 = zzjVar.f29114a;
            Preconditions.checkNotNull(this.f7782b, "onPostInitComplete can be called only once per call to getRemoteService");
            this.f7782b.onPostInitHandler(readInt2, readStrongBinder2, bundle2, this.f7783q);
            this.f7782b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
