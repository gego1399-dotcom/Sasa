package androidx.lifecycle;

/* loaded from: classes.dex */
public final class C implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ G f21655a;

    public C(G g8) {
        this.f21655a = g8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        synchronized (this.f21655a.mDataLock) {
            obj = this.f21655a.mPendingData;
            this.f21655a.mPendingData = G.NOT_SET;
        }
        this.f21655a.setValue(obj);
    }
}
