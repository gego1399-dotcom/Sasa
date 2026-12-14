package sh;

import O4.C0650q;
import Oh.b;
import Rh.p;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.play.core.review.ReviewInfo;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.d;
import io.sentry.android.core.w0;

/* renamed from: sh.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C4804a implements b, d, Ph.a {

    /* renamed from: a, reason: collision with root package name */
    public MethodChannel f54886a;

    /* renamed from: b, reason: collision with root package name */
    public Context f54887b;

    /* renamed from: c, reason: collision with root package name */
    public Activity f54888c;

    /* renamed from: d, reason: collision with root package name */
    public ReviewInfo f54889d;

    public final boolean a(io.flutter.plugin.common.a aVar) {
        if (this.f54887b == null) {
            Log.e("InAppReviewPlugin", "noContextOrActivity: Android context not available");
            aVar.error(UiComponentContainer.RESULT_ERROR, "Android context not available", null);
            return true;
        }
        if (this.f54888c != null) {
            return false;
        }
        Log.e("InAppReviewPlugin", "noContextOrActivity: Android activity not available");
        aVar.error(UiComponentContainer.RESULT_ERROR, "Android activity not available", null);
        return true;
    }

    @Override // Ph.a
    public final void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        this.f54888c = activityPluginBinding.getActivity();
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        MethodChannel methodChannel = new MethodChannel(flutterPlugin$FlutterPluginBinding.f47278c, "dev.britannio.in_app_review");
        this.f54886a = methodChannel;
        methodChannel.b(this);
        this.f54887b = flutterPlugin$FlutterPluginBinding.f47276a;
    }

    @Override // Ph.a
    public final void onDetachedFromActivity() {
        this.f54888c = null;
    }

    @Override // Ph.a
    public final void onDetachedFromActivityForConfigChanges() {
        this.f54888c = null;
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        this.f54886a.b(null);
        this.f54887b = null;
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        String str = methodCall.f47337a;
        str.getClass();
        switch (str) {
            case "openStoreListing":
                io.flutter.plugin.common.a aVar = (io.flutter.plugin.common.a) result;
                if (!a(aVar)) {
                    this.f54888c.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + this.f54887b.getPackageName())));
                    aVar.success(null);
                    break;
                }
                break;
            case "isAvailable":
                Context context = this.f54887b;
                if (context != null) {
                    if (this.f54888c != null) {
                        try {
                            if (Build.VERSION.SDK_INT >= 33) {
                                context.getPackageManager().getPackageInfo("com.android.vending", PackageManager.PackageInfoFlags.of(0L));
                            } else {
                                context.getPackageManager().getPackageInfo("com.android.vending", 0);
                            }
                            if (GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(this.f54887b) == 0) {
                                io.flutter.plugin.common.a aVar2 = (io.flutter.plugin.common.a) result;
                                if (!a(aVar2)) {
                                    kc.d.r(this.f54887b).b().c(new w0(11, this, aVar2));
                                    break;
                                }
                            }
                        } catch (PackageManager.NameNotFoundException unused) {
                        }
                        Log.w("InAppReviewPlugin", "isAvailable: The Play Store must be installed, Play Services must be available and Android 5 or later must be used");
                        ((io.flutter.plugin.common.a) result).success(Boolean.FALSE);
                        break;
                    } else {
                        Log.e("InAppReviewPlugin", "noContextOrActivity: Android activity not available");
                    }
                } else {
                    Log.e("InAppReviewPlugin", "noContextOrActivity: Android context not available");
                }
                ((io.flutter.plugin.common.a) result).success(Boolean.FALSE);
                break;
            case "requestReview":
                io.flutter.plugin.common.a aVar3 = (io.flutter.plugin.common.a) result;
                if (!a(aVar3)) {
                    com.google.android.play.core.review.b r5 = kc.d.r(this.f54887b);
                    ReviewInfo reviewInfo = this.f54889d;
                    if (reviewInfo == null) {
                        r5.b().c(new C0650q(this, aVar3, r5, 12));
                        break;
                    } else if (!a(aVar3)) {
                        r5.a(this.f54888c, reviewInfo).c(new p(aVar3, 2));
                        break;
                    }
                }
                break;
            default:
                ((io.flutter.plugin.common.a) result).notImplemented();
                break;
        }
    }

    @Override // Ph.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        onAttachedToActivity(activityPluginBinding);
    }
}
