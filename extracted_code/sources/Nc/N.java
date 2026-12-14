package nc;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.tasks.OnFailureListener;

/* loaded from: classes.dex */
public final /* synthetic */ class N implements OnFailureListener {

    /* renamed from: a, reason: collision with root package name */
    public long f52393a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f52394b;

    public /* synthetic */ N(O o3, long j10) {
        this.f52394b = o3;
        this.f52393a = j10;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public /* synthetic */ void onFailure(Exception exc) {
        O o3 = (O) this.f52394b;
        o3.f52399c.set(this.f52393a);
    }

    public N(Clock clock) {
        Preconditions.checkNotNull(clock);
        this.f52394b = clock;
    }
}
