package Od;

import android.os.Bundle;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public final class k implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f11322a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f11323b;

    public k(l lVar, long j10) {
        this.f11323b = lVar;
        this.f11322a = j10;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Bundle bundle = new Bundle();
        bundle.putInt("fatal", 1);
        bundle.putLong("timestamp", this.f11322a);
        this.f11323b.f11335k.v(bundle);
        return null;
    }
}
