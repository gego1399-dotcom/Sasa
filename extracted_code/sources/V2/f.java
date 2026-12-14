package V2;

import F2.F;
import V3.C0983m;
import V3.C0992w;
import V3.E;
import Vl.C1019j;
import Vl.C1022m;
import W2.InterfaceC1027d;
import W2.InterfaceC1028e;
import W2.J;
import W2.K;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import androidx.lifecycle.EnumC1343q;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import tc.C4874j;

/* loaded from: classes3.dex */
public final class f implements g3.d, g3.i, InterfaceC1027d, Z6.a, RemoteCall, ed.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16457a;

    public /* synthetic */ f(int i10) {
        this.f16457a = i10;
    }

    public static final boolean i(Vl.A a2) {
        Vl.A a10 = Wl.e.f18109e;
        C1022m c1022m = a2.f17102a;
        int j10 = C1022m.j(c1022m, Wl.c.f18101a);
        if (j10 == -1) {
            j10 = C1022m.j(a2.f17102a, Wl.c.f18102b);
        }
        if (j10 != -1) {
            c1022m = C1022m.n(c1022m, j10 + 1, 0, 2);
        } else if (a2.f() != null && c1022m.c() == 2) {
            c1022m = C1022m.f17163d;
        }
        return !kotlin.text.p.d1(c1022m.s(), ".class", true);
    }

    public static C0983m j(Context context, E destination, Bundle bundle, EnumC1343q hostLifecycleState, C0992w c0992w) {
        String uuid = UUID.randomUUID().toString();
        Intrinsics.c(uuid, "randomUUID().toString()");
        Intrinsics.d(destination, "destination");
        Intrinsics.d(hostLifecycleState, "hostLifecycleState");
        return new C0983m(context, destination, bundle, hostLifecycleState, c0992w, uuid, null);
    }

    public static Vl.A k(String str) {
        Intrinsics.d(str, "<this>");
        C1022m c1022m = Wl.c.f18101a;
        C1019j c1019j = new C1019j();
        c1019j.i0(str);
        return Wl.c.d(c1019j, false);
    }

    public static Vl.A l(File file) {
        String str = Vl.A.f17101b;
        String file2 = file.toString();
        Intrinsics.c(file2, "toString(...)");
        return k(file2);
    }

    private final void n(Object obj) {
    }

    @Override // ed.n
    public Object a() {
        switch (this.f16457a) {
            case 20:
                return new ed.x("IntegrityService");
            case 23:
                return new f(22);
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return new ed.x("StandardIntegrity");
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return new f(26);
            default:
                return new f(27);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public void accept(Object obj, Object obj2) {
        Zb.d dVar = (Zb.d) ((Zb.e) obj).getService();
        Zb.f fVar = new Zb.f((C4874j) obj2);
        dVar.getClass();
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        int i10 = Zb.c.f19234a;
        obtain.writeStrongBinder(fVar);
        Parcel obtain2 = Parcel.obtain();
        try {
            dVar.f19235a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override // g3.d
    public F b() {
        return null;
    }

    @Override // g3.d
    public long c() {
        return 0L;
    }

    @Override // Z6.a
    public Object create() {
        return new ArrayList();
    }

    @Override // g3.d
    public void d(J2.d dVar) {
    }

    @Override // g3.d
    public void f(Handler handler, J2.d dVar) {
    }

    @Override // W2.InterfaceC1027d
    public InterfaceC1027d g() {
        return new J();
    }

    public Fb.c h(Bundle bundle) {
        switch (this.f16457a) {
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                int i10 = bundle.getInt(UiComponentContainer.RESULT_ERROR);
                if (i10 == 0) {
                    return null;
                }
                return new Zc.a(i10, null);
            default:
                int i11 = bundle.getInt(UiComponentContainer.RESULT_ERROR);
                if (i11 == 0) {
                    return null;
                }
                return new Zc.b(i11, null);
        }
    }

    public Object m(Re.h hVar) {
        switch (this.f16457a) {
            case 4:
                return hVar.f14376I;
            default:
                return Integer.valueOf(hVar.f14377J);
        }
    }

    @Override // g3.i
    public g3.j o(g3.l lVar, long j10, long j11, IOException iOException, int i10) {
        return g3.p.f45184e;
    }

    @Override // g3.i
    public /* bridge */ /* synthetic */ void p(g3.l lVar, long j10, long j11, boolean z5) {
    }

    @Override // g3.i
    public /* bridge */ /* synthetic */ void t(g3.l lVar, long j10, long j11) {
    }

    public /* synthetic */ f(int i10, Object obj) {
        this.f16457a = i10;
    }

    public f(G6.e eVar, ed.m mVar) {
        this.f16457a = 23;
    }

    @Override // W2.InterfaceC1027d
    public InterfaceC1028e a(int i10) {
        K k10 = new K();
        K k11 = new K();
        try {
            k10.f17305a.d(Hf.c.E(0));
            int f6 = k10.f();
            boolean z5 = f6 % 2 == 0;
            k11.f17305a.d(Hf.c.E(z5 ? f6 + 1 : f6 - 1));
            if (z5) {
                k10.f17306b = k11;
                return k10;
            }
            k11.f17306b = k10;
            return k11;
        } catch (IOException e10) {
            Rj.J.h(k10);
            Rj.J.h(k11);
            throw e10;
        }
    }
}
