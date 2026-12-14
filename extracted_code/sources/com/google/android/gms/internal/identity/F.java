package com.google.android.gms.internal.identity;

import android.content.Context;
import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.internal.ConnectionCallbacks;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.OnConnectionFailedListener;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.GmsClient;
import com.google.android.gms.location.LastLocationRequest;
import com.google.android.gms.location.n;
import tc.C4874j;
import y.U;

/* loaded from: classes.dex */
public final class F extends GmsClient {

    /* renamed from: K, reason: collision with root package name */
    public final U f29491K;

    /* renamed from: L, reason: collision with root package name */
    public final U f29492L;

    /* renamed from: M, reason: collision with root package name */
    public final U f29493M;

    public F(Context context, Looper looper, ClientSettings clientSettings, ConnectionCallbacks connectionCallbacks, OnConnectionFailedListener onConnectionFailedListener) {
        super(context, looper, 23, clientSettings, connectionCallbacks, onConnectionFailedListener);
        this.f29491K = new U(0);
        this.f29492L = new U(0);
        this.f29493M = new U(0);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return queryLocalInterface instanceof T ? (T) queryLocalInterface : new T(iBinder);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final Feature[] getApiFeatures() {
        return n.f30650h;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient, com.google.android.gms.common.api.Api.Client
    public final int getMinApkVersion() {
        return 11717000;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final String getServiceDescriptor() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final String getStartServiceAction() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h(zzem zzemVar, C4874j c4874j) {
        if (i(n.f30649g)) {
            T t9 = (T) getService();
            u uVar = new u(null, c4874j);
            Parcel I02 = t9.I0();
            AbstractC2105k.b(I02, zzemVar);
            AbstractC2105k.c(I02, uVar);
            t9.L0(98, I02);
            return;
        }
        T t10 = (T) getService();
        BinderC2112s binderC2112s = new BinderC2112s(1, c4874j);
        Parcel I03 = t10.I0();
        AbstractC2105k.b(I03, zzemVar);
        AbstractC2105k.c(I03, binderC2112s);
        t10.L0(74, I03);
    }

    public final boolean i(Feature feature) {
        Feature feature2;
        Feature[] availableFeatures = getAvailableFeatures();
        if (availableFeatures != null) {
            int i10 = 0;
            while (true) {
                if (i10 >= availableFeatures.length) {
                    feature2 = null;
                    break;
                }
                feature2 = availableFeatures[i10];
                if (feature.getName().equals(feature2.getName())) {
                    break;
                }
                i10++;
            }
            if (feature2 != null && feature2.getVersion() >= feature.getVersion()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(LastLocationRequest lastLocationRequest, C4874j c4874j) {
        if (i(n.f30648f)) {
            T t9 = (T) getService();
            zzee x02 = zzee.x0(new BinderC2112s(2, c4874j));
            Parcel I02 = t9.I0();
            AbstractC2105k.b(I02, lastLocationRequest);
            AbstractC2105k.b(I02, x02);
            t9.L0(90, I02);
            return;
        }
        if (!i(n.f30645c)) {
            T t10 = (T) getService();
            Parcel K02 = t10.K0(7, t10.I0());
            Location location = (Location) AbstractC2105k.a(K02, Location.CREATOR);
            K02.recycle();
            c4874j.b(location);
            return;
        }
        T t11 = (T) getService();
        BinderC2112s binderC2112s = new BinderC2112s(2, c4874j);
        Parcel I03 = t11.I0();
        AbstractC2105k.b(I03, lastLocationRequest);
        AbstractC2105k.c(I03, binderC2112s);
        t11.L0(82, I03);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x003d A[Catch: all -> 0x002c, TryCatch #0 {all -> 0x002c, blocks: (B:4:0x0018, B:8:0x0026, B:10:0x003d, B:11:0x0077, B:15:0x0056, B:16:0x002e), top: B:3:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0056 A[Catch: all -> 0x002c, TryCatch #0 {all -> 0x002c, blocks: (B:4:0x0018, B:8:0x0026, B:10:0x003d, B:11:0x0077, B:15:0x0056, B:16:0x002e), top: B:3:0x0018 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k(com.google.android.gms.internal.identity.x r17, com.google.android.gms.location.LocationRequest r18, tc.C4874j r19) {
        /*
            r16 = this;
            r1 = r16
            r0 = r19
            com.google.android.gms.common.api.internal.ListenerHolder r2 = r17.b()
            com.google.android.gms.common.api.internal.ListenerHolder$ListenerKey r3 = r2.getListenerKey()
            java.util.Objects.requireNonNull(r3)
            com.google.android.gms.common.Feature r4 = com.google.android.gms.location.n.f30648f
            boolean r4 = r1.i(r4)
            y.U r5 = r1.f29492L
            monitor-enter(r5)
            y.U r6 = r1.f29492L     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r6 = r6.get(r3)     // Catch: java.lang.Throwable -> L2c
            com.google.android.gms.internal.location.B r6 = (com.google.android.gms.internal.identity.B) r6     // Catch: java.lang.Throwable -> L2c
            r7 = 0
            if (r6 == 0) goto L2e
            if (r4 == 0) goto L26
            goto L2e
        L26:
            r6.I0(r2)     // Catch: java.lang.Throwable -> L2c
            r12 = r6
            r6 = r7
            goto L3b
        L2c:
            r0 = move-exception
            goto L79
        L2e:
            com.google.android.gms.internal.location.B r2 = new com.google.android.gms.internal.location.B     // Catch: java.lang.Throwable -> L2c
            r8 = r17
            r2.<init>(r8)     // Catch: java.lang.Throwable -> L2c
            y.U r8 = r1.f29492L     // Catch: java.lang.Throwable -> L2c
            r8.put(r3, r2)     // Catch: java.lang.Throwable -> L2c
            r12 = r2
        L3b:
            if (r4 == 0) goto L56
            android.os.IInterface r2 = r1.getService()     // Catch: java.lang.Throwable -> L2c
            com.google.android.gms.internal.location.T r2 = (com.google.android.gms.internal.identity.T) r2     // Catch: java.lang.Throwable -> L2c
            java.lang.String r3 = r3.toIdString()     // Catch: java.lang.Throwable -> L2c
            com.google.android.gms.internal.location.zzee r3 = com.google.android.gms.internal.identity.zzee.R(r6, r12, r3)     // Catch: java.lang.Throwable -> L2c
            com.google.android.gms.internal.location.u r4 = new com.google.android.gms.internal.location.u     // Catch: java.lang.Throwable -> L2c
            r4.<init>(r7, r0)     // Catch: java.lang.Throwable -> L2c
            r6 = r18
            r2.O0(r3, r6, r4)     // Catch: java.lang.Throwable -> L2c
            goto L77
        L56:
            r6 = r18
            android.os.IInterface r2 = r1.getService()     // Catch: java.lang.Throwable -> L2c
            com.google.android.gms.internal.location.T r2 = (com.google.android.gms.internal.identity.T) r2     // Catch: java.lang.Throwable -> L2c
            com.google.android.gms.internal.location.zzeg r10 = com.google.android.gms.internal.identity.zzeg.f(r6)     // Catch: java.lang.Throwable -> L2c
            com.google.android.gms.internal.location.r r14 = new com.google.android.gms.internal.location.r     // Catch: java.lang.Throwable -> L2c
            r4 = 0
            r14.<init>(r0, r12, r4)     // Catch: java.lang.Throwable -> L2c
            java.lang.String r15 = r3.toIdString()     // Catch: java.lang.Throwable -> L2c
            com.google.android.gms.internal.location.zzei r8 = new com.google.android.gms.internal.location.zzei     // Catch: java.lang.Throwable -> L2c
            r11 = 0
            r13 = 0
            r9 = 1
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> L2c
            r2.N0(r8)     // Catch: java.lang.Throwable -> L2c
        L77:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L2c
            return
        L79:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L2c
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.identity.F.k(com.google.android.gms.internal.location.x, com.google.android.gms.location.LocationRequest, tc.j):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l(ListenerHolder.ListenerKey listenerKey, boolean z5, C4874j c4874j) {
        synchronized (this.f29492L) {
            try {
                B b7 = (B) this.f29492L.remove(listenerKey);
                if (b7 == null) {
                    c4874j.b(Boolean.FALSE);
                    return;
                }
                b7.K0();
                if (!z5) {
                    c4874j.b(Boolean.TRUE);
                } else if (i(n.f30648f)) {
                    T t9 = (T) getService();
                    int identityHashCode = System.identityHashCode(b7);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(identityHashCode).length() + 18);
                    sb2.append("ILocationCallback@");
                    sb2.append(identityHashCode);
                    zzee R5 = zzee.R(null, b7, sb2.toString());
                    u uVar = new u(Boolean.TRUE, c4874j);
                    Parcel I02 = t9.I0();
                    AbstractC2105k.b(I02, R5);
                    AbstractC2105k.c(I02, uVar);
                    t9.L0(89, I02);
                } else {
                    ((T) getService()).N0(new zzei(2, null, null, b7, null, new r(Boolean.TRUE, c4874j), null));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final void onConnectionSuspended(int i10) {
        super.onConnectionSuspended(i10);
        synchronized (this.f29491K) {
            this.f29491K.clear();
        }
        synchronized (this.f29492L) {
            this.f29492L.clear();
        }
        synchronized (this.f29493M) {
            this.f29493M.clear();
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final boolean usesClientTelemetry() {
        return true;
    }
}
