package com.facebook.login;

import P2.u;
import P4.y;
import Rd.A0;
import Va.i;
import Va.j;
import Va.k;
import Va.l;
import Va.p;
import Va.r;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.fragment.app.N;
import com.facebook.AccessToken;
import com.facebook.AuthenticationToken;
import com.facebook.CustomTabMainActivity;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import com.talabat.R;
import io.sentry.util.g;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import ya.o;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/facebook/login/LoginClient;", "Landroid/os/Parcelable;", "P2/u", "com/google/android/gms/internal/auth/t", "Va/j", "Request", "Result", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes3.dex */
public class LoginClient implements Parcelable {
    public static final Parcelable.Creator<LoginClient> CREATOR = new Va.b(5);

    /* renamed from: a, reason: collision with root package name */
    public LoginMethodHandler[] f26810a;

    /* renamed from: b, reason: collision with root package name */
    public int f26811b;

    /* renamed from: c, reason: collision with root package name */
    public k f26812c;

    /* renamed from: d, reason: collision with root package name */
    public j f26813d;

    /* renamed from: e, reason: collision with root package name */
    public u f26814e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f26815f;

    /* renamed from: g, reason: collision with root package name */
    public Request f26816g;

    /* renamed from: h, reason: collision with root package name */
    public Map f26817h;

    /* renamed from: i, reason: collision with root package name */
    public LinkedHashMap f26818i;

    /* renamed from: j, reason: collision with root package name */
    public l f26819j;

    /* renamed from: k, reason: collision with root package name */
    public int f26820k;

    /* renamed from: l, reason: collision with root package name */
    public int f26821l;

    public final void a(String str, String str2, boolean z5) {
        Map map = this.f26817h;
        if (map == null) {
            map = new HashMap();
        }
        if (this.f26817h == null) {
            this.f26817h = map;
        }
        if (map.containsKey(str) && z5) {
            str2 = map.get(str) + ',' + str2;
        }
        map.put(str, str2);
    }

    public final boolean b() {
        if (this.f26815f) {
            return true;
        }
        N e10 = e();
        if ((e10 == null ? -1 : e10.checkCallingOrSelfPermission("android.permission.INTERNET")) == 0) {
            this.f26815f = true;
            return true;
        }
        N e11 = e();
        String string = e11 == null ? null : e11.getString(R.string.com_facebook_internet_permission_error_title);
        String string2 = e11 != null ? e11.getString(R.string.com_facebook_internet_permission_error_message) : null;
        Request request = this.f26816g;
        ArrayList arrayList = new ArrayList();
        if (string != null) {
            arrayList.add(string);
        }
        if (string2 != null) {
            arrayList.add(string2);
        }
        c(new Result(request, e.ERROR, null, null, TextUtils.join(": ", arrayList), null));
        return false;
    }

    public final void c(Result outcome) {
        LoginClient loginClient;
        Intrinsics.d(outcome, "outcome");
        e eVar = outcome.f26838a;
        LoginMethodHandler f6 = f();
        if (f6 != null) {
            loginClient = this;
            loginClient.h(f6.getF26852f(), eVar.f26864a, outcome.f26841d, outcome.f26842e, f6.f26846a);
        } else {
            loginClient = this;
        }
        Map map = loginClient.f26817h;
        if (map != null) {
            outcome.f26844g = map;
        }
        LinkedHashMap linkedHashMap = loginClient.f26818i;
        if (linkedHashMap != null) {
            outcome.f26845h = linkedHashMap;
        }
        loginClient.f26810a = null;
        loginClient.f26811b = -1;
        loginClient.f26816g = null;
        loginClient.f26817h = null;
        loginClient.f26820k = 0;
        loginClient.f26821l = 0;
        j jVar = loginClient.f26813d;
        if (jVar == null) {
            return;
        }
        k kVar = (k) jVar.f16959b;
        kVar.f16961E = null;
        int i10 = eVar == e.CANCEL ? 0 : -1;
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.facebook.LoginFragment:Result", outcome);
        Intent intent = new Intent();
        intent.putExtras(bundle);
        N activity = kVar.getActivity();
        if (!kVar.isAdded() || activity == null) {
            return;
        }
        activity.setResult(i10, intent);
        activity.finish();
    }

    public final void d(Result outcome) {
        Result result;
        Intrinsics.d(outcome, "outcome");
        AccessToken accessToken = outcome.f26839b;
        if (accessToken != null) {
            Date date = AccessToken.f26711l;
            if (Vb.c.J()) {
                AccessToken y6 = Vb.c.y();
                e eVar = e.ERROR;
                if (y6 != null) {
                    try {
                        if (Intrinsics.areEqual(y6.f26720i, accessToken.f26720i)) {
                            result = new Result(this.f26816g, e.SUCCESS, outcome.f26839b, outcome.f26840c, null, null);
                            c(result);
                            return;
                        }
                    } catch (Exception e10) {
                        Request request = this.f26816g;
                        String message = e10.getMessage();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add("Caught exception");
                        if (message != null) {
                            arrayList.add(message);
                        }
                        c(new Result(request, eVar, null, null, TextUtils.join(": ", arrayList), null));
                        return;
                    }
                }
                Request request2 = this.f26816g;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add("User logged in as different Facebook user.");
                result = new Result(request2, eVar, null, null, TextUtils.join(": ", arrayList2), null);
                c(result);
                return;
            }
        }
        c(outcome);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final N e() {
        k kVar = this.f26812c;
        if (kVar == null) {
            return null;
        }
        return kVar.getActivity();
    }

    public final LoginMethodHandler f() {
        LoginMethodHandler[] loginMethodHandlerArr;
        int i10 = this.f26811b;
        if (i10 < 0 || (loginMethodHandlerArr = this.f26810a) == null) {
            return null;
        }
        return loginMethodHandlerArr[i10];
    }

    public final l g() {
        l lVar = this.f26819j;
        if (lVar != null) {
            String str = lVar.f16966a;
            Request request = this.f26816g;
            if (Intrinsics.areEqual(str, request == null ? null : request.f26825d)) {
                return lVar;
            }
        }
        Context e10 = e();
        if (e10 == null) {
            e10 = o.a();
        }
        Request request2 = this.f26816g;
        l lVar2 = new l(e10, request2 == null ? o.b() : request2.f26825d);
        this.f26819j = lVar2;
        return lVar2;
    }

    public final void h(String str, String str2, String str3, String str4, Map map) {
        Request request = this.f26816g;
        if (request == null) {
            g().c("fb_mobile_login_method_complete", str);
            return;
        }
        l g8 = g();
        String str5 = request.f26826e;
        String str6 = request.m ? "foa_mobile_login_method_complete" : "fb_mobile_login_method_complete";
        ScheduledExecutorService scheduledExecutorService = l.f16965d;
        Bundle b7 = Va.o.b(str5);
        b7.putString("2_result", str2);
        if (str3 != null) {
            b7.putString("5_error_message", str3);
        }
        if (str4 != null) {
            b7.putString("4_error_code", str4);
        }
        if (map != null && !map.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (((String) entry.getKey()) != null) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            b7.putString("6_extras", new JSONObject(linkedHashMap).toString());
        }
        b7.putString("3_method", str);
        g8.f16967b.n(b7, str6);
    }

    public final void i(int i10, int i11, Intent intent) {
        this.f26820k++;
        if (this.f26816g != null) {
            if (intent != null && intent.getBooleanExtra(CustomTabMainActivity.f26758i, false)) {
                j();
                return;
            }
            LoginMethodHandler f6 = f();
            if (f6 != null) {
                if ((f6 instanceof KatanaProxyLoginMethodHandler) && intent == null && this.f26820k < this.f26821l) {
                    return;
                }
                f6.h(i10, i11, intent);
            }
        }
    }

    public final void j() {
        LoginClient loginClient;
        LoginMethodHandler f6 = f();
        if (f6 != null) {
            loginClient = this;
            loginClient.h(f6.getF26852f(), "skipped", null, null, f6.f26846a);
        } else {
            loginClient = this;
        }
        LoginMethodHandler[] loginMethodHandlerArr = loginClient.f26810a;
        while (loginMethodHandlerArr != null) {
            int i10 = loginClient.f26811b;
            if (i10 >= loginMethodHandlerArr.length - 1) {
                break;
            }
            loginClient.f26811b = i10 + 1;
            LoginMethodHandler f10 = f();
            if (f10 != null) {
                if (!(f10 instanceof WebViewLoginMethodHandler) || b()) {
                    Request request = loginClient.f26816g;
                    if (request == null) {
                        continue;
                    } else {
                        String str = request.f26826e;
                        int k10 = f10.k(request);
                        loginClient.f26820k = 0;
                        if (k10 > 0) {
                            l g8 = g();
                            String f26852f = f10.getF26852f();
                            String str2 = request.m ? "foa_mobile_login_method_start" : "fb_mobile_login_method_start";
                            ScheduledExecutorService scheduledExecutorService = l.f16965d;
                            Bundle b7 = Va.o.b(str);
                            b7.putString("3_method", f26852f);
                            g8.f16967b.n(b7, str2);
                            loginClient.f26821l = k10;
                        } else {
                            l g9 = g();
                            String f26852f2 = f10.getF26852f();
                            String str3 = request.m ? "foa_mobile_login_method_not_tried" : "fb_mobile_login_method_not_tried";
                            ScheduledExecutorService scheduledExecutorService2 = l.f16965d;
                            Bundle b8 = Va.o.b(str);
                            b8.putString("3_method", f26852f2);
                            g9.f16967b.n(b8, str3);
                            a("not_tried", f10.getF26852f(), true);
                        }
                        if (k10 > 0) {
                            return;
                        }
                    }
                } else {
                    a("no_internet_permission", "1", false);
                }
            }
        }
        Request request2 = loginClient.f26816g;
        if (request2 != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("Login attempt failed.");
            c(new Result(request2, e.ERROR, null, null, TextUtils.join(": ", arrayList), null));
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i10) {
        Intrinsics.d(dest, "dest");
        dest.writeParcelableArray(this.f26810a, i10);
        dest.writeInt(this.f26811b);
        dest.writeParcelable(this.f26816g, i10);
        y.M0(dest, this.f26817h);
        y.M0(dest, this.f26818i);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/facebook/login/LoginClient$Result;", "Landroid/os/Parcelable;", "com/facebook/login/e", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Result implements Parcelable {
        public static final Parcelable.Creator<Result> CREATOR = new f();

        /* renamed from: a, reason: collision with root package name */
        public final e f26838a;

        /* renamed from: b, reason: collision with root package name */
        public final AccessToken f26839b;

        /* renamed from: c, reason: collision with root package name */
        public final AuthenticationToken f26840c;

        /* renamed from: d, reason: collision with root package name */
        public final String f26841d;

        /* renamed from: e, reason: collision with root package name */
        public final String f26842e;

        /* renamed from: f, reason: collision with root package name */
        public final Request f26843f;

        /* renamed from: g, reason: collision with root package name */
        public Map f26844g;

        /* renamed from: h, reason: collision with root package name */
        public HashMap f26845h;

        public Result(Request request, e eVar, AccessToken accessToken, AuthenticationToken authenticationToken, String str, String str2) {
            this.f26843f = request;
            this.f26839b = accessToken;
            this.f26840c = authenticationToken;
            this.f26841d = str;
            this.f26838a = eVar;
            this.f26842e = str2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i10) {
            Intrinsics.d(dest, "dest");
            dest.writeString(this.f26838a.name());
            dest.writeParcelable(this.f26839b, i10);
            dest.writeParcelable(this.f26840c, i10);
            dest.writeString(this.f26841d);
            dest.writeString(this.f26842e);
            dest.writeParcelable(this.f26843f, i10);
            y.M0(dest, this.f26844g);
            y.M0(dest, this.f26845h);
        }

        public Result(Parcel parcel) {
            String readString = parcel.readString();
            this.f26838a = e.valueOf(readString == null ? UiComponentContainer.RESULT_ERROR : readString);
            this.f26839b = (AccessToken) parcel.readParcelable(AccessToken.class.getClassLoader());
            this.f26840c = (AuthenticationToken) parcel.readParcelable(AuthenticationToken.class.getClassLoader());
            this.f26841d = parcel.readString();
            this.f26842e = parcel.readString();
            this.f26843f = (Request) parcel.readParcelable(Request.class.getClassLoader());
            this.f26844g = y.B0(parcel);
            this.f26845h = y.B0(parcel);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/facebook/login/LoginClient$Request;", "Landroid/os/Parcelable;", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Request implements Parcelable {
        public static final Parcelable.Creator<Request> CREATOR = new d();

        /* renamed from: a, reason: collision with root package name */
        public final i f26822a;

        /* renamed from: b, reason: collision with root package name */
        public Set f26823b;

        /* renamed from: c, reason: collision with root package name */
        public final Va.d f26824c;

        /* renamed from: d, reason: collision with root package name */
        public final String f26825d;

        /* renamed from: e, reason: collision with root package name */
        public final String f26826e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f26827f;

        /* renamed from: g, reason: collision with root package name */
        public final String f26828g;

        /* renamed from: h, reason: collision with root package name */
        public final String f26829h;

        /* renamed from: i, reason: collision with root package name */
        public final String f26830i;

        /* renamed from: j, reason: collision with root package name */
        public String f26831j;

        /* renamed from: k, reason: collision with root package name */
        public boolean f26832k;

        /* renamed from: l, reason: collision with root package name */
        public final r f26833l;
        public boolean m;
        public boolean n;

        /* renamed from: o, reason: collision with root package name */
        public final String f26834o;

        /* renamed from: p, reason: collision with root package name */
        public final String f26835p;

        /* renamed from: q, reason: collision with root package name */
        public final String f26836q;

        /* renamed from: r, reason: collision with root package name */
        public final Va.a f26837r;

        public Request(i iVar, Set set, String str, String str2, String str3, String str4, String str5, Va.a aVar) {
            this.f26822a = iVar;
            this.f26823b = set;
            this.f26824c = Va.d.FRIENDS;
            this.f26829h = "rerequest";
            this.f26825d = str;
            this.f26826e = str2;
            this.f26833l = r.FACEBOOK;
            if (str3 == null || str3.length() == 0) {
                String uuid = UUID.randomUUID().toString();
                Intrinsics.c(uuid, "randomUUID().toString()");
                this.f26834o = uuid;
            } else {
                this.f26834o = str3;
            }
            this.f26835p = str4;
            this.f26836q = str5;
            this.f26837r = aVar;
        }

        /* renamed from: a, reason: from getter */
        public final String getF26826e() {
            return this.f26826e;
        }

        /* renamed from: b, reason: from getter */
        public final i getF26822a() {
            return this.f26822a;
        }

        /* renamed from: c, reason: from getter */
        public final Set getF26823b() {
            return this.f26823b;
        }

        public final boolean d() {
            for (String str : this.f26823b) {
                g gVar = p.f16974c;
                if (str != null && (kotlin.text.p.m1(str, "publish", false) || kotlin.text.p.m1(str, "manage", false) || p.f16975d.contains(str))) {
                    return true;
                }
            }
            return false;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        /* renamed from: e, reason: from getter */
        public final boolean getM() {
            return this.m;
        }

        /* renamed from: f, reason: from getter */
        public final boolean getF26827f() {
            return this.f26827f;
        }

        public final void g() {
            this.m = false;
        }

        public final void h() {
            this.f26831j = null;
        }

        public final void i(boolean z5) {
            this.f26827f = z5;
        }

        public final void j() {
            this.f26832k = false;
        }

        public final void k() {
            this.n = false;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i10) {
            Intrinsics.d(dest, "dest");
            dest.writeString(this.f26822a.name());
            dest.writeStringList(new ArrayList(this.f26823b));
            dest.writeString(this.f26824c.name());
            dest.writeString(this.f26825d);
            dest.writeString(this.f26826e);
            dest.writeByte(this.f26827f ? (byte) 1 : (byte) 0);
            dest.writeString(this.f26828g);
            dest.writeString(this.f26829h);
            dest.writeString(this.f26830i);
            dest.writeString(this.f26831j);
            dest.writeByte(this.f26832k ? (byte) 1 : (byte) 0);
            dest.writeString(this.f26833l.name());
            dest.writeByte(this.m ? (byte) 1 : (byte) 0);
            dest.writeByte(this.n ? (byte) 1 : (byte) 0);
            dest.writeString(this.f26834o);
            dest.writeString(this.f26835p);
            dest.writeString(this.f26836q);
            Va.a aVar = this.f26837r;
            dest.writeString(aVar == null ? null : aVar.name());
        }

        public Request(Parcel parcel) {
            Va.d dVar;
            r rVar;
            String readString = parcel.readString();
            A0.J(readString, "loginBehavior");
            this.f26822a = i.valueOf(readString);
            ArrayList arrayList = new ArrayList();
            parcel.readStringList(arrayList);
            this.f26823b = new HashSet(arrayList);
            String readString2 = parcel.readString();
            if (readString2 != null) {
                dVar = Va.d.valueOf(readString2);
            } else {
                dVar = Va.d.NONE;
            }
            this.f26824c = dVar;
            String readString3 = parcel.readString();
            A0.J(readString3, "applicationId");
            this.f26825d = readString3;
            String readString4 = parcel.readString();
            A0.J(readString4, "authId");
            this.f26826e = readString4;
            this.f26827f = parcel.readByte() != 0;
            this.f26828g = parcel.readString();
            String readString5 = parcel.readString();
            A0.J(readString5, "authType");
            this.f26829h = readString5;
            this.f26830i = parcel.readString();
            this.f26831j = parcel.readString();
            this.f26832k = parcel.readByte() != 0;
            String readString6 = parcel.readString();
            if (readString6 != null) {
                rVar = r.valueOf(readString6);
            } else {
                rVar = r.FACEBOOK;
            }
            this.f26833l = rVar;
            this.m = parcel.readByte() != 0;
            this.n = parcel.readByte() != 0;
            String readString7 = parcel.readString();
            A0.J(readString7, "nonce");
            this.f26834o = readString7;
            this.f26835p = parcel.readString();
            this.f26836q = parcel.readString();
            String readString8 = parcel.readString();
            this.f26837r = readString8 == null ? null : Va.a.valueOf(readString8);
        }
    }
}
