package v;

import android.os.Bundle;

/* renamed from: v.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC5014f implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56517a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f56518b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f56519c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f56520d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f56521e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bundle f56522f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g f56523g;

    public RunnableC5014f(g gVar, int i10, int i11, int i12, int i13, int i14, Bundle bundle) {
        this.f56523g = gVar;
        this.f56517a = i10;
        this.f56518b = i11;
        this.f56519c = i12;
        this.f56520d = i13;
        this.f56521e = i14;
        this.f56522f = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f56523g.f56525b.onActivityLayout(this.f56517a, this.f56518b, this.f56519c, this.f56520d, this.f56521e, this.f56522f);
    }
}
