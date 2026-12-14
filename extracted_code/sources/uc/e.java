package uc;

import B.Z0;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.ClientSettings;
import ic.C3752e;

/* loaded from: classes3.dex */
public final class e extends Api.AbstractClientBuilder {
    @Override // com.google.android.gms.common.api.Api.AbstractClientBuilder
    public final /* synthetic */ Api.Client buildClient(Context context, Looper looper, ClientSettings clientSettings, Object obj, Fb.e eVar, Fb.f fVar) {
        C4920c c4920c = (C4920c) obj;
        if (c4920c == null) {
            c4920c = new C4920c(new Z0(5));
        }
        return new C3752e(context, looper, c4920c.f55461a, clientSettings, eVar, fVar);
    }
}
