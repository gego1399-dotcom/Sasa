package nc;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.zzr;
import java.util.concurrent.Callable;

/* renamed from: nc.m0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class CallableC4402m0 implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52747a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zzr f52748b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bundle f52749c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BinderC4405n0 f52750d;

    public /* synthetic */ CallableC4402m0(BinderC4405n0 binderC4405n0, zzr zzrVar, Bundle bundle, int i10) {
        this.f52747a = i10;
        this.f52748b = zzrVar;
        this.f52749c = bundle;
        this.f52750d = binderC4405n0;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        switch (this.f52747a) {
            case 0:
                BinderC4405n0 binderC4405n0 = this.f52750d;
                binderC4405n0.f52753a.W();
                return binderC4405n0.f52753a.e0(this.f52749c, this.f52748b);
            default:
                BinderC4405n0 binderC4405n02 = this.f52750d;
                binderC4405n02.f52753a.W();
                return binderC4405n02.f52753a.e0(this.f52749c, this.f52748b);
        }
    }
}
