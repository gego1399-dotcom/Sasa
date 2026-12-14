package kh;

import Va.i;
import Va.p;
import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import com.facebook.AccessToken;
import g0.AbstractC3328c;
import h1.AbstractC3533l;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.Date;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import nc.C4421w;
import qj.AbstractC4667a;
import r0.m;
import ya.C5329c;
import ya.v;

/* loaded from: classes.dex */
public class d implements Oh.b, io.flutter.plugin.common.d, Ph.a {

    /* renamed from: a, reason: collision with root package name */
    public final b f50710a = new b();

    /* renamed from: b, reason: collision with root package name */
    public ActivityPluginBinding f50711b;

    /* renamed from: c, reason: collision with root package name */
    public MethodChannel f50712c;

    @Override // Ph.a
    public final void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        this.f50711b = activityPluginBinding;
        activityPluginBinding.d(this.f50710a.f50707b);
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        MethodChannel methodChannel = new MethodChannel(flutterPlugin$FlutterPluginBinding.f47278c, "com.talabat.sign_in_with_facebook");
        this.f50712c = methodChannel;
        methodChannel.b(this);
    }

    @Override // Ph.a
    public final void onDetachedFromActivity() {
        this.f50711b.b(this.f50710a.f50707b);
        this.f50711b = null;
    }

    @Override // Ph.a
    public final void onDetachedFromActivityForConfigChanges() {
        this.f50711b.b(this.f50710a.f50707b);
        this.f50711b = null;
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        this.f50712c.b(null);
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        i loginBehavior;
        int b7 = AbstractC3533l.b(methodCall.f47337a);
        if (b7 == 0) {
            ((io.flutter.plugin.common.a) result).notImplemented();
            return;
        }
        int d7 = AbstractC3328c.d(b7);
        C4421w c4421w = C5329c.f58398f;
        b bVar = this.f50710a;
        if (d7 != 0) {
            if (d7 == 1) {
                String str = (String) methodCall.a("fields");
                bVar.getClass();
                Date date = AccessToken.f26711l;
                AccessToken y6 = Vb.c.y();
                C4046a c4046a = new C4046a((io.flutter.plugin.common.a) result);
                String str2 = v.f58450j;
                v vVar = new v(y6, "me", null, null, new Ta.b(2, c4046a));
                Bundle bundle = new Bundle();
                bundle.putString("fields", str);
                vVar.f58456d = bundle;
                vVar.d();
                return;
            }
            if (d7 != 2) {
                ((io.flutter.plugin.common.a) result).notImplemented();
                return;
            }
            bVar.getClass();
            Date date2 = AccessToken.f26711l;
            if (Vb.c.y() != null) {
                p pVar = bVar.f50706a;
                pVar.getClass();
                c4421w.a().c(null, true);
                AbstractC4667a.d(null);
                m.m();
                SharedPreferences.Editor edit = pVar.f16979b.edit();
                edit.putBoolean("express_login_allowed", false);
                edit.apply();
            }
            ((io.flutter.plugin.common.a) result).success(null);
            return;
        }
        List list = (List) methodCall.a("permissions");
        String str3 = (String) methodCall.a("loginBehavior");
        bVar.getClass();
        p pVar2 = bVar.f50706a;
        try {
            loginBehavior = i.valueOf(str3);
        } catch (IllegalArgumentException unused) {
            loginBehavior = i.NATIVE_WITH_FALLBACK;
        }
        pVar2.getClass();
        Intrinsics.d(loginBehavior, "loginBehavior");
        pVar2.f16978a = loginBehavior;
        Activity activity = this.f50711b.getActivity();
        Date date3 = AccessToken.f26711l;
        if (Vb.c.y() != null) {
            try {
                pVar2.getClass();
                c4421w.a().c(null, true);
                AbstractC4667a.d(null);
                m.m();
                SharedPreferences.Editor edit2 = pVar2.f16979b.edit();
                edit2.putBoolean("express_login_allowed", false);
                edit2.apply();
            } catch (Exception e10) {
                ((io.flutter.plugin.common.a) result).error("FAILED", e10.getMessage(), null);
            }
        }
        c cVar = bVar.f50707b;
        if (cVar.f50709b != null) {
            io.flutter.plugin.common.a aVar = (io.flutter.plugin.common.a) result;
            aVar.error("OPERATION_IN_PROGRESS", "The method login was called while another Facebook operation was in progress.", null);
            aVar.error("FAILED", "No result returned", null);
        } else {
            io.flutter.plugin.common.a aVar2 = (io.flutter.plugin.common.a) result;
            cVar.f50709b = aVar2;
            try {
                pVar2.b(activity, list);
            } catch (Exception e11) {
                aVar2.error("FAILED", e11.getMessage(), null);
            }
        }
    }

    @Override // Ph.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        this.f50711b = activityPluginBinding;
        activityPluginBinding.d(this.f50710a.f50707b);
    }
}
