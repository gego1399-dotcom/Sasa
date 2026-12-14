package com.facebook.login;

import Va.k;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.facebook.login.LoginClient;
import com.google.android.gms.internal.auth.AbstractC2093y;
import i.AbstractC3615b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ya.EnumC5330d;
import ya.i;
import ya.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/facebook/login/NativeAppLoginMethodHandler;", "Lcom/facebook/login/LoginMethodHandler;", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes3.dex */
public abstract class NativeAppLoginMethodHandler extends LoginMethodHandler {

    /* renamed from: c, reason: collision with root package name */
    public final EnumC5330d f26848c;

    public NativeAppLoginMethodHandler(Parcel parcel) {
        super(parcel);
        this.f26848c = EnumC5330d.FACEBOOK_APPLICATION_WEB;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008b  */
    @Override // com.facebook.login.LoginMethodHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean h(int r11, int r12, android.content.Intent r13) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.login.NativeAppLoginMethodHandler.h(int, int, android.content.Intent):boolean");
    }

    public final void l(LoginClient.Result result) {
        if (result != null) {
            d().d(result);
        } else {
            d().j();
        }
    }

    /* renamed from: m, reason: from getter */
    public EnumC5330d getF26848c() {
        return this.f26848c;
    }

    public final void n(LoginClient.Request request, String str, String str2, String str3) {
        if (str != null && Intrinsics.areEqual(str, "logged_out")) {
            CustomTabLoginMethodHandler.f26780i = true;
            l(null);
            return;
        }
        if (CollectionsKt.D(CollectionsKt.listOf("service_disabled", "AndroidAuthKillSwitchException"), str)) {
            l(null);
            return;
        }
        if (CollectionsKt.D(CollectionsKt.listOf("access_denied", "OAuthAccessDeniedException"), str)) {
            l(new LoginClient.Result(request, e.CANCEL, null, null, null, null));
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            arrayList.add(str);
        }
        if (str2 != null) {
            arrayList.add(str2);
        }
        l(new LoginClient.Result(request, e.ERROR, null, null, TextUtils.join(": ", arrayList), str3));
    }

    public final void o(LoginClient.Request request, Bundle bundle) {
        try {
            l(new LoginClient.Result(request, e.SUCCESS, AbstractC2093y.o(request.f26823b, bundle, getF26848c(), request.f26825d), AbstractC2093y.p(bundle, request.f26834o), null, null));
        } catch (i e10) {
            String message = e10.getMessage();
            ArrayList arrayList = new ArrayList();
            if (message != null) {
                arrayList.add(message);
            }
            l(new LoginClient.Result(request, e.ERROR, null, null, TextUtils.join(": ", arrayList), null));
        }
    }

    public final boolean p(Intent intent) {
        if (intent == null) {
            return false;
        }
        List<ResolveInfo> queryIntentActivities = o.a().getPackageManager().queryIntentActivities(intent, 65536);
        Intrinsics.c(queryIntentActivities, "FacebookSdk.getApplicationContext()\n            .packageManager\n            .queryIntentActivities(intent, PackageManager.MATCH_DEFAULT_ONLY)");
        if (queryIntentActivities.isEmpty()) {
            return false;
        }
        k kVar = d().f26812c;
        Unit unit = null;
        if (kVar == null) {
            kVar = null;
        }
        if (kVar != null) {
            AbstractC3615b abstractC3615b = kVar.f16963G;
            if (abstractC3615b == null) {
                Intrinsics.k("launcher");
                throw null;
            }
            abstractC3615b.a(intent);
            unit = Unit.INSTANCE;
        }
        return unit != null;
    }

    public NativeAppLoginMethodHandler(LoginClient loginClient) {
        this.f26847b = loginClient;
        this.f26848c = EnumC5330d.FACEBOOK_APPLICATION_WEB;
    }
}
