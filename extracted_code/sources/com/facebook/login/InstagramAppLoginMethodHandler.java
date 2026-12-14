package com.facebook.login;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ya.EnumC5330d;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/facebook/login/InstagramAppLoginMethodHandler;", "Lcom/facebook/login/NativeAppLoginMethodHandler;", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes3.dex */
public final class InstagramAppLoginMethodHandler extends NativeAppLoginMethodHandler {
    public static final Parcelable.Creator<InstagramAppLoginMethodHandler> CREATOR = new Va.b(3);

    /* renamed from: d, reason: collision with root package name */
    public final String f26807d;

    /* renamed from: e, reason: collision with root package name */
    public final EnumC5330d f26808e;

    public InstagramAppLoginMethodHandler(LoginClient loginClient) {
        super(loginClient);
        this.f26807d = "instagram_login";
        this.f26808e = EnumC5330d.INSTAGRAM_APPLICATION_WEB;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.facebook.login.LoginMethodHandler
    /* renamed from: e, reason: from getter */
    public final String getF26807d() {
        return this.f26807d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0095, code lost:
    
        if (Na.AbstractC0618n.a(r2, r3) == false) goto L18;
     */
    @Override // com.facebook.login.LoginMethodHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int k(com.facebook.login.LoginClient.Request r22) {
        /*
            r21 = this;
            r0 = r21
            r1 = r22
            java.lang.String r2 = "request"
            kotlin.jvm.internal.Intrinsics.d(r1, r2)
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r3 = "init"
            long r4 = java.lang.System.currentTimeMillis()     // Catch: org.json.JSONException -> L17
            r2.put(r3, r4)     // Catch: org.json.JSONException -> L17
        L17:
            java.lang.String r9 = r2.toString()
            java.lang.String r2 = "e2e.toString()"
            kotlin.jvm.internal.Intrinsics.c(r9, r2)
            java.util.ArrayList r2 = Na.H.f10607a
            com.facebook.login.LoginClient r2 = r0.d()
            androidx.fragment.app.N r2 = r2.e()
            if (r2 != 0) goto L30
            android.content.Context r2 = ya.o.a()
        L30:
            java.lang.String r7 = r1.f26825d
            java.util.Set r3 = r1.f26823b
            r8 = r3
            java.util.Collection r8 = (java.util.Collection) r8
            boolean r10 = r1.d()
            Va.d r3 = r1.f26824c
            if (r3 != 0) goto L41
            Va.d r3 = Va.d.NONE
        L41:
            r11 = r3
            java.lang.String r3 = r1.f26826e
            java.lang.String r12 = r0.c(r3)
            java.lang.String r13 = r1.f26829h
            java.lang.String r15 = r1.f26831j
            boolean r3 = r1.f26832k
            boolean r4 = r1.m
            boolean r1 = r1.n
            java.lang.String r5 = "applicationId"
            kotlin.jvm.internal.Intrinsics.d(r7, r5)
            java.lang.String r5 = "permissions"
            kotlin.jvm.internal.Intrinsics.d(r8, r5)
            java.lang.String r5 = "authType"
            kotlin.jvm.internal.Intrinsics.d(r13, r5)
            Na.F r6 = new Na.F
            r6.<init>()
            java.util.ArrayList r5 = Na.H.f10607a
            Va.r r17 = Va.r.INSTAGRAM
            java.lang.String r20 = ""
            r14 = 0
            r19 = r1
            r16 = r3
            r18 = r4
            android.content.Intent r1 = Na.H.b(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            if (r1 != 0) goto L7a
            goto L97
        L7a:
            android.content.pm.PackageManager r3 = r2.getPackageManager()
            r4 = 0
            android.content.pm.ResolveInfo r3 = r3.resolveActivity(r1, r4)
            if (r3 != 0) goto L86
            goto L97
        L86:
            java.util.HashSet r4 = Na.AbstractC0618n.f10675a
            android.content.pm.ActivityInfo r3 = r3.activityInfo
            java.lang.String r3 = r3.packageName
            java.lang.String r4 = "resolveInfo.activityInfo.packageName"
            kotlin.jvm.internal.Intrinsics.c(r3, r4)
            boolean r2 = Na.AbstractC0618n.a(r2, r3)
            if (r2 != 0) goto L98
        L97:
            r1 = 0
        L98:
            java.lang.String r2 = "e2e"
            r0.a(r2, r9)
            Na.g r2 = Na.EnumC0611g.Login
            r2.a()
            boolean r1 = r0.p(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.login.InstagramAppLoginMethodHandler.k(com.facebook.login.LoginClient$Request):int");
    }

    @Override // com.facebook.login.NativeAppLoginMethodHandler
    /* renamed from: m, reason: from getter */
    public final EnumC5330d getF26808e() {
        return this.f26808e;
    }

    @Override // com.facebook.login.LoginMethodHandler, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i10) {
        Intrinsics.d(dest, "dest");
        super.writeToParcel(dest, i10);
    }

    public InstagramAppLoginMethodHandler(Parcel parcel) {
        super(parcel);
        this.f26807d = "instagram_login";
        this.f26808e = EnumC5330d.INSTAGRAM_APPLICATION_WEB;
    }
}
