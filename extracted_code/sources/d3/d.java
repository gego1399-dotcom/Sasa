package D3;

import A.B;
import C2.InterfaceC0220m;
import He.C0431l;
import He.C0435p;
import He.EnumC0433n;
import He.InterfaceC0438t;
import He.P;
import He.Q;
import Id.o;
import Id.t;
import Id.v;
import Na.InterfaceC0620p;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.Intrinsics;
import y3.InterfaceC5297g;
import ye.InterfaceC5343a;
import ye.InterfaceC5344b;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements InterfaceC5297g, Id.e, InterfaceC0620p, gb.f, InterfaceC5343a, InterfaceC0220m, OnFailureListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3247a;

    public /* synthetic */ d(int i10) {
        this.f3247a = i10;
    }

    private final void a(InterfaceC5344b interfaceC5344b) {
    }

    @Override // gb.f
    public Object apply(Object obj) {
        P p10 = (P) obj;
        String j10 = Q.f6352b.j(p10);
        Intrinsics.c(j10, "encode(...)");
        p10.getClass();
        EnumC0433n enumC0433n = EnumC0433n.f6483b;
        byte[] bytes = j10.getBytes(kotlin.text.a.f50919a);
        Intrinsics.c(bytes, "getBytes(...)");
        return bytes;
    }

    @Override // ye.InterfaceC5343a
    public void b(InterfaceC5344b interfaceC5344b) {
        switch (this.f3247a) {
            case 11:
                return;
            default:
                B.u(interfaceC5344b.get());
                throw null;
        }
    }

    @Override // y3.InterfaceC5297g
    public boolean c(int i10, int i11, int i12, int i13, int i14) {
        if (i11 == 67 && i12 == 79 && i13 == 77 && (i14 == 77 || i10 == 2)) {
            return true;
        }
        if (i11 == 77 && i12 == 76 && i13 == 76) {
            return i14 == 84 || i10 == 2;
        }
        return false;
    }

    @Override // Na.InterfaceC0620p
    public void e(boolean z5) {
        if (z5) {
            Ca.e.f2656e.set(true);
        } else {
            Ca.e.f2656e.set(false);
        }
    }

    @Override // Id.e
    public Object g(v vVar) {
        C0435p components$lambda$0;
        InterfaceC0438t components$lambda$1;
        switch (this.f3247a) {
            case 5:
                Set e10 = vVar.e(t.a(Fe.a.class));
                Fe.c cVar = Fe.c.f5152b;
                if (cVar == null) {
                    synchronized (Fe.c.class) {
                        try {
                            cVar = Fe.c.f5152b;
                            if (cVar == null) {
                                cVar = new Fe.c();
                                cVar.f5153a = new HashSet();
                                Fe.c.f5152b = cVar;
                            }
                        } finally {
                        }
                    }
                }
                return new Fe.b(e10, cVar);
            case 8:
                components$lambda$0 = FirebaseSessionsRegistrar.getComponents$lambda$0(vVar);
                return components$lambda$0;
            case 9:
                components$lambda$1 = FirebaseSessionsRegistrar.getComponents$lambda$1(vVar);
                return components$lambda$1;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return (ScheduledExecutorService) ExecutorsRegistrar.f33025a.get();
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return (ScheduledExecutorService) ExecutorsRegistrar.f33027c.get();
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                return (ScheduledExecutorService) ExecutorsRegistrar.f33026b.get();
            default:
                o oVar = ExecutorsRegistrar.f33025a;
                return Jd.l.f8480a;
        }
    }

    @Override // C2.InterfaceC0220m
    public void invoke(Object obj) {
        J2.b bVar = (J2.b) obj;
        switch (this.f3247a) {
            case 13:
                bVar.getClass();
                break;
            case 14:
                bVar.getClass();
                break;
            case 15:
                bVar.getClass();
                break;
            case 16:
                bVar.getClass();
                break;
            case 17:
                bVar.getClass();
                break;
            case 18:
                bVar.getClass();
                break;
            case 19:
                bVar.getClass();
                break;
            case 20:
                bVar.getClass();
                break;
            default:
                bVar.getClass();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        Log.e("FirebaseCrashlytics", "Error fetching settings.", exc);
    }

    public /* synthetic */ d(C0431l c0431l) {
        this.f3247a = 7;
    }
}
