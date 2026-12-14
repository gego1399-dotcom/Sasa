package g6;

import android.net.Uri;
import com.braze.ui.banners.listeners.DefaultBannerWebViewClientListener;
import com.braze.ui.inappmessage.listeners.DefaultInAppMessageWebViewClientListener;
import kotlin.jvm.functions.Function0;

/* renamed from: g6.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3355b implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45211a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Uri f45212b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f45213c;

    public /* synthetic */ C3355b(Uri uri, String str, int i10) {
        this.f45211a = i10;
        this.f45212b = uri;
        this.f45213c = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String onOtherUrlAction$lambda$4;
        String onOtherUrlAction$lambda$9;
        switch (this.f45211a) {
            case 0:
                return com.braze.triggers.managers.b.a(this.f45212b, this.f45213c);
            case 1:
                onOtherUrlAction$lambda$4 = DefaultBannerWebViewClientListener.onOtherUrlAction$lambda$4(this.f45212b, this.f45213c);
                return onOtherUrlAction$lambda$4;
            default:
                onOtherUrlAction$lambda$9 = DefaultInAppMessageWebViewClientListener.onOtherUrlAction$lambda$9(this.f45212b, this.f45213c);
                return onOtherUrlAction$lambda$9;
        }
    }
}
