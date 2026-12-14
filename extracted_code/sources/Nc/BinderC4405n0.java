package nc;

import R1.RunnableC0756f0;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.GoogleSignatureVerifier;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.UidVerifier;
import com.google.android.gms.internal.measurement.Q2;
import com.google.android.gms.internal.measurement.R2;
import com.google.android.gms.measurement.internal.zzaf;
import com.google.android.gms.measurement.internal.zzah;
import com.google.android.gms.measurement.internal.zzao;
import com.google.android.gms.measurement.internal.zzbh;
import com.google.android.gms.measurement.internal.zzoo;
import com.google.android.gms.measurement.internal.zzpl;
import com.google.android.gms.measurement.internal.zzr;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import dc.RunnableC2926o0;
import dc.RunnableC2930q0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: nc.n0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class BinderC4405n0 extends Q2 implements InterfaceC4355C {

    /* renamed from: a, reason: collision with root package name */
    public final E1 f52753a;

    /* renamed from: b, reason: collision with root package name */
    public Boolean f52754b;

    /* renamed from: q, reason: collision with root package name */
    public String f52755q;

    public BinderC4405n0(E1 e12) {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
        Preconditions.checkNotNull(e12);
        this.f52753a = e12;
        this.f52755q = null;
    }

    @Override // nc.InterfaceC4355C
    public final List A0(String str, String str2, zzr zzrVar) {
        G0(zzrVar);
        String str3 = zzrVar.f30851a;
        Preconditions.checkNotNull(str3);
        E1 e12 = this.f52753a;
        try {
            return (List) e12.c().I(new CallableC4399l0(this, str3, str, str2, 2)).get();
        } catch (InterruptedException | ExecutionException e10) {
            e12.b().f52428g.c(e10, "Failed to get conditional user properties");
            return Collections.EMPTY_LIST;
        }
    }

    @Override // nc.InterfaceC4355C
    public final void D0(zzr zzrVar) {
        Preconditions.checkNotEmpty(zzrVar.f30851a);
        Preconditions.checkNotNull(zzrVar.f30867s);
        F0(new RunnableC4393j0(this, zzrVar, 4));
    }

    @Override // com.google.android.gms.internal.measurement.Q2
    public final boolean E0(int i10, Parcel parcel, Parcel parcel2) {
        List list;
        InterfaceC4359G interfaceC4359G = null;
        InterfaceC4357E interfaceC4357E = null;
        int i11 = 1;
        switch (i10) {
            case 1:
                zzbh zzbhVar = (zzbh) R2.a(parcel, zzbh.CREATOR);
                zzr zzrVar = (zzr) R2.a(parcel, zzr.CREATOR);
                R2.d(parcel);
                y0(zzbhVar, zzrVar);
                parcel2.writeNoException();
                return true;
            case 2:
                zzpl zzplVar = (zzpl) R2.a(parcel, zzpl.CREATOR);
                zzr zzrVar2 = (zzr) R2.a(parcel, zzr.CREATOR);
                R2.d(parcel);
                K(zzplVar, zzrVar2);
                parcel2.writeNoException();
                return true;
            case 3:
            case 8:
            case 22:
            case 23:
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
            default:
                return false;
            case 4:
                zzr zzrVar3 = (zzr) R2.a(parcel, zzr.CREATOR);
                R2.d(parcel);
                q0(zzrVar3);
                parcel2.writeNoException();
                return true;
            case 5:
                zzbh zzbhVar2 = (zzbh) R2.a(parcel, zzbh.CREATOR);
                String readString = parcel.readString();
                parcel.readString();
                R2.d(parcel);
                Preconditions.checkNotNull(zzbhVar2);
                Preconditions.checkNotEmpty(readString);
                H0(readString, true);
                I0(new Ac.d(this, zzbhVar2, readString, 15));
                parcel2.writeNoException();
                return true;
            case 6:
                zzr zzrVar4 = (zzr) R2.a(parcel, zzr.CREATOR);
                R2.d(parcel);
                u(zzrVar4);
                parcel2.writeNoException();
                return true;
            case 7:
                zzr zzrVar5 = (zzr) R2.a(parcel, zzr.CREATOR);
                r2 = parcel.readInt() != 0;
                R2.d(parcel);
                ArrayList U10 = U(zzrVar5, r2);
                parcel2.writeNoException();
                parcel2.writeTypedList(U10);
                return true;
            case 9:
                zzbh zzbhVar3 = (zzbh) R2.a(parcel, zzbh.CREATOR);
                String readString2 = parcel.readString();
                R2.d(parcel);
                byte[] n = n(zzbhVar3, readString2);
                parcel2.writeNoException();
                parcel2.writeByteArray(n);
                return true;
            case 10:
                long readLong = parcel.readLong();
                String readString3 = parcel.readString();
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                R2.d(parcel);
                b0(readLong, readString3, readString4, readString5);
                parcel2.writeNoException();
                return true;
            case 11:
                zzr zzrVar6 = (zzr) R2.a(parcel, zzr.CREATOR);
                R2.d(parcel);
                String R5 = R(zzrVar6);
                parcel2.writeNoException();
                parcel2.writeString(R5);
                return true;
            case 12:
                zzah zzahVar = (zzah) R2.a(parcel, zzah.CREATOR);
                zzr zzrVar7 = (zzr) R2.a(parcel, zzr.CREATOR);
                R2.d(parcel);
                i(zzahVar, zzrVar7);
                parcel2.writeNoException();
                return true;
            case 13:
                zzah zzahVar2 = (zzah) R2.a(parcel, zzah.CREATOR);
                R2.d(parcel);
                Preconditions.checkNotNull(zzahVar2);
                Preconditions.checkNotNull(zzahVar2.f30810c);
                Preconditions.checkNotEmpty(zzahVar2.f30808a);
                H0(zzahVar2.f30808a, true);
                I0(new RunnableC2926o0(13, this, new zzah(zzahVar2)));
                parcel2.writeNoException();
                return true;
            case 14:
                String readString6 = parcel.readString();
                String readString7 = parcel.readString();
                ClassLoader classLoader = R2.f29946a;
                boolean z5 = parcel.readInt() != 0;
                zzr zzrVar8 = (zzr) R2.a(parcel, zzr.CREATOR);
                R2.d(parcel);
                List w02 = w0(readString6, readString7, z5, zzrVar8);
                parcel2.writeNoException();
                parcel2.writeTypedList(w02);
                return true;
            case 15:
                String readString8 = parcel.readString();
                String readString9 = parcel.readString();
                String readString10 = parcel.readString();
                ClassLoader classLoader2 = R2.f29946a;
                boolean z6 = parcel.readInt() != 0;
                R2.d(parcel);
                List g8 = g(readString8, readString9, readString10, z6);
                parcel2.writeNoException();
                parcel2.writeTypedList(g8);
                return true;
            case 16:
                String readString11 = parcel.readString();
                String readString12 = parcel.readString();
                zzr zzrVar9 = (zzr) R2.a(parcel, zzr.CREATOR);
                R2.d(parcel);
                List A02 = A0(readString11, readString12, zzrVar9);
                parcel2.writeNoException();
                parcel2.writeTypedList(A02);
                return true;
            case 17:
                String readString13 = parcel.readString();
                String readString14 = parcel.readString();
                String readString15 = parcel.readString();
                R2.d(parcel);
                List l10 = l(readString13, readString14, readString15);
                parcel2.writeNoException();
                parcel2.writeTypedList(l10);
                return true;
            case 18:
                zzr zzrVar10 = (zzr) R2.a(parcel, zzr.CREATOR);
                R2.d(parcel);
                c0(zzrVar10);
                parcel2.writeNoException();
                return true;
            case 19:
                Bundle bundle = (Bundle) R2.a(parcel, Bundle.CREATOR);
                zzr zzrVar11 = (zzr) R2.a(parcel, zzr.CREATOR);
                R2.d(parcel);
                o0(bundle, zzrVar11);
                parcel2.writeNoException();
                return true;
            case 20:
                zzr zzrVar12 = (zzr) R2.a(parcel, zzr.CREATOR);
                R2.d(parcel);
                D0(zzrVar12);
                parcel2.writeNoException();
                return true;
            case 21:
                zzr zzrVar13 = (zzr) R2.a(parcel, zzr.CREATOR);
                R2.d(parcel);
                zzao n02 = n0(zzrVar13);
                parcel2.writeNoException();
                if (n02 == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                n02.writeToParcel(parcel2, 1);
                return true;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                zzr zzrVar14 = (zzr) R2.a(parcel, zzr.CREATOR);
                Bundle bundle2 = (Bundle) R2.a(parcel, Bundle.CREATOR);
                R2.d(parcel);
                G0(zzrVar14);
                String str = zzrVar14.f30851a;
                Preconditions.checkNotNull(str);
                E1 e12 = this.f52753a;
                if (e12.f0().M(null, AbstractC4427z.f52932T0)) {
                    try {
                        list = (List) e12.c().J(new CallableC4402m0(this, zzrVar14, bundle2, r2 ? 1 : 0)).get(10000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException | ExecutionException | TimeoutException e10) {
                        e12.b().f52428g.d(S.J(str), e10, "Failed to get trigger URIs. appId");
                        list = Collections.EMPTY_LIST;
                    }
                } else {
                    try {
                        list = (List) e12.c().I(new CallableC4402m0(this, zzrVar14, bundle2, i11)).get();
                    } catch (InterruptedException | ExecutionException e11) {
                        e12.b().f52428g.d(S.J(str), e11, "Failed to get trigger URIs. appId");
                        list = Collections.EMPTY_LIST;
                    }
                }
                parcel2.writeNoException();
                parcel2.writeTypedList(list);
                return true;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                zzr zzrVar15 = (zzr) R2.a(parcel, zzr.CREATOR);
                R2.d(parcel);
                q(zzrVar15);
                parcel2.writeNoException();
                return true;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                zzr zzrVar16 = (zzr) R2.a(parcel, zzr.CREATOR);
                R2.d(parcel);
                y(zzrVar16);
                parcel2.writeNoException();
                return true;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                zzr zzrVar17 = (zzr) R2.a(parcel, zzr.CREATOR);
                R2.d(parcel);
                v0(zzrVar17);
                parcel2.writeNoException();
                return true;
            case AvailableCode.HMS_IS_SPOOF /* 29 */:
                zzr zzrVar18 = (zzr) R2.a(parcel, zzr.CREATOR);
                zzoo zzooVar = (zzoo) R2.a(parcel, zzoo.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
                    interfaceC4359G = queryLocalInterface instanceof InterfaceC4359G ? (InterfaceC4359G) queryLocalInterface : new C4358F(readStrongBinder, "com.google.android.gms.measurement.internal.IUploadBatchesCallback", 2);
                }
                R2.d(parcel);
                N(zzrVar18, zzooVar, interfaceC4359G);
                parcel2.writeNoException();
                return true;
            case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                zzr zzrVar19 = (zzr) R2.a(parcel, zzr.CREATOR);
                zzaf zzafVar = (zzaf) R2.a(parcel, zzaf.CREATOR);
                R2.d(parcel);
                k0(zzrVar19, zzafVar);
                parcel2.writeNoException();
                return true;
            case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                zzr zzrVar20 = (zzr) R2.a(parcel, zzr.CREATOR);
                Bundle bundle3 = (Bundle) R2.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
                    interfaceC4357E = queryLocalInterface2 instanceof InterfaceC4357E ? (InterfaceC4357E) queryLocalInterface2 : new C4356D(readStrongBinder2, "com.google.android.gms.measurement.internal.ITriggerUrisCallback", 2);
                }
                R2.d(parcel);
                u0(zzrVar20, bundle3, interfaceC4357E);
                parcel2.writeNoException();
                return true;
        }
    }

    public final void F0(Runnable runnable) {
        Preconditions.checkNotNull(runnable);
        E1 e12 = this.f52753a;
        if (e12.c().H()) {
            runnable.run();
        } else {
            e12.c().M(runnable);
        }
    }

    public final void G0(zzr zzrVar) {
        Preconditions.checkNotNull(zzrVar);
        String str = zzrVar.f30851a;
        Preconditions.checkNotEmpty(str);
        H0(str, false);
        this.f52753a.l0().H(zzrVar.f30852b);
    }

    public final void H0(String str, boolean z5) {
        boolean isEmpty = TextUtils.isEmpty(str);
        E1 e12 = this.f52753a;
        if (isEmpty) {
            e12.b().f52428g.b("Measurement Service called without app package");
            throw new SecurityException("Measurement Service called without app package");
        }
        if (z5) {
            try {
                if (this.f52754b == null) {
                    boolean z6 = true;
                    if (!"com.google.android.gms".equals(this.f52755q) && !UidVerifier.isGooglePlayServicesUid(e12.m.f52668b, Binder.getCallingUid()) && !GoogleSignatureVerifier.getInstance(e12.m.f52668b).isUidGoogleSigned(Binder.getCallingUid())) {
                        z6 = false;
                    }
                    this.f52754b = Boolean.valueOf(z6);
                }
                if (this.f52754b.booleanValue()) {
                    return;
                }
            } catch (SecurityException e10) {
                e12.b().f52428g.c(S.J(str), "Measurement Service called with invalid calling package. appId");
                throw e10;
            }
        }
        if (this.f52755q == null && GooglePlayServicesUtilLight.uidHasPackageName(e12.m.f52668b, Binder.getCallingUid(), str)) {
            this.f52755q = str;
        }
        if (str.equals(this.f52755q)) {
            return;
        }
        throw new SecurityException("Unknown calling package name '" + str + "'.");
    }

    public final void I0(Runnable runnable) {
        Preconditions.checkNotNull(runnable);
        E1 e12 = this.f52753a;
        if (e12.c().H()) {
            runnable.run();
        } else {
            e12.c().K(runnable);
        }
    }

    @Override // nc.InterfaceC4355C
    public final void K(zzpl zzplVar, zzr zzrVar) {
        Preconditions.checkNotNull(zzplVar);
        G0(zzrVar);
        I0(new Ac.d(this, zzplVar, zzrVar, 16));
    }

    @Override // nc.InterfaceC4355C
    public final void N(zzr zzrVar, zzoo zzooVar, InterfaceC4359G interfaceC4359G) {
        G0(zzrVar);
        this.f52753a.c().K(new RunnableC0756f0(this, (String) Preconditions.checkNotNull(zzrVar.f30851a), zzooVar, interfaceC4359G, 7));
    }

    @Override // nc.InterfaceC4355C
    public final String R(zzr zzrVar) {
        G0(zzrVar);
        E1 e12 = this.f52753a;
        try {
            return (String) e12.c().I(new de.y(e12, zzrVar)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e10) {
            e12.b().f52428g.d(S.J(zzrVar.f30851a), e10, "Failed to get app instance id. appId");
            return null;
        }
    }

    @Override // nc.InterfaceC4355C
    public final ArrayList U(zzr zzrVar, boolean z5) {
        G0(zzrVar);
        String str = zzrVar.f30851a;
        Preconditions.checkNotNull(str);
        E1 e12 = this.f52753a;
        try {
            List<I1> list = (List) e12.c().I(new de.y(3, this, str)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (I1 i12 : list) {
                if (!z5 && K1.e0(i12.f52351c)) {
                }
                arrayList.add(new zzpl(i12));
            }
            return arrayList;
        } catch (InterruptedException e10) {
            e = e10;
            e12.b().f52428g.d(S.J(str), e, "Failed to get user properties. appId");
            return null;
        } catch (ExecutionException e11) {
            e = e11;
            e12.b().f52428g.d(S.J(str), e, "Failed to get user properties. appId");
            return null;
        }
    }

    @Override // nc.InterfaceC4355C
    public final void b0(long j10, String str, String str2, String str3) {
        I0(new RunnableC4396k0(this, str2, str3, str, j10));
    }

    @Override // nc.InterfaceC4355C
    public final void c0(zzr zzrVar) {
        String str = zzrVar.f30851a;
        Preconditions.checkNotEmpty(str);
        H0(str, false);
        I0(new RunnableC4393j0(this, zzrVar, 3));
    }

    @Override // nc.InterfaceC4355C
    public final List g(String str, String str2, String str3, boolean z5) {
        H0(str, true);
        E1 e12 = this.f52753a;
        try {
            List<I1> list = (List) e12.c().I(new CallableC4399l0(this, str, str2, str3, 1)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (I1 i12 : list) {
                if (!z5 && K1.e0(i12.f52351c)) {
                }
                arrayList.add(new zzpl(i12));
            }
            return arrayList;
        } catch (InterruptedException e10) {
            e = e10;
            e12.b().f52428g.d(S.J(str), e, "Failed to get user properties as. appId");
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e11) {
            e = e11;
            e12.b().f52428g.d(S.J(str), e, "Failed to get user properties as. appId");
            return Collections.EMPTY_LIST;
        }
    }

    @Override // nc.InterfaceC4355C
    public final void i(zzah zzahVar, zzr zzrVar) {
        Preconditions.checkNotNull(zzahVar);
        Preconditions.checkNotNull(zzahVar.f30810c);
        G0(zzrVar);
        zzah zzahVar2 = new zzah(zzahVar);
        zzahVar2.f30808a = zzrVar.f30851a;
        I0(new Ac.d(this, zzahVar2, zzrVar, 13));
    }

    @Override // nc.InterfaceC4355C
    public final void k0(zzr zzrVar, zzaf zzafVar) {
        G0(zzrVar);
        I0(new Ac.d(17, this, zzrVar, zzafVar, false));
    }

    @Override // nc.InterfaceC4355C
    public final List l(String str, String str2, String str3) {
        H0(str, true);
        E1 e12 = this.f52753a;
        try {
            return (List) e12.c().I(new CallableC4399l0(this, str, str2, str3, 3)).get();
        } catch (InterruptedException | ExecutionException e10) {
            e12.b().f52428g.c(e10, "Failed to get conditional user properties as");
            return Collections.EMPTY_LIST;
        }
    }

    @Override // nc.InterfaceC4355C
    public final byte[] n(zzbh zzbhVar, String str) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzbhVar);
        H0(str, true);
        E1 e12 = this.f52753a;
        Kl.b bVar = e12.b().n;
        C4390i0 c4390i0 = e12.m;
        C4364L c4364l = c4390i0.f52677k;
        String str2 = zzbhVar.f30821a;
        bVar.c(c4364l.a(str2), "Log and bundle. event");
        long nanoTime = e12.e().nanoTime() / 1000000;
        try {
            byte[] bArr = (byte[]) e12.c().J(new A6.a(this, zzbhVar, str)).get();
            if (bArr == null) {
                e12.b().f52428g.c(S.J(str), "Log and bundle returned null. appId");
                bArr = new byte[0];
            }
            e12.b().n.e("Log and bundle processed. event, size, time_ms", c4390i0.f52677k.a(str2), Integer.valueOf(bArr.length), Long.valueOf((e12.e().nanoTime() / 1000000) - nanoTime));
            return bArr;
        } catch (InterruptedException e10) {
            e = e10;
            e12.b().f52428g.e("Failed to log and bundle. appId, event, error", S.J(str), c4390i0.f52677k.a(zzbhVar.f30821a), e);
            return null;
        } catch (ExecutionException e11) {
            e = e11;
            e12.b().f52428g.e("Failed to log and bundle. appId, event, error", S.J(str), c4390i0.f52677k.a(zzbhVar.f30821a), e);
            return null;
        }
    }

    @Override // nc.InterfaceC4355C
    public final zzao n0(zzr zzrVar) {
        G0(zzrVar);
        String str = zzrVar.f30851a;
        Preconditions.checkNotEmpty(str);
        E1 e12 = this.f52753a;
        try {
            return (zzao) e12.c().J(new de.y(4, this, zzrVar)).get(10000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e10) {
            e12.b().f52428g.d(S.J(str), e10, "Failed to get consent. appId");
            return new zzao(null);
        }
    }

    @Override // nc.InterfaceC4355C
    public final void o0(Bundle bundle, zzr zzrVar) {
        G0(zzrVar);
        String str = zzrVar.f30851a;
        Preconditions.checkNotNull(str);
        I0(new RunnableC0756f0(this, bundle, str, zzrVar, 9));
    }

    @Override // nc.InterfaceC4355C
    public final void q(zzr zzrVar) {
        Preconditions.checkNotEmpty(zzrVar.f30851a);
        Preconditions.checkNotNull(zzrVar.f30867s);
        F0(new RunnableC4393j0(this, zzrVar, 6));
    }

    @Override // nc.InterfaceC4355C
    public final void q0(zzr zzrVar) {
        G0(zzrVar);
        I0(new RunnableC4393j0(this, zzrVar, 0));
    }

    @Override // nc.InterfaceC4355C
    public final void u(zzr zzrVar) {
        G0(zzrVar);
        I0(new RunnableC4393j0(this, zzrVar, 2));
    }

    @Override // nc.InterfaceC4355C
    public final void u0(zzr zzrVar, Bundle bundle, InterfaceC4357E interfaceC4357E) {
        G0(zzrVar);
        this.f52753a.c().K(new RunnableC2930q0(this, zzrVar, bundle, interfaceC4357E, (String) Preconditions.checkNotNull(zzrVar.f30851a)));
    }

    @Override // nc.InterfaceC4355C
    public final void v0(zzr zzrVar) {
        G0(zzrVar);
        I0(new RunnableC4393j0(this, zzrVar, 1));
    }

    @Override // nc.InterfaceC4355C
    public final List w0(String str, String str2, boolean z5, zzr zzrVar) {
        G0(zzrVar);
        String str3 = zzrVar.f30851a;
        Preconditions.checkNotNull(str3);
        E1 e12 = this.f52753a;
        try {
            List<I1> list = (List) e12.c().I(new CallableC4399l0(this, str3, str, str2, 0)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (I1 i12 : list) {
                if (!z5 && K1.e0(i12.f52351c)) {
                }
                arrayList.add(new zzpl(i12));
            }
            return arrayList;
        } catch (InterruptedException e10) {
            e = e10;
            e12.b().f52428g.d(S.J(str3), e, "Failed to query user properties. appId");
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e11) {
            e = e11;
            e12.b().f52428g.d(S.J(str3), e, "Failed to query user properties. appId");
            return Collections.EMPTY_LIST;
        }
    }

    @Override // nc.InterfaceC4355C
    public final void y(zzr zzrVar) {
        Preconditions.checkNotEmpty(zzrVar.f30851a);
        Preconditions.checkNotNull(zzrVar.f30867s);
        F0(new RunnableC4393j0(this, zzrVar, 5));
    }

    @Override // nc.InterfaceC4355C
    public final void y0(zzbh zzbhVar, zzr zzrVar) {
        Preconditions.checkNotNull(zzbhVar);
        G0(zzrVar);
        I0(new Ac.d(this, zzbhVar, zzrVar, 14));
    }
}
