package io.sentry.android.ndk;

import io.sentry.ndk.NativeScope;

/* loaded from: classes4.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48709a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f48710b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f48711c;

    public /* synthetic */ b(c cVar, String str, int i10) {
        this.f48709a = i10;
        this.f48710b = cVar;
        this.f48711c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f48709a) {
            case 0:
                this.f48710b.f48713b.getClass();
                NativeScope.nativeRemoveTag(this.f48711c);
                break;
            default:
                this.f48710b.f48713b.getClass();
                NativeScope.nativeRemoveExtra(this.f48711c);
                break;
        }
    }
}
