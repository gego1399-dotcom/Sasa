package v;

import android.os.Bundle;

/* renamed from: v.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC5012d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56508a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f56509b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bundle f56510c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f56511d;

    public /* synthetic */ RunnableC5012d(g gVar, String str, Bundle bundle, int i10) {
        this.f56508a = i10;
        this.f56511d = gVar;
        this.f56509b = str;
        this.f56510c = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f56508a) {
            case 0:
                this.f56511d.f56525b.extraCallback(this.f56509b, this.f56510c);
                break;
            default:
                this.f56511d.f56525b.onPostMessage(this.f56509b, this.f56510c);
                break;
        }
    }
}
