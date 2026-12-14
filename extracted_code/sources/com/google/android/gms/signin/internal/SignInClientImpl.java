package com.google.android.gms.signin.internal;

import Fb.f;
import ac.AbstractC1141b;
import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.auth.api.signin.internal.Storage;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.api.internal.A;
import com.google.android.gms.common.api.internal.L;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.GmsClient;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.zay;
import pc.e;
import qc.C4655b;

/* loaded from: classes3.dex */
public class SignInClientImpl extends GmsClient<C4655b> implements e {

    /* renamed from: K, reason: collision with root package name */
    public final boolean f30897K;

    /* renamed from: L, reason: collision with root package name */
    public final ClientSettings f30898L;

    /* renamed from: M, reason: collision with root package name */
    public final Bundle f30899M;

    /* renamed from: N, reason: collision with root package name */
    public final Integer f30900N;

    public SignInClientImpl(Context context, Looper looper, ClientSettings clientSettings, Bundle bundle, Fb.e eVar, f fVar) {
        super(context, looper, 44, clientSettings, eVar, fVar);
        this.f30897K = true;
        this.f30898L = clientSettings;
        this.f30899M = bundle;
        this.f30900N = clientSettings.f29019j;
    }

    public static Bundle createBundleFromClientSettings(ClientSettings clientSettings) {
        clientSettings.getClass();
        Integer num = clientSettings.f29019j;
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", clientSettings.getAccount());
        if (num != null) {
            bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
        }
        bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
        bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
        bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
        bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
        bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
        bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return queryLocalInterface instanceof C4655b ? (C4655b) queryLocalInterface : new C4655b(iBinder, "com.google.android.gms.signin.internal.ISignInService", 1);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final Bundle getGetServiceRequestExtraArgs() {
        ClientSettings clientSettings = this.f30898L;
        boolean equals = getContext().getPackageName().equals(clientSettings.getRealClientPackageName());
        Bundle bundle = this.f30899M;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", clientSettings.getRealClientPackageName());
        }
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient, com.google.android.gms.common.api.Api.Client
    public final int getMinApkVersion() {
        return GooglePlayServicesUtilLight.GOOGLE_PLAY_SERVICES_VERSION_CODE;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final String getServiceDescriptor() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final String getStartServiceAction() {
        return "com.google.android.gms.signin.service.START";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h(A a2) {
        Preconditions.checkNotNull(a2, "Expecting a valid ISignInCallbacks");
        try {
            Account accountOrDefault = this.f30898L.getAccountOrDefault();
            zay zayVar = new zay(2, accountOrDefault, ((Integer) Preconditions.checkNotNull(this.f30900N)).intValue(), "<<default account>>".equals(accountOrDefault.name) ? Storage.getInstance(getContext()).getSavedDefaultGoogleSignInAccount() : null);
            C4655b c4655b = (C4655b) getService();
            zai zaiVar = new zai(1, zayVar);
            c4655b.getClass();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken(c4655b.f18701q);
            int i10 = AbstractC1141b.f19905a;
            obtain.writeInt(1);
            zaiVar.writeToParcel(obtain, 0);
            obtain.writeStrongBinder(a2);
            Parcel obtain2 = Parcel.obtain();
            try {
                c4655b.f18700b.transact(12, obtain, obtain2, 0);
                obtain2.readException();
            } finally {
                obtain.recycle();
                obtain2.recycle();
            }
        } catch (RemoteException e10) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                a2.f28755q.post(new L(3, a2, new zak(1, new ConnectionResult(8, null, null), null)));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e10);
            }
        }
    }

    public final void i() {
        connect(new BaseGmsClient.LegacyClientCallbackAdapter(this));
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient, com.google.android.gms.common.api.Api.Client
    public final boolean requiresSignIn() {
        return this.f30897K;
    }
}
