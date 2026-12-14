package Yb;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.util.Base64;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.GmsClient;
import rk.C4745q;
import zb.C5413c;

/* loaded from: classes3.dex */
public final class j extends GmsClient {

    /* renamed from: K, reason: collision with root package name */
    public final C5413c f18710K;

    public j(Context context, Looper looper, ClientSettings clientSettings, C5413c c5413c, Fb.e eVar, Fb.f fVar) {
        super(context, looper, 68, clientSettings, eVar, fVar);
        c5413c = c5413c == null ? C5413c.f59140c : c5413c;
        C4745q c4745q = new C4745q(7);
        c4745q.f54677c = Boolean.FALSE;
        C5413c c5413c2 = C5413c.f59140c;
        c5413c.getClass();
        c4745q.f54677c = Boolean.valueOf(c5413c.f59141a);
        c4745q.f54676b = c5413c.f59142b;
        byte[] bArr = new byte[16];
        g.f18707a.nextBytes(bArr);
        c4745q.f54676b = Base64.encodeToString(bArr, 11);
        this.f18710K = new C5413c(c4745q);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return queryLocalInterface instanceof k ? (k) queryLocalInterface : new k(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", 0);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final Bundle getGetServiceRequestExtraArgs() {
        C5413c c5413c = this.f18710K;
        c5413c.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", c5413c.f59141a);
        bundle.putString("log_session_id", c5413c.f59142b);
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient, com.google.android.gms.common.api.Api.Client
    public final int getMinApkVersion() {
        return 12800000;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final String getServiceDescriptor() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final String getStartServiceAction() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }
}
