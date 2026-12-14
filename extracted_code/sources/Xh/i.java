package Xh;

import androidx.room.I;
import com.google.android.gms.internal.measurement.B3;
import com.google.android.gms.internal.measurement.C2317u3;
import com.google.android.gms.internal.measurement.M3;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.jvm.internal.Intrinsics;
import tc.C4874j;
import tc.C4881q;

/* loaded from: classes4.dex */
public final /* synthetic */ class i implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18374a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4874j f18375b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f18376c;

    public /* synthetic */ i(l lVar, C4874j c4874j) {
        this.f18374a = 2;
        this.f18376c = lVar;
        this.f18375b = c4874j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4881q X02;
        C4881q X03;
        switch (this.f18374a) {
            case 0:
                C4874j c4874j = this.f18375b;
                try {
                    FirebaseAnalytics firebaseAnalytics = this.f18376c.f18383a;
                    if (firebaseAnalytics == null) {
                        Intrinsics.k("analytics");
                        throw null;
                    }
                    try {
                        X02 = I.O(firebaseAnalytics.b(), new Ed.d(firebaseAnalytics, 1));
                    } catch (RuntimeException e10) {
                        M3 m32 = firebaseAnalytics.f33015a;
                        m32.getClass();
                        m32.c(new B3(m32, "Failed to schedule task for getSessionId", (Object) null));
                        X02 = I.X0(e10);
                    }
                    c4874j.b(I.J(X02));
                    return;
                } catch (Exception e11) {
                    c4874j.a(e11);
                    return;
                }
            case 1:
                C4874j c4874j2 = this.f18375b;
                try {
                    FirebaseAnalytics firebaseAnalytics2 = this.f18376c.f18383a;
                    if (firebaseAnalytics2 == null) {
                        Intrinsics.k("analytics");
                        throw null;
                    }
                    try {
                        X03 = I.O(firebaseAnalytics2.b(), new Ed.d(firebaseAnalytics2, 0));
                    } catch (RuntimeException e12) {
                        M3 m33 = firebaseAnalytics2.f33015a;
                        m33.getClass();
                        m33.c(new B3(m33, "Failed to schedule task for getAppInstanceId", (Object) null));
                        X03 = I.X0(e12);
                    }
                    c4874j2.b(I.J(X03));
                    return;
                } catch (Exception e13) {
                    c4874j2.a(e13);
                    return;
                }
            default:
                l lVar = this.f18376c;
                C4874j c4874j3 = this.f18375b;
                try {
                    FirebaseAnalytics firebaseAnalytics3 = lVar.f18383a;
                    if (firebaseAnalytics3 == null) {
                        Intrinsics.k("analytics");
                        throw null;
                    }
                    M3 m34 = firebaseAnalytics3.f33015a;
                    m34.getClass();
                    m34.c(new C2317u3(m34));
                    c4874j3.b(null);
                    return;
                } catch (Exception e14) {
                    c4874j3.a(e14);
                    return;
                }
        }
    }

    public /* synthetic */ i(C4874j c4874j, l lVar, int i10) {
        this.f18374a = i10;
        this.f18375b = c4874j;
        this.f18376c = lVar;
    }
}
