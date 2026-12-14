package pc;

import Fb.f;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.signin.internal.SignInClientImpl;

/* loaded from: classes3.dex */
public final class b extends Api.AbstractClientBuilder {
    @Override // com.google.android.gms.common.api.Api.AbstractClientBuilder
    public final /* bridge */ /* synthetic */ Api.Client buildClient(Context context, Looper looper, ClientSettings clientSettings, Object obj, Fb.e eVar, f fVar) {
        return new SignInClientImpl(context, looper, clientSettings, SignInClientImpl.createBundleFromClientSettings(clientSettings), eVar, fVar);
    }
}
