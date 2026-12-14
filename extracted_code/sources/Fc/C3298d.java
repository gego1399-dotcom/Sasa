package fc;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.ConnectionCallbacks;
import com.google.android.gms.common.api.internal.OnConnectionFailedListener;
import com.google.android.gms.common.internal.ClientSettings;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: fc.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3298d extends Api.AbstractClientBuilder {
    @Override // com.google.android.gms.common.api.Api.AbstractClientBuilder
    public final Api.Client buildClient(Context context, Looper looper, ClientSettings commonSettings, Object obj, ConnectionCallbacks connectedListener, OnConnectionFailedListener connectionFailedListener) {
        Fb.a apiOptions = (Fb.a) obj;
        Intrinsics.d(context, "context");
        Intrinsics.d(looper, "looper");
        Intrinsics.d(commonSettings, "commonSettings");
        Intrinsics.d(apiOptions, "apiOptions");
        Intrinsics.d(connectedListener, "connectedListener");
        Intrinsics.d(connectionFailedListener, "connectionFailedListener");
        return new g(context, looper, 380, commonSettings, connectedListener, connectionFailedListener);
    }
}
