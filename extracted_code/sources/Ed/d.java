package Ed;

import com.google.android.gms.internal.measurement.BinderC2118a3;
import com.google.android.gms.internal.measurement.C2367z3;
import com.google.android.gms.internal.measurement.M3;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Objects;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public final class d implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4238a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FirebaseAnalytics f4239b;

    public d(FirebaseAnalytics firebaseAnalytics, int i10) {
        this.f4238a = i10;
        switch (i10) {
            case 1:
                Objects.requireNonNull(firebaseAnalytics);
                this.f4239b = firebaseAnalytics;
                break;
            default:
                Objects.requireNonNull(firebaseAnalytics);
                this.f4239b = firebaseAnalytics;
                break;
        }
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f4238a) {
            case 0:
                M3 m32 = this.f4239b.f33015a;
                m32.getClass();
                BinderC2118a3 binderC2118a3 = new BinderC2118a3();
                m32.c(new C2367z3(m32, binderC2118a3, 5));
                return binderC2118a3.F0(120000L);
            default:
                M3 m33 = this.f4239b.f33015a;
                m33.getClass();
                BinderC2118a3 binderC2118a32 = new BinderC2118a3();
                m33.c(new C2367z3(m33, binderC2118a32, 6));
                return binderC2118a32.G0(120000L);
        }
    }
}
