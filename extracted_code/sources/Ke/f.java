package Ke;

import He.C0420a;
import He.C0421b;
import android.net.Uri;
import com.adjust.sdk.Constants;
import com.checkout.components.wallet.BuildConfig;
import java.net.URL;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final C0421b f9152a;

    /* renamed from: b, reason: collision with root package name */
    public final Aj.k f9153b;

    public f(C0421b appInfo, Aj.k blockingDispatcher) {
        Intrinsics.d(appInfo, "appInfo");
        Intrinsics.d(blockingDispatcher, "blockingDispatcher");
        this.f9152a = appInfo;
        this.f9153b = blockingDispatcher;
    }

    public static final URL a(f fVar) {
        fVar.getClass();
        Uri.Builder appendPath = new Uri.Builder().scheme(Constants.SCHEME).authority("firebase-settings.crashlytics.com").appendPath("spi").appendPath(com.huawei.hms.feature.dynamic.b.f34007t).appendPath("platforms").appendPath(BuildConfig.PLATFORM_TYPE).appendPath("gmp");
        C0421b c0421b = fVar.f9152a;
        Uri.Builder appendPath2 = appendPath.appendPath(c0421b.f6392a).appendPath("settings");
        C0420a c0420a = c0421b.f6393b;
        return new URL(appendPath2.appendQueryParameter("build_version", c0420a.f6386c).appendQueryParameter("display_version", c0420a.f6385b).build().toString());
    }
}
