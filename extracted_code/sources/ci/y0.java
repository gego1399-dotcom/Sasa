package ci;

import android.os.Parcel;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.internal.identity.AbstractC2105k;
import com.google.android.gms.internal.identity.BinderC2112s;
import com.google.android.gms.internal.identity.C2104j;
import com.google.android.gms.internal.identity.InterfaceC2102h;
import com.google.android.gms.internal.identity.zzee;
import com.google.android.gms.internal.identity.zzei;
import com.google.android.gms.location.LastLocationRequest;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.zzad;
import com.google.android.gms.tasks.Task;
import com.google.crypto.tink.shaded.protobuf.InterfaceC2612g;
import com.google.protobuf.InterfaceC2657h;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;
import tc.C4874j;
import tc.InterfaceC4867c;
import tc.InterfaceC4873i;

/* loaded from: classes4.dex */
public final class y0 implements InterfaceC4867c, InterfaceC4873i, RemoteCall, InterfaceC2102h, InterfaceC2612g, com.google.gson.internal.n, InterfaceC2657h, d3.n {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ y0 f24082b = new y0(8);

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ y0 f24083c = new y0(10);

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ y0 f24084d = new y0(11);

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ y0 f24085e = new y0(12);

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ y0 f24086f = new y0(13);

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ y0 f24087g = new y0(14);

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ y0 f24088h = new y0(15);

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ y0 f24089i = new y0(16);

    /* renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ y0 f24090j = new y0(17);

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ y0 f24091k = new y0(18);

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ y0 f24092l = new y0(19);
    public static final /* synthetic */ y0 m = new y0(20);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24093a;

    public /* synthetic */ y0(int i10) {
        this.f24093a = i10;
    }

    public static z0 g(int i10) {
        for (z0 z0Var : z0.values()) {
            if (z0Var.f24099a == i10) {
                return z0Var;
            }
        }
        return null;
    }

    public static A0 i(int i10) {
        for (A0 a02 : A0.values()) {
            if (a02.f23741a == i10) {
                return a02;
            }
        }
        return null;
    }

    public static C0 j(int i10) {
        for (C0 c0 : C0.values()) {
            if (c0.f23749a == i10) {
                return c0;
            }
        }
        return null;
    }

    public static G0 k(int i10) {
        for (G0 g02 : G0.values()) {
            if (g02.f23788a == i10) {
                return g02;
            }
        }
        return null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2612g, com.google.protobuf.InterfaceC2657h
    public byte[] a(int i10, int i11, byte[] bArr) {
        switch (this.f24093a) {
        }
        return Arrays.copyOfRange(bArr, i10, i11 + i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public void accept(Object obj, Object obj2) {
        C4874j c4874j = (C4874j) obj2;
        com.google.android.gms.internal.identity.F f6 = (com.google.android.gms.internal.identity.F) obj;
        switch (this.f24093a) {
            case 12:
                Api api = C2104j.m;
                zzad zzadVar = new zzad(false, null);
                f6.getClass();
                if (!f6.i(com.google.android.gms.location.n.f30648f)) {
                    com.google.android.gms.internal.identity.T t9 = (com.google.android.gms.internal.identity.T) f6.getService();
                    String packageName = f6.getContext().getPackageName();
                    Parcel I02 = t9.I0();
                    I02.writeString(packageName);
                    Parcel K02 = t9.K0(34, I02);
                    LocationAvailability locationAvailability = (LocationAvailability) AbstractC2105k.a(K02, LocationAvailability.CREATOR);
                    K02.recycle();
                    c4874j.b(locationAvailability);
                    break;
                } else {
                    com.google.android.gms.internal.identity.T t10 = (com.google.android.gms.internal.identity.T) f6.getService();
                    zzee zzeeVar = new zzee(5, null, new BinderC2112s(3, c4874j), null, null);
                    Parcel I03 = t10.I0();
                    AbstractC2105k.b(I03, zzadVar);
                    AbstractC2105k.b(I03, zzeeVar);
                    t10.L0(91, I03);
                    break;
                }
            case 13:
            case 14:
            case 16:
            default:
                f6.getClass();
                if (!f6.i(com.google.android.gms.location.n.f30646d)) {
                    com.google.android.gms.internal.identity.T t11 = (com.google.android.gms.internal.identity.T) f6.getService();
                    Parcel I04 = t11.I0();
                    int i10 = AbstractC2105k.f29520a;
                    I04.writeInt(0);
                    t11.L0(12, I04);
                    c4874j.b(Boolean.TRUE);
                    break;
                } else {
                    com.google.android.gms.internal.identity.T t12 = (com.google.android.gms.internal.identity.T) f6.getService();
                    com.google.android.gms.internal.identity.u uVar = new com.google.android.gms.internal.identity.u(Boolean.TRUE, c4874j);
                    Parcel I05 = t12.I0();
                    int i11 = AbstractC2105k.f29520a;
                    I05.writeInt(0);
                    AbstractC2105k.c(I05, uVar);
                    t12.L0(84, I05);
                    break;
                }
            case 15:
                f6.j(new LastLocationRequest(Long.MAX_VALUE, 0, false, null), c4874j);
                break;
            case 17:
                com.google.android.gms.internal.identity.T t13 = (com.google.android.gms.internal.identity.T) f6.getService();
                com.google.android.gms.internal.identity.r rVar = new com.google.android.gms.internal.identity.r(null, c4874j);
                Parcel I06 = t13.I0();
                int i12 = AbstractC2105k.f29520a;
                I06.writeStrongBinder(rVar);
                t13.L0(67, I06);
                break;
            case 18:
                f6.getClass();
                if (!f6.i(com.google.android.gms.location.n.f30646d)) {
                    com.google.android.gms.internal.identity.T t14 = (com.google.android.gms.internal.identity.T) f6.getService();
                    Parcel I07 = t14.I0();
                    int i13 = AbstractC2105k.f29520a;
                    I07.writeInt(1);
                    t14.L0(12, I07);
                    c4874j.b(null);
                    break;
                } else {
                    com.google.android.gms.internal.identity.T t15 = (com.google.android.gms.internal.identity.T) f6.getService();
                    com.google.android.gms.internal.identity.u uVar2 = new com.google.android.gms.internal.identity.u(null, c4874j);
                    Parcel I08 = t15.I0();
                    int i14 = AbstractC2105k.f29520a;
                    I08.writeInt(1);
                    AbstractC2105k.c(I08, uVar2);
                    t15.L0(84, I08);
                    break;
                }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.identity.InterfaceC2102h
    public void b(com.google.android.gms.internal.identity.F f6, ListenerHolder.ListenerKey listenerKey, boolean z5, C4874j c4874j) {
        switch (this.f24093a) {
            case 16:
                f6.l(listenerKey, z5, c4874j);
                return;
            default:
                synchronized (f6.f29491K) {
                    try {
                        com.google.android.gms.internal.identity.E e10 = (com.google.android.gms.internal.identity.E) f6.f29491K.remove(listenerKey);
                        if (e10 == null) {
                            c4874j.b(Boolean.FALSE);
                            return;
                        }
                        e10.f29490q.b().clear();
                        if (!z5) {
                            c4874j.b(Boolean.TRUE);
                        } else if (f6.i(com.google.android.gms.location.n.f30648f)) {
                            com.google.android.gms.internal.identity.T t9 = (com.google.android.gms.internal.identity.T) f6.getService();
                            int identityHashCode = System.identityHashCode(e10);
                            StringBuilder sb2 = new StringBuilder(String.valueOf(identityHashCode).length() + 18);
                            sb2.append("ILocationListener@");
                            sb2.append(identityHashCode);
                            zzee f10 = zzee.f(null, e10, sb2.toString());
                            com.google.android.gms.internal.identity.u uVar = new com.google.android.gms.internal.identity.u(Boolean.TRUE, c4874j);
                            Parcel I02 = t9.I0();
                            AbstractC2105k.b(I02, f10);
                            AbstractC2105k.c(I02, uVar);
                            t9.L0(89, I02);
                        } else {
                            ((com.google.android.gms.internal.identity.T) f6.getService()).N0(new zzei(2, null, e10, null, null, new com.google.android.gms.internal.identity.r(Boolean.TRUE, c4874j), null));
                        }
                        return;
                    } finally {
                    }
                }
        }
    }

    @Override // d3.n
    public long c() {
        throw new NoSuchElementException();
    }

    @Override // d3.n
    public long d() {
        throw new NoSuchElementException();
    }

    @Override // tc.InterfaceC4867c
    public Object e(Task task) {
        switch (this.f24093a) {
            case 7:
                if (((Boolean) task.j()).booleanValue()) {
                    return null;
                }
                throw new Fb.c(new Status(13, "listener already unregistered", null, null));
            case 8:
            case 9:
            case 12:
            default:
                Api api = C2104j.m;
                return null;
            case 10:
                Api api2 = C2104j.m;
                return null;
            case 11:
                Api api3 = C2104j.m;
                return null;
            case 13:
                Api api4 = C2104j.m;
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object f(android.content.Context r24, com.checkout.risk.x r25, Cj.c r26) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ci.y0.f(android.content.Context, com.checkout.risk.x, Cj.c):java.lang.Object");
    }

    @Override // com.google.gson.internal.n
    public Object h() {
        switch (this.f24093a) {
            case 22:
                return new TreeSet();
            case 23:
                return new LinkedHashSet();
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return new ArrayDeque();
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return new ConcurrentSkipListMap();
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                return new ConcurrentHashMap();
            default:
                return new TreeMap();
        }
    }

    @Override // d3.n
    public boolean next() {
        return false;
    }

    @Override // tc.InterfaceC4873i
    public /* synthetic */ Task r(Object obj) {
        int i10 = GoogleApiAvailability.GOOGLE_PLAY_SERVICES_VERSION_CODE;
        return androidx.room.I.Y0(null);
    }
}
