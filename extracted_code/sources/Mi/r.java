package mi;

import android.webkit.DownloadListener;

/* loaded from: classes4.dex */
public final class r implements DownloadListener {

    /* renamed from: a, reason: collision with root package name */
    public final C4310s f52056a;

    public r(C4310s c4310s) {
        this.f52056a = c4310s;
    }

    @Override // android.webkit.DownloadListener
    public final void onDownloadStart(String str, String str2, String str3, String str4, long j10) {
        this.f52056a.f51959a.k(new io.sentry.android.replay.capture.e(this, str, str2, str3, str4, j10));
    }
}
