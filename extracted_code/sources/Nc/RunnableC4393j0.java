package nc;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.C2209j4;
import com.google.android.gms.internal.measurement.U4;
import com.google.android.gms.measurement.internal.zzr;
import java.util.ArrayList;

/* renamed from: nc.j0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC4393j0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52694a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zzr f52695b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BinderC4405n0 f52696c;

    public /* synthetic */ RunnableC4393j0(BinderC4405n0 binderC4405n0, zzr zzrVar, int i10) {
        this.f52694a = i10;
        this.f52695b = zzrVar;
        this.f52696c = binderC4405n0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f52694a) {
            case 0:
                BinderC4405n0 binderC4405n0 = this.f52696c;
                binderC4405n0.f52753a.W();
                binderC4405n0.f52753a.Z(this.f52695b);
                break;
            case 1:
                BinderC4405n0 binderC4405n02 = this.f52696c;
                binderC4405n02.f52753a.W();
                E1 e12 = binderC4405n02.f52753a;
                e12.c().B();
                e12.m0();
                zzr zzrVar = this.f52695b;
                Preconditions.checkNotNull(zzrVar);
                String str = zzrVar.f30851a;
                Preconditions.checkNotEmpty(str);
                int i10 = 0;
                if (e12.f0().M(null, AbstractC4427z.f52998y0)) {
                    long currentTimeMillis = e12.e().currentTimeMillis();
                    int K5 = e12.f0().K(null, AbstractC4427z.f52964h0);
                    e12.f0();
                    long longValue = currentTimeMillis - ((Long) AbstractC4427z.f52954e.a(null)).longValue();
                    while (i10 < K5 && e12.I(longValue, null)) {
                        i10++;
                    }
                } else {
                    e12.f0();
                    long intValue = ((Integer) AbstractC4427z.f52974l.a(null)).intValue();
                    while (i10 < intValue && e12.I(0L, str)) {
                        i10++;
                    }
                }
                if (e12.f0().M(null, AbstractC4427z.f53000z0)) {
                    e12.c().B();
                    e12.H();
                }
                A1 a12 = e12.f52289k;
                U4 a2 = U4.a(zzrVar.f30849E);
                a12.B();
                if (a2 == U4.CLIENT_UPLOAD_ELIGIBLE && !A1.E(str)) {
                    C4372c0 c4372c0 = a12.f52883c.f52280b;
                    E1.U(c4372c0);
                    C2209j4 N4 = c4372c0.N(str);
                    if (N4 != null && N4.G() && !N4.H().t().isEmpty()) {
                        e12.b().f52434o.c(str, "[sgtm] Going background, trigger client side upload. appId");
                        e12.r(e12.e().currentTimeMillis(), str);
                        break;
                    }
                }
                break;
            case 2:
                BinderC4405n0 binderC4405n03 = this.f52696c;
                binderC4405n03.f52753a.W();
                E1 e13 = binderC4405n03.f52753a;
                e13.c().B();
                e13.m0();
                zzr zzrVar2 = this.f52695b;
                Preconditions.checkNotEmpty(zzrVar2.f30851a);
                e13.d0(zzrVar2);
                break;
            case 3:
                BinderC4405n0 binderC4405n04 = this.f52696c;
                binderC4405n04.f52753a.W();
                E1 e14 = binderC4405n04.f52753a;
                if (e14.f52301z != null) {
                    ArrayList arrayList = new ArrayList();
                    e14.f52269A = arrayList;
                    arrayList.addAll(e14.f52301z);
                }
                C4395k c4395k = e14.f52282d;
                E1.U(c4395k);
                C4390i0 c4390i0 = (C4390i0) c4395k.f50144b;
                zzr zzrVar3 = this.f52695b;
                String str2 = (String) Preconditions.checkNotNull(zzrVar3.f30851a);
                Preconditions.checkNotEmpty(str2);
                c4395k.B();
                c4395k.C();
                try {
                    SQLiteDatabase s02 = c4395k.s0();
                    String[] strArr = {str2};
                    int delete = s02.delete("apps", "app_id=?", strArr) + s02.delete("events", "app_id=?", strArr) + s02.delete("events_snapshot", "app_id=?", strArr) + s02.delete("user_attributes", "app_id=?", strArr) + s02.delete("conditional_properties", "app_id=?", strArr) + s02.delete("raw_events", "app_id=?", strArr) + s02.delete("raw_events_metadata", "app_id=?", strArr) + s02.delete("queue", "app_id=?", strArr) + s02.delete("audience_filter_values", "app_id=?", strArr) + s02.delete("main_event_params", "app_id=?", strArr) + s02.delete("default_event_params", "app_id=?", strArr) + s02.delete("trigger_uris", "app_id=?", strArr) + s02.delete("upload_queue", "app_id=?", strArr);
                    if (c4390i0.f52671e.M(null, AbstractC4427z.f52950c1)) {
                        delete += s02.delete("no_data_mode_events", "app_id=?", strArr);
                    }
                    int delete2 = delete + s02.delete("diagnostic_signals", "app_id=?", strArr);
                    if (delete2 > 0) {
                        S s6 = c4390i0.f52673g;
                        C4390i0.m(s6);
                        s6.f52434o.d(str2, Integer.valueOf(delete2), "Reset analytics data. app, records");
                    }
                } catch (SQLiteException e10) {
                    S s10 = c4390i0.f52673g;
                    C4390i0.m(s10);
                    s10.f52428g.d(S.J(str2), e10, "Error resetting analytics data. appId, error");
                }
                if (zzrVar3.f30858h) {
                    e14.Z(zzrVar3);
                    break;
                }
                break;
            case 4:
                BinderC4405n0 binderC4405n05 = this.f52696c;
                binderC4405n05.f52753a.W();
                E1 e15 = binderC4405n05.f52753a;
                e15.c().B();
                e15.m0();
                zzr zzrVar4 = this.f52695b;
                Preconditions.checkNotEmpty(zzrVar4.f30851a);
                e15.n0(zzrVar4);
                e15.o0(zzrVar4);
                break;
            case 5:
                E1 e16 = this.f52696c.f52753a;
                e16.W();
                e16.o0(this.f52695b);
                break;
            default:
                E1 e17 = this.f52696c.f52753a;
                e17.W();
                e17.n0(this.f52695b);
                break;
        }
    }
}
