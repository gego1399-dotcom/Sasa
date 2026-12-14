package Kb;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.ClientSettings;

/* loaded from: classes3.dex */
public final class b extends Api.AbstractClientBuilder {
    @Override // com.google.android.gms.common.api.Api.AbstractClientBuilder
    public final Api.Client buildClient(Context context, Looper looper, ClientSettings clientSettings, Object obj, Fb.e eVar, Fb.f fVar) {
        return new c(context, looper, 39, clientSettings, eVar, fVar);
    }
}
