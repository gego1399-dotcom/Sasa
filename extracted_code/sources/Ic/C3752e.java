package ic;

import Fb.f;
import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.text.TextUtils;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.AccountType;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.GmsClient;
import uc.h;

/* renamed from: ic.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3752e extends GmsClient {

    /* renamed from: K, reason: collision with root package name */
    public final Context f47120K;

    /* renamed from: L, reason: collision with root package name */
    public final int f47121L;

    /* renamed from: M, reason: collision with root package name */
    public final String f47122M;

    /* renamed from: N, reason: collision with root package name */
    public final int f47123N;

    /* renamed from: O, reason: collision with root package name */
    public final boolean f47124O;

    public C3752e(Context context, Looper looper, int i10, ClientSettings clientSettings, Fb.e eVar, f fVar) {
        super(context, looper, 4, clientSettings, eVar, fVar);
        this.f47120K = context;
        this.f47121L = i10;
        Account account = clientSettings.getAccount();
        this.f47122M = account != null ? account.name : null;
        this.f47123N = 1;
        this.f47124O = true;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.wallet.internal.IOwService");
        return queryLocalInterface instanceof C3749b ? (C3749b) queryLocalInterface : new C3749b(iBinder, "com.google.android.gms.wallet.internal.IOwService", 5);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final Feature[] getApiFeatures() {
        return h.f55474b;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient, com.google.android.gms.common.api.Api.Client
    public final int getMinApkVersion() {
        return 12600000;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final String getServiceDescriptor() {
        return "com.google.android.gms.wallet.internal.IOwService";
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final String getStartServiceAction() {
        return "com.google.android.gms.wallet.service.BIND";
    }

    public final Bundle h() {
        String packageName = this.f47120K.getPackageName();
        Bundle bundle = new Bundle();
        bundle.putInt("com.google.android.gms.wallet.EXTRA_ENVIRONMENT", this.f47121L);
        bundle.putBoolean("com.google.android.gms.wallet.EXTRA_USING_ANDROID_PAY_BRAND", this.f47124O);
        bundle.putString("androidPackageName", packageName);
        String str = this.f47122M;
        if (!TextUtils.isEmpty(str)) {
            bundle.putParcelable("com.google.android.gms.wallet.EXTRA_BUYER_ACCOUNT", new Account(str, AccountType.GOOGLE));
        }
        bundle.putInt("com.google.android.gms.wallet.EXTRA_THEME", this.f47123N);
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient, com.google.android.gms.common.api.Api.Client
    public final boolean requiresAccount() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final boolean usesClientTelemetry() {
        return true;
    }
}
