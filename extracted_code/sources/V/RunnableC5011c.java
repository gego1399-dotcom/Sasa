package v;

import android.os.Bundle;

/* renamed from: v.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC5011c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56505a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bundle f56506b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f56507c;

    public /* synthetic */ RunnableC5011c(int i10, Bundle bundle, g gVar) {
        this.f56505a = i10;
        this.f56507c = gVar;
        this.f56506b = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f56505a) {
            case 0:
                this.f56507c.f56525b.onUnminimized(this.f56506b);
                break;
            case 1:
                this.f56507c.f56525b.onMessageChannelReady(this.f56506b);
                break;
            case 2:
                this.f56507c.f56525b.onWarmupCompleted(this.f56506b);
                break;
            default:
                this.f56507c.f56525b.onMinimized(this.f56506b);
                break;
        }
    }
}
