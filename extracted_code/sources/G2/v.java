package G2;

import android.os.ConditionVariable;

/* loaded from: classes3.dex */
public final class v extends Thread {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ConditionVariable f5535a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f5536b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(w wVar, ConditionVariable conditionVariable) {
        super("ExoPlayer:SimpleCacheInit");
        this.f5536b = wVar;
        this.f5535a = conditionVariable;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        synchronized (this.f5536b) {
            this.f5535a.open();
            w.a(this.f5536b);
            this.f5536b.f5539b.getClass();
        }
    }
}
