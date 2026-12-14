package v;

import android.net.Uri;
import android.os.Bundle;

/* renamed from: v.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC5013e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56512a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Uri f56513b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f56514c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f56515d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f56516e;

    public RunnableC5013e(g gVar, int i10, Uri uri, boolean z5, Bundle bundle) {
        this.f56516e = gVar;
        this.f56512a = i10;
        this.f56513b = uri;
        this.f56514c = z5;
        this.f56515d = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f56516e.f56525b.onRelationshipValidationResult(this.f56512a, this.f56513b, this.f56514c, this.f56515d);
    }
}
