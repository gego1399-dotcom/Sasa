package Va;

import Na.AbstractC0613i;
import Na.C0612h;
import Na.EnumC0611g;
import Na.InterfaceC0610f;
import P2.u;
import Rd.A0;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import com.facebook.AccessToken;
import com.facebook.FacebookActivity;
import com.facebook.login.LoginClient;
import com.google.android.gms.internal.auth.AbstractC2083t;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import i.InterfaceC3622i;
import io.sentry.SentryBaseEvent;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: c, reason: collision with root package name */
    public static final io.sentry.util.g f16974c = new io.sentry.util.g(6);

    /* renamed from: d, reason: collision with root package name */
    public static final Set f16975d = ArraysKt.o0(new String[]{"ads_management", "create_event", "rsvp_event"});

    /* renamed from: e, reason: collision with root package name */
    public static final String f16976e;

    /* renamed from: f, reason: collision with root package name */
    public static volatile p f16977f;

    /* renamed from: a, reason: collision with root package name */
    public i f16978a = i.NATIVE_WITH_FALLBACK;

    /* renamed from: b, reason: collision with root package name */
    public final SharedPreferences f16979b;

    static {
        String cls = p.class.toString();
        Intrinsics.c(cls, "LoginManager::class.java.toString()");
        f16976e = cls;
    }

    public p() {
        A0.R();
        SharedPreferences sharedPreferences = ya.o.a().getSharedPreferences("com.facebook.loginManager", 0);
        Intrinsics.c(sharedPreferences, "getApplicationContext().getSharedPreferences(PREFERENCE_LOGIN_MANAGER, Context.MODE_PRIVATE)");
        this.f16979b = sharedPreferences;
        if (!ya.o.f58441k || AbstractC0613i.c() == null) {
            return;
        }
        v.h.a(ya.o.a(), "com.android.chrome", new c());
        v.h.b(ya.o.a(), ya.o.a().getPackageName());
    }

    public static void a(Activity activity, com.facebook.login.e eVar, Map map, ya.i iVar, boolean z5, LoginClient.Request request) {
        l c2 = o.f16972a.c(activity);
        if (c2 == null) {
            return;
        }
        if (request == null) {
            c2.c("fb_mobile_login_complete", "");
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("try_login_activity", z5 ? "1" : "0");
        c2.a(request.getF26826e(), hashMap, eVar, map, iVar, request.getM() ? "foa_mobile_login_complete" : "fb_mobile_login_complete");
    }

    public final void b(Activity activity, List list) {
        String w6;
        Intrinsics.d(activity, "activity");
        com.google.android.gms.auth.api.signin.internal.i iVar = new com.google.android.gms.auth.api.signin.internal.i((Collection) list);
        if (activity instanceof InterfaceC3622i) {
            Log.w(f16976e, "You're calling logging in Facebook with an activity supports androidx activity result APIs. Please follow our document to upgrade to new APIs to avoid overriding onActivityResult().");
        }
        a aVar = a.f16921a;
        try {
            w6 = AbstractC2205j0.u(iVar.w());
        } catch (ya.i unused) {
            aVar = a.f16922b;
            w6 = iVar.w();
        }
        a aVar2 = aVar;
        String str = w6;
        i iVar2 = this.f16978a;
        Set K02 = CollectionsKt.K0(iVar.E());
        String b7 = ya.o.b();
        String uuid = UUID.randomUUID().toString();
        Intrinsics.c(uuid, "randomUUID().toString()");
        LoginClient.Request request = new LoginClient.Request(iVar2, K02, b7, uuid, iVar.C(), iVar.w(), str, aVar2);
        Date date = AccessToken.f26711l;
        request.i(Vb.c.J());
        request.h();
        request.j();
        request.g();
        request.k();
        u uVar = new u(activity);
        l c2 = o.f16972a.c(uVar.S());
        if (c2 != null) {
            c2.b(request, request.getM() ? "foa_mobile_login_start" : "fb_mobile_login_start");
        }
        W4.f fVar = C0612h.f10662b;
        int a2 = EnumC0611g.Login.a();
        InterfaceC0610f interfaceC0610f = new InterfaceC0610f() { // from class: Va.n
            @Override // Na.InterfaceC0610f
            public final void a(int i10, Intent intent) {
                p this$0 = p.this;
                Intrinsics.d(this$0, "this$0");
                this$0.c(i10, intent, null);
            }
        };
        synchronized (fVar) {
            HashMap hashMap = C0612h.f10663c;
            if (!hashMap.containsKey(Integer.valueOf(a2))) {
                hashMap.put(Integer.valueOf(a2), interfaceC0610f);
            }
        }
        Intent intent = new Intent();
        intent.setClass(ya.o.a(), FacebookActivity.class);
        intent.setAction(request.getF26822a().toString());
        Bundle bundle = new Bundle();
        bundle.putParcelable(SentryBaseEvent.JsonKeys.REQUEST, request);
        intent.putExtra("com.facebook.LoginFragment:Request", bundle);
        if (ya.o.a().getPackageManager().resolveActivity(intent, 0) != null) {
            try {
                uVar.X(intent, AbstractC2083t.x());
                return;
            } catch (ActivityNotFoundException unused2) {
            }
        }
        ya.i iVar3 = new ya.i("Log in attempt failed: FacebookActivity could not be started. Please make sure you added FacebookActivity to the AndroidManifest.");
        a(uVar.S(), com.facebook.login.e.ERROR, null, iVar3, false, request);
        throw iVar3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0060 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.facebook.AuthenticationToken] */
    /* JADX WARN: Type inference failed for: r9v3, types: [com.facebook.AuthenticationToken] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(int r11, android.content.Intent r12, kh.c r13) {
        /*
            Method dump skipped, instructions count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Va.p.c(int, android.content.Intent, kh.c):void");
    }
}
