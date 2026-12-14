package com.google.android.gms.common.internal;

import Ib.InterfaceC0512a;
import Ib.m;
import Ib.t;
import Ib.v;
import android.accounts.Account;
import android.app.PendingIntent;
import android.content.AttributionSource;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.wrappers.AttributionSourceWrapper;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public abstract class BaseGmsClient<T extends IInterface> {
    public static final int CONNECT_STATE_CONNECTED = 4;
    public static final int CONNECT_STATE_DISCONNECTED = 1;
    public static final int CONNECT_STATE_DISCONNECTING = 5;
    public static final String DEFAULT_ACCOUNT = "<<default account>>";

    /* renamed from: F, reason: collision with root package name */
    public static final Feature[] f28979F = new Feature[0];
    public static final String[] GOOGLE_PLUS_REQUIRED_FEATURES = {"service_esmobile", "service_googleme"};
    public static final String KEY_PENDING_INTENT = "pendingIntent";

    /* renamed from: A, reason: collision with root package name */
    public ConnectionResult f28980A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f28981B;

    /* renamed from: C, reason: collision with root package name */
    public volatile zzj f28982C;

    /* renamed from: D, reason: collision with root package name */
    public UserHandle f28983D;

    /* renamed from: E, reason: collision with root package name */
    public final AtomicInteger f28984E;

    /* renamed from: a, reason: collision with root package name */
    public int f28985a;

    /* renamed from: b, reason: collision with root package name */
    public long f28986b;

    /* renamed from: c, reason: collision with root package name */
    public long f28987c;

    /* renamed from: d, reason: collision with root package name */
    public int f28988d;

    /* renamed from: e, reason: collision with root package name */
    public long f28989e;

    /* renamed from: f, reason: collision with root package name */
    public volatile String f28990f;

    /* renamed from: g, reason: collision with root package name */
    public Eh.c f28991g;

    /* renamed from: h, reason: collision with root package name */
    public final Context f28992h;

    /* renamed from: i, reason: collision with root package name */
    public final Looper f28993i;

    /* renamed from: j, reason: collision with root package name */
    public final GmsClientSupervisor f28994j;

    /* renamed from: k, reason: collision with root package name */
    public final GoogleApiAvailabilityLight f28995k;

    /* renamed from: l, reason: collision with root package name */
    public final Handler f28996l;
    public final Object m;
    public final Object n;

    /* renamed from: o, reason: collision with root package name */
    public IGmsServiceBroker f28997o;

    /* renamed from: p, reason: collision with root package name */
    public ConnectionProgressReportCallbacks f28998p;

    /* renamed from: q, reason: collision with root package name */
    public IInterface f28999q;

    /* renamed from: r, reason: collision with root package name */
    public final ArrayList f29000r;

    /* renamed from: s, reason: collision with root package name */
    public h f29001s;

    /* renamed from: t, reason: collision with root package name */
    public int f29002t;
    public final BaseConnectionCallbacks u;

    /* renamed from: v, reason: collision with root package name */
    public final BaseOnConnectionFailedListener f29003v;

    /* renamed from: w, reason: collision with root package name */
    public final int f29004w;

    /* renamed from: x, reason: collision with root package name */
    public final String f29005x;

    /* renamed from: y, reason: collision with root package name */
    public volatile String f29006y;

    /* renamed from: z, reason: collision with root package name */
    public volatile AttributionSourceWrapper f29007z;

    public interface BaseConnectionCallbacks {
        public static final int CAUSE_DEAD_OBJECT_EXCEPTION = 3;
        public static final int CAUSE_SERVICE_DISCONNECTED = 1;

        void onConnected(Bundle bundle);

        void onConnectionSuspended(int i10);
    }

    public interface BaseOnConnectionFailedListener {
        void onConnectionFailed(ConnectionResult connectionResult);
    }

    public interface ConnectionProgressReportCallbacks {
        void onReportServiceBinding(ConnectionResult connectionResult);
    }

    public class LegacyClientCallbackAdapter implements ConnectionProgressReportCallbacks {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ BaseGmsClient f29008a;

        public LegacyClientCallbackAdapter(BaseGmsClient baseGmsClient) {
            java.util.Objects.requireNonNull(baseGmsClient);
            this.f29008a = baseGmsClient;
        }

        @Override // com.google.android.gms.common.internal.BaseGmsClient.ConnectionProgressReportCallbacks
        public final void onReportServiceBinding(ConnectionResult connectionResult) {
            boolean f6 = connectionResult.f();
            BaseGmsClient baseGmsClient = this.f29008a;
            if (f6) {
                baseGmsClient.getRemoteService(null, baseGmsClient.getScopes());
                return;
            }
            BaseOnConnectionFailedListener baseOnConnectionFailedListener = baseGmsClient.f29003v;
            if (baseOnConnectionFailedListener != null) {
                baseOnConnectionFailedListener.onConnectionFailed(connectionResult);
            }
        }
    }

    /* loaded from: classes3.dex */
    public interface SignOutCallbacks {
        void onSignOutComplete();
    }

    public BaseGmsClient(Context context, Handler handler, GmsClientSupervisor gmsClientSupervisor, GoogleApiAvailabilityLight googleApiAvailabilityLight, int i10, BaseConnectionCallbacks baseConnectionCallbacks, BaseOnConnectionFailedListener baseOnConnectionFailedListener) {
        this.f28990f = null;
        this.m = new Object();
        this.n = new Object();
        this.f29000r = new ArrayList();
        this.f29002t = 1;
        this.f28980A = null;
        this.f28981B = false;
        this.f28982C = null;
        this.f28984E = new AtomicInteger(0);
        Preconditions.checkNotNull(context, "Context must not be null");
        this.f28992h = context;
        Preconditions.checkNotNull(handler, "Handler must not be null");
        this.f28996l = handler;
        this.f28993i = handler.getLooper();
        Preconditions.checkNotNull(gmsClientSupervisor, "Supervisor must not be null");
        this.f28994j = gmsClientSupervisor;
        Preconditions.checkNotNull(googleApiAvailabilityLight, "API availability must not be null");
        this.f28995k = googleApiAvailabilityLight;
        this.f29004w = i10;
        this.u = baseConnectionCallbacks;
        this.f29003v = baseOnConnectionFailedListener;
        this.f29005x = null;
    }

    public final String a() {
        String str = this.f29005x;
        return str == null ? this.f28992h.getClass().getName() : str;
    }

    public final /* synthetic */ boolean b(int i10, int i11, IInterface iInterface) {
        synchronized (this.m) {
            try {
                if (this.f29002t != i10) {
                    return false;
                }
                e(i11, iInterface);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final /* synthetic */ void c() {
        int i10;
        int i11;
        synchronized (this.m) {
            i10 = this.f29002t;
        }
        if (i10 == 3) {
            this.f28981B = true;
            i11 = 5;
        } else {
            i11 = 4;
        }
        Handler handler = this.f28996l;
        handler.sendMessage(handler.obtainMessage(i11, this.f28984E.get(), 16));
    }

    public void checkAvailabilityAndConnect() {
        int isGooglePlayServicesAvailable = this.f28995k.isGooglePlayServicesAvailable(this.f28992h, getMinApkVersion());
        if (isGooglePlayServicesAvailable == 0) {
            connect(new LegacyClientCallbackAdapter(this));
        } else {
            e(1, null);
            triggerNotAvailable(new LegacyClientCallbackAdapter(this), isGooglePlayServicesAvailable, null);
        }
    }

    public final void checkConnected() {
        if (!isConnected()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    public void connect(ConnectionProgressReportCallbacks connectionProgressReportCallbacks) {
        Preconditions.checkNotNull(connectionProgressReportCallbacks, "Connection progress callbacks cannot be null.");
        this.f28998p = connectionProgressReportCallbacks;
        e(2, null);
    }

    public abstract T createServiceInterface(IBinder iBinder);

    public final /* synthetic */ boolean d() {
        if (this.f28981B || TextUtils.isEmpty(getServiceDescriptor()) || TextUtils.isEmpty(getLocalStartServiceAction())) {
            return false;
        }
        try {
            Class.forName(getServiceDescriptor());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public void disconnect() {
        this.f28984E.incrementAndGet();
        ArrayList arrayList = this.f29000r;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    m mVar = (m) arrayList.get(i10);
                    synchronized (mVar) {
                        mVar.f7770a = null;
                    }
                }
                arrayList.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        synchronized (this.n) {
            this.f28997o = null;
        }
        e(1, null);
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int i10;
        IInterface iInterface;
        IGmsServiceBroker iGmsServiceBroker;
        long j10;
        synchronized (this.m) {
            i10 = this.f29002t;
            iInterface = this.f28999q;
        }
        synchronized (this.n) {
            iGmsServiceBroker = this.f28997o;
        }
        printWriter.append((CharSequence) str).append("mConnectState=");
        if (i10 == 1) {
            printWriter.print("DISCONNECTED");
        } else if (i10 == 2) {
            printWriter.print("REMOTE_CONNECTING");
        } else if (i10 == 3) {
            printWriter.print("LOCAL_CONNECTING");
        } else if (i10 == 4) {
            printWriter.print("CONNECTED");
        } else if (i10 != 5) {
            printWriter.print(GrsBaseInfo.CountryCodeSource.UNKNOWN);
        } else {
            printWriter.print("DISCONNECTING");
        }
        printWriter.append(" mService=");
        if (iInterface == null) {
            printWriter.append("null");
        } else {
            printWriter.append((CharSequence) getServiceDescriptor()).append("@").append((CharSequence) Integer.toHexString(System.identityHashCode(iInterface.asBinder())));
        }
        printWriter.append(" mServiceBroker=");
        if (iGmsServiceBroker == null) {
            printWriter.println("null");
        } else {
            printWriter.append("IGmsServiceBroker@").println(Integer.toHexString(System.identityHashCode(iGmsServiceBroker.asBinder())));
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
        if (this.f28987c > 0) {
            PrintWriter append = printWriter.append((CharSequence) str).append("lastConnectedTime=");
            long j11 = this.f28987c;
            String format = simpleDateFormat.format(new Date(j11));
            j10 = 0;
            StringBuilder sb2 = new StringBuilder(String.valueOf(j11).length() + 1 + String.valueOf(format).length());
            sb2.append(j11);
            sb2.append(" ");
            sb2.append(format);
            append.println(sb2.toString());
        } else {
            j10 = 0;
        }
        if (this.f28986b > j10) {
            printWriter.append((CharSequence) str).append("lastSuspendedCause=");
            int i11 = this.f28985a;
            if (i11 == 1) {
                printWriter.append("CAUSE_SERVICE_DISCONNECTED");
            } else if (i11 == 2) {
                printWriter.append("CAUSE_NETWORK_LOST");
            } else if (i11 != 3) {
                printWriter.append((CharSequence) String.valueOf(i11));
            } else {
                printWriter.append("CAUSE_DEAD_OBJECT_EXCEPTION");
            }
            PrintWriter append2 = printWriter.append(" lastSuspendedTime=");
            long j12 = this.f28986b;
            String format2 = simpleDateFormat.format(new Date(j12));
            StringBuilder sb3 = new StringBuilder(String.valueOf(j12).length() + 1 + String.valueOf(format2).length());
            sb3.append(j12);
            sb3.append(" ");
            sb3.append(format2);
            append2.println(sb3.toString());
        }
        if (this.f28989e > j10) {
            printWriter.append((CharSequence) str).append("lastFailedStatus=").append((CharSequence) CommonStatusCodes.a(this.f28988d));
            PrintWriter append3 = printWriter.append(" lastFailedTime=");
            long j13 = this.f28989e;
            String format3 = simpleDateFormat.format(new Date(j13));
            StringBuilder sb4 = new StringBuilder(String.valueOf(j13).length() + 1 + String.valueOf(format3).length());
            sb4.append(j13);
            sb4.append(" ");
            sb4.append(format3);
            append3.println(sb4.toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(int i10, IInterface iInterface) {
        ConnectionResult a2;
        Eh.c cVar;
        Preconditions.checkArgument((i10 == 4) == (iInterface != null));
        synchronized (this.m) {
            try {
                this.f29002t = i10;
                this.f28999q = iInterface;
                Bundle bundle = null;
                if (i10 == 1) {
                    h hVar = this.f29001s;
                    if (hVar != null) {
                        if (this.f28983D == null || Build.VERSION.SDK_INT < 33) {
                            GmsClientSupervisor gmsClientSupervisor = this.f28994j;
                            String str = (String) this.f28991g.f4288c;
                            Preconditions.checkNotNull(str);
                            String str2 = (String) this.f28991g.f4289d;
                            a();
                            gmsClientSupervisor.b(new v(str, str2, this.f28991g.f4287b, null), hVar);
                        } else {
                            GmsClientSupervisor gmsClientSupervisor2 = this.f28994j;
                            String str3 = (String) this.f28991g.f4288c;
                            Preconditions.checkNotNull(str3);
                            String str4 = (String) this.f28991g.f4289d;
                            a();
                            boolean z5 = this.f28991g.f4287b;
                            UserHandle userHandle = this.f28983D;
                            gmsClientSupervisor2.getClass();
                            gmsClientSupervisor2.b(new v(str3, str4, z5, userHandle), hVar);
                        }
                        this.f29001s = null;
                    }
                } else if (i10 == 2 || i10 == 3) {
                    h hVar2 = this.f29001s;
                    if (hVar2 != null && (cVar = this.f28991g) != null) {
                        String str5 = (String) cVar.f4288c;
                        String str6 = (String) cVar.f4289d;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 70 + String.valueOf(str6).length());
                        sb2.append("Calling connect() while still connected, missing disconnect() for ");
                        sb2.append(str5);
                        sb2.append(" on ");
                        sb2.append(str6);
                        Log.e("GmsClient", sb2.toString());
                        GmsClientSupervisor gmsClientSupervisor3 = this.f28994j;
                        String str7 = (String) this.f28991g.f4288c;
                        Preconditions.checkNotNull(str7);
                        String str8 = (String) this.f28991g.f4289d;
                        a();
                        boolean z6 = this.f28991g.f4287b;
                        UserHandle userHandle2 = this.f28983D;
                        gmsClientSupervisor3.getClass();
                        gmsClientSupervisor3.b(new v(str7, str8, z6, userHandle2), hVar2);
                        this.f28984E.incrementAndGet();
                    }
                    h hVar3 = new h(this, this.f28984E.get());
                    this.f29001s = hVar3;
                    Eh.c cVar2 = (this.f29002t != 3 || getLocalStartServiceAction() == null) ? new Eh.c(getStartServicePackage(), getStartServiceAction(), getUseDynamicLookup()) : new Eh.c(getContext().getPackageName(), getLocalStartServiceAction(), false);
                    this.f28991g = cVar2;
                    if (cVar2.f4287b && getMinApkVersion() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf((String) this.f28991g.f4288c)));
                    }
                    if (this.f28983D == null || Build.VERSION.SDK_INT < 33) {
                        GmsClientSupervisor gmsClientSupervisor4 = this.f28994j;
                        String str9 = (String) this.f28991g.f4288c;
                        Preconditions.checkNotNull(str9);
                        a2 = gmsClientSupervisor4.a(new v(str9, (String) this.f28991g.f4289d, this.f28991g.f4287b, null), hVar3, a(), getBindServiceExecutor());
                    } else {
                        GmsClientSupervisor gmsClientSupervisor5 = this.f28994j;
                        String str10 = (String) this.f28991g.f4288c;
                        Preconditions.checkNotNull(str10);
                        String str11 = (String) this.f28991g.f4289d;
                        String a10 = a();
                        boolean z10 = this.f28991g.f4287b;
                        UserHandle userHandle3 = this.f28983D;
                        Preconditions.checkNotNull(userHandle3);
                        a2 = gmsClientSupervisor5.a(new v(str10, str11, z10, userHandle3), hVar3, a10, null);
                    }
                    if (!a2.f()) {
                        Eh.c cVar3 = this.f28991g;
                        String str12 = (String) cVar3.f4288c;
                        String str13 = (String) cVar3.f4289d;
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str12).length() + 34 + String.valueOf(str13).length());
                        sb3.append("unable to connect to service: ");
                        sb3.append(str12);
                        sb3.append(" on ");
                        sb3.append(str13);
                        Log.w("GmsClient", sb3.toString());
                        int i11 = a2.f28685b;
                        if (i11 == -1) {
                            i11 = 16;
                        }
                        if (a2.f28686c != null) {
                            bundle = new Bundle();
                            bundle.putParcelable(KEY_PENDING_INTENT, a2.f28686c);
                        }
                        int i12 = this.f28984E.get();
                        j jVar = new j(this, i11, bundle);
                        Handler handler = this.f28996l;
                        handler.sendMessage(handler.obtainMessage(7, i12, -1, jVar));
                    }
                } else if (i10 == 4) {
                    Preconditions.checkNotNull(iInterface);
                    onConnectedLocked(iInterface);
                }
            } finally {
            }
        }
    }

    public boolean enableLocalFallback() {
        return false;
    }

    public Account getAccount() {
        return null;
    }

    public Feature[] getApiFeatures() {
        return f28979F;
    }

    public AttributionSourceWrapper getAttributionSourceWrapper() {
        return this.f29007z;
    }

    public final Feature[] getAvailableFeatures() {
        zzj zzjVar = this.f28982C;
        if (zzjVar == null) {
            return null;
        }
        return zzjVar.f29115b;
    }

    public Executor getBindServiceExecutor() {
        return null;
    }

    public Bundle getConnectionHint() {
        return null;
    }

    public final Context getContext() {
        return this.f28992h;
    }

    public String getEndpointPackageName() {
        Eh.c cVar;
        if (!isConnected() || (cVar = this.f28991g) == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
        return (String) cVar.f4289d;
    }

    public int getGCoreServiceId() {
        return this.f29004w;
    }

    public Bundle getGetServiceRequestExtraArgs() {
        return new Bundle();
    }

    public String getLastDisconnectMessage() {
        return this.f28990f;
    }

    public String getLocalStartServiceAction() {
        return null;
    }

    public final Looper getLooper() {
        return this.f28993i;
    }

    public int getMinApkVersion() {
        return GoogleApiAvailabilityLight.GOOGLE_PLAY_SERVICES_VERSION_CODE;
    }

    public void getRemoteService(InterfaceC0512a interfaceC0512a, Set<Scope> set) {
        String attributionTag;
        Bundle getServiceRequestExtraArgs = getGetServiceRequestExtraArgs();
        if (Build.VERSION.SDK_INT < 31) {
            attributionTag = this.f29006y;
        } else if (this.f29007z == null) {
            attributionTag = this.f29006y;
        } else {
            AttributionSource attributionSource = this.f29007z.getAttributionSource();
            attributionTag = attributionSource == null ? this.f29006y : attributionSource.getAttributionTag() == null ? this.f29006y : attributionSource.getAttributionTag();
        }
        String str = attributionTag;
        int i10 = this.f29004w;
        int i11 = GoogleApiAvailabilityLight.GOOGLE_PLAY_SERVICES_VERSION_CODE;
        Scope[] scopeArr = GetServiceRequest.f29031o;
        Bundle bundle = new Bundle();
        Feature[] featureArr = GetServiceRequest.f29032p;
        GetServiceRequest getServiceRequest = new GetServiceRequest(6, i10, i11, null, null, scopeArr, bundle, null, featureArr, featureArr, true, 0, false, str);
        getServiceRequest.f29036d = this.f28992h.getPackageName();
        getServiceRequest.f29039g = getServiceRequestExtraArgs;
        if (set != null) {
            getServiceRequest.f29038f = (Scope[]) set.toArray(new Scope[0]);
        }
        if (requiresSignIn()) {
            Account account = getAccount();
            if (account == null) {
                account = new Account("<<default account>>", AccountType.GOOGLE);
            }
            getServiceRequest.f29040h = account;
            if (interfaceC0512a != null) {
                getServiceRequest.f29037e = interfaceC0512a.asBinder();
            }
        } else if (requiresAccount()) {
            getServiceRequest.f29040h = getAccount();
        }
        getServiceRequest.f29041i = f28979F;
        getServiceRequest.f29042j = getApiFeatures();
        if (usesClientTelemetry()) {
            getServiceRequest.m = true;
        }
        try {
            synchronized (this.n) {
                try {
                    IGmsServiceBroker iGmsServiceBroker = this.f28997o;
                    if (iGmsServiceBroker != null) {
                        iGmsServiceBroker.getService(new t(this, this.f28984E.get()), getServiceRequest);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } finally {
                }
            }
        } catch (DeadObjectException e10) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e10);
            triggerConnectionSuspended(3);
        } catch (RemoteException e11) {
            e = e11;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            onPostInitHandler(8, null, null, this.f28984E.get());
        } catch (SecurityException e12) {
            throw e12;
        } catch (RuntimeException e13) {
            e = e13;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            onPostInitHandler(8, null, null, this.f28984E.get());
        }
    }

    public Set<Scope> getScopes() {
        return Collections.EMPTY_SET;
    }

    public final T getService() throws DeadObjectException {
        T t9;
        synchronized (this.m) {
            try {
                if (this.f29002t == 5) {
                    throw new DeadObjectException();
                }
                checkConnected();
                IInterface iInterface = this.f28999q;
                Preconditions.checkNotNull(iInterface, "Client is connected but service is null");
                t9 = (T) iInterface;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return t9;
    }

    public IBinder getServiceBrokerBinder() {
        synchronized (this.n) {
            try {
                IGmsServiceBroker iGmsServiceBroker = this.f28997o;
                if (iGmsServiceBroker == null) {
                    return null;
                }
                return iGmsServiceBroker.asBinder();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public abstract String getServiceDescriptor();

    public Intent getSignInIntent() {
        throw new UnsupportedOperationException("Not a sign in API");
    }

    public abstract String getStartServiceAction();

    public String getStartServicePackage() {
        return "com.google.android.gms";
    }

    public ConnectionTelemetryConfiguration getTelemetryConfiguration() {
        zzj zzjVar = this.f28982C;
        if (zzjVar == null) {
            return null;
        }
        return zzjVar.f29117d;
    }

    public boolean getUseDynamicLookup() {
        return getMinApkVersion() >= 211700000;
    }

    public boolean hasConnectionInfo() {
        return this.f28982C != null;
    }

    public boolean isConnected() {
        boolean z5;
        synchronized (this.m) {
            z5 = this.f29002t == 4;
        }
        return z5;
    }

    public boolean isConnecting() {
        boolean z5;
        synchronized (this.m) {
            int i10 = this.f29002t;
            z5 = true;
            if (i10 != 2 && i10 != 3) {
                z5 = false;
            }
        }
        return z5;
    }

    public void onConnectedLocked(T t9) {
        this.f28987c = System.currentTimeMillis();
    }

    public void onConnectionFailed(ConnectionResult connectionResult) {
        this.f28988d = connectionResult.f28685b;
        this.f28989e = System.currentTimeMillis();
    }

    public void onConnectionSuspended(int i10) {
        this.f28985a = i10;
        this.f28986b = System.currentTimeMillis();
    }

    public void onPostInitHandler(int i10, IBinder iBinder, Bundle bundle, int i11) {
        i iVar = new i(this, i10, iBinder, bundle);
        Handler handler = this.f28996l;
        handler.sendMessage(handler.obtainMessage(1, i11, -1, iVar));
    }

    public void onUserSignOut(SignOutCallbacks signOutCallbacks) {
        signOutCallbacks.onSignOutComplete();
    }

    public boolean providesSignIn() {
        return false;
    }

    public boolean requiresAccount() {
        return false;
    }

    public boolean requiresGooglePlayServices() {
        return true;
    }

    public boolean requiresSignIn() {
        return false;
    }

    public void setAttributionSourceWrapper(AttributionSourceWrapper attributionSourceWrapper) {
        this.f29007z = attributionSourceWrapper;
    }

    public void setAttributionTag(String str) {
        this.f29006y = str;
    }

    public void setUserHandle(UserHandle userHandle) {
        if (isConnected()) {
            throw new IllegalStateException("setUserHandle must be called before connect()");
        }
        this.f28983D = userHandle;
    }

    public void triggerConnectionSuspended(int i10) {
        int i11 = this.f28984E.get();
        Handler handler = this.f28996l;
        handler.sendMessage(handler.obtainMessage(6, i11, i10));
    }

    public void triggerNotAvailable(ConnectionProgressReportCallbacks connectionProgressReportCallbacks, int i10, PendingIntent pendingIntent) {
        Preconditions.checkNotNull(connectionProgressReportCallbacks, "Connection progress callbacks cannot be null.");
        this.f28998p = connectionProgressReportCallbacks;
        int i11 = this.f28984E.get();
        Handler handler = this.f28996l;
        handler.sendMessage(handler.obtainMessage(3, i11, i10, pendingIntent));
    }

    public boolean usesClientTelemetry() {
        return false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BaseGmsClient(android.content.Context r10, android.os.Looper r11, int r12, com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks r13, com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener r14, java.lang.String r15) {
        /*
            r9 = this;
            com.google.android.gms.common.internal.GmsClientSupervisor r3 = com.google.android.gms.common.internal.GmsClientSupervisor.getInstance(r10)
            com.google.android.gms.common.GoogleApiAvailabilityLight r4 = com.google.android.gms.common.GoogleApiAvailabilityLight.getInstance()
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r13)
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r14)
            r0 = r9
            r1 = r10
            r2 = r11
            r5 = r12
            r6 = r13
            r7 = r14
            r8 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.BaseGmsClient.<init>(android.content.Context, android.os.Looper, int, com.google.android.gms.common.internal.BaseGmsClient$BaseConnectionCallbacks, com.google.android.gms.common.internal.BaseGmsClient$BaseOnConnectionFailedListener, java.lang.String):void");
    }

    public void disconnect(String str) {
        this.f28990f = str;
        disconnect();
    }

    public BaseGmsClient(Context context, Looper looper, GmsClientSupervisor gmsClientSupervisor, GoogleApiAvailabilityLight googleApiAvailabilityLight, int i10, BaseConnectionCallbacks baseConnectionCallbacks, BaseOnConnectionFailedListener baseOnConnectionFailedListener, String str) {
        this.f28990f = null;
        this.m = new Object();
        this.n = new Object();
        this.f29000r = new ArrayList();
        this.f29002t = 1;
        this.f28980A = null;
        this.f28981B = false;
        this.f28982C = null;
        this.f28984E = new AtomicInteger(0);
        Preconditions.checkNotNull(context, "Context must not be null");
        this.f28992h = context;
        Preconditions.checkNotNull(looper, "Looper must not be null");
        this.f28993i = looper;
        Preconditions.checkNotNull(gmsClientSupervisor, "Supervisor must not be null");
        this.f28994j = gmsClientSupervisor;
        Preconditions.checkNotNull(googleApiAvailabilityLight, "API availability must not be null");
        this.f28995k = googleApiAvailabilityLight;
        this.f28996l = new g(this, looper);
        this.f29004w = i10;
        this.u = baseConnectionCallbacks;
        this.f29003v = baseOnConnectionFailedListener;
        this.f29005x = str;
    }
}
