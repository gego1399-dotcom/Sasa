package io.sentry.android.replay.screenshot;

import kotlin.Unit;

/* loaded from: classes4.dex */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48878a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f48879b;

    public /* synthetic */ d(i iVar, int i10) {
        this.f48878a = i10;
        this.f48879b = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f48878a) {
            case 0:
                i iVar = this.f48879b;
                if (!iVar.f48910h.isRecycled()) {
                    synchronized (iVar.f48910h) {
                        try {
                            if (!iVar.f48910h.isRecycled()) {
                                iVar.f48910h.recycle();
                            }
                            Unit unit = Unit.INSTANCE;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                iVar.f48913k.close();
                return;
            default:
                i iVar2 = this.f48879b;
                try {
                    iVar2.f48903a.onScreenshotRecorded(iVar2.f48910h);
                    return;
                } finally {
                    iVar2.h();
                }
        }
    }
}
