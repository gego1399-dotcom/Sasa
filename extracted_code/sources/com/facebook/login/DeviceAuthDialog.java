package com.facebook.login;

import Na.C0626w;
import Na.K;
import Na.Q;
import Na.z;
import Rd.A0;
import Va.g;
import Va.k;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1322v;
import com.facebook.AccessToken;
import com.facebook.FacebookActivity;
import com.facebook.FacebookRequestError;
import com.facebook.login.DeviceAuthDialog;
import com.facebook.login.LoginClient;
import com.google.android.gms.auth.api.signin.internal.i;
import com.talabat.R;
import de.C2960k;
import gf.EnumC3373a;
import io.sentry.protocol.User;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kf.C4039b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.p;
import nc.C4415t;
import org.json.JSONException;
import org.json.JSONObject;
import ya.E;
import ya.EnumC5330d;
import ya.o;
import ya.s;
import ya.v;
import ya.w;
import ya.y;
import za.j;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/facebook/login/DeviceAuthDialog;", "Landroidx/fragment/app/v;", "<init>", "()V", "Va/o", "com/google/android/gms/auth/api/signin/internal/i", "RequestState", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes3.dex */
public class DeviceAuthDialog extends DialogInterfaceOnCancelListenerC1322v {

    /* renamed from: D, reason: collision with root package name */
    public View f26786D;

    /* renamed from: E, reason: collision with root package name */
    public TextView f26787E;

    /* renamed from: F, reason: collision with root package name */
    public TextView f26788F;

    /* renamed from: G, reason: collision with root package name */
    public DeviceAuthMethodHandler f26789G;

    /* renamed from: H, reason: collision with root package name */
    public final AtomicBoolean f26790H = new AtomicBoolean();

    /* renamed from: I, reason: collision with root package name */
    public volatile w f26791I;

    /* renamed from: J, reason: collision with root package name */
    public volatile ScheduledFuture f26792J;

    /* renamed from: K, reason: collision with root package name */
    public volatile RequestState f26793K;

    /* renamed from: L, reason: collision with root package name */
    public boolean f26794L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f26795M;

    /* renamed from: N, reason: collision with root package name */
    public LoginClient.Request f26796N;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0010¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/facebook/login/DeviceAuthDialog$RequestState;", "Landroid/os/Parcelable;", "<init>", "()V", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class RequestState implements Parcelable {
        public static final Parcelable.Creator<RequestState> CREATOR = new c();

        /* renamed from: a, reason: collision with root package name */
        public String f26797a;

        /* renamed from: b, reason: collision with root package name */
        public String f26798b;

        /* renamed from: c, reason: collision with root package name */
        public String f26799c;

        /* renamed from: d, reason: collision with root package name */
        public long f26800d;

        /* renamed from: e, reason: collision with root package name */
        public long f26801e;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i10) {
            Intrinsics.d(dest, "dest");
            dest.writeString(this.f26797a);
            dest.writeString(this.f26798b);
            dest.writeString(this.f26799c);
            dest.writeLong(this.f26800d);
            dest.writeLong(this.f26801e);
        }
    }

    public final void f0(String str, i iVar, String str2, Date date, Date date2) {
        DeviceAuthMethodHandler deviceAuthMethodHandler = this.f26789G;
        if (deviceAuthMethodHandler != null) {
            deviceAuthMethodHandler.d().d(new LoginClient.Result(deviceAuthMethodHandler.d().f26816g, e.SUCCESS, new AccessToken(str2, o.b(), str, (ArrayList) iVar.f28677b, (ArrayList) iVar.f28678c, (ArrayList) iVar.f28679d, EnumC5330d.DEVICE_AUTH, date, null, date2, "facebook"), null, null, null));
        }
        Dialog dialog = getDialog();
        if (dialog == null) {
            return;
        }
        dialog.dismiss();
    }

    public final View g0(boolean z5) {
        LayoutInflater layoutInflater = requireActivity().getLayoutInflater();
        Intrinsics.c(layoutInflater, "requireActivity().layoutInflater");
        View inflate = layoutInflater.inflate(z5 ? R.layout.com_facebook_smart_device_dialog_fragment : R.layout.com_facebook_device_auth_dialog_fragment, (ViewGroup) null);
        Intrinsics.c(inflate, "inflater.inflate(getLayoutResId(isSmartLogin), null)");
        View findViewById = inflate.findViewById(R.id.progress_bar);
        Intrinsics.c(findViewById, "view.findViewById(R.id.progress_bar)");
        this.f26786D = findViewById;
        View findViewById2 = inflate.findViewById(R.id.confirmation_code);
        if (findViewById2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
        }
        this.f26787E = (TextView) findViewById2;
        View findViewById3 = inflate.findViewById(R.id.cancel_button);
        if (findViewById3 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.Button");
        }
        ((Button) findViewById3).setOnClickListener(new Q(1, this));
        View findViewById4 = inflate.findViewById(R.id.com_facebook_device_auth_instructions);
        if (findViewById4 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
        }
        TextView textView = (TextView) findViewById4;
        this.f26788F = textView;
        textView.setText(Html.fromHtml(getString(R.string.com_facebook_device_auth_instructions)));
        return inflate;
    }

    public final void h0() {
        if (this.f26790H.compareAndSet(false, true)) {
            RequestState requestState = this.f26793K;
            if (requestState != null) {
                HashMap hashMap = Ma.b.f10242a;
                Ma.b.a(requestState.f26798b);
            }
            DeviceAuthMethodHandler deviceAuthMethodHandler = this.f26789G;
            if (deviceAuthMethodHandler != null) {
                deviceAuthMethodHandler.d().d(new LoginClient.Result(deviceAuthMethodHandler.d().f26816g, e.CANCEL, null, null, "User canceled log in.", null));
            }
            Dialog dialog = getDialog();
            if (dialog == null) {
                return;
            }
            dialog.dismiss();
        }
    }

    public final void i0(ya.i iVar) {
        if (this.f26790H.compareAndSet(false, true)) {
            RequestState requestState = this.f26793K;
            if (requestState != null) {
                HashMap hashMap = Ma.b.f10242a;
                Ma.b.a(requestState.f26798b);
            }
            DeviceAuthMethodHandler deviceAuthMethodHandler = this.f26789G;
            if (deviceAuthMethodHandler != null) {
                LoginClient.Request request = deviceAuthMethodHandler.d().f26816g;
                String message = iVar.getMessage();
                ArrayList arrayList = new ArrayList();
                if (message != null) {
                    arrayList.add(message);
                }
                deviceAuthMethodHandler.d().d(new LoginClient.Result(request, e.ERROR, null, null, TextUtils.join(": ", arrayList), null));
            }
            Dialog dialog = getDialog();
            if (dialog == null) {
                return;
            }
            dialog.dismiss();
        }
    }

    public final void j0(final String str, long j10, Long l10) {
        Bundle bundle = new Bundle();
        bundle.putString("fields", "id,permissions,name");
        Date date = j10 != 0 ? new Date((j10 * 1000) + new Date().getTime()) : null;
        final Date date2 = l10.longValue() != 0 ? new Date(l10.longValue() * 1000) : null;
        AccessToken accessToken = new AccessToken(str, o.b(), "0", null, null, null, null, date, null, date2, "facebook");
        final Date date3 = date;
        String str2 = v.f58450j;
        v k10 = C4415t.k(accessToken, "me", new s() { // from class: com.facebook.login.b
            @Override // ya.s
            public final void a(y yVar) {
                final DeviceAuthDialog deviceAuthDialog = DeviceAuthDialog.this;
                final String str3 = str;
                final Date date4 = date3;
                final Date date5 = date2;
                if (deviceAuthDialog.f26790H.get()) {
                    return;
                }
                FacebookRequestError facebookRequestError = yVar.f58472c;
                if (facebookRequestError != null) {
                    ya.i iVar = facebookRequestError.f26770i;
                    if (iVar == null) {
                        iVar = new ya.i();
                    }
                    deviceAuthDialog.i0(iVar);
                    return;
                }
                try {
                    JSONObject jSONObject = yVar.f58471b;
                    if (jSONObject == null) {
                        jSONObject = new JSONObject();
                    }
                    final String string = jSONObject.getString(User.JsonKeys.ID);
                    Intrinsics.c(string, "jsonObject.getString(\"id\")");
                    final i a2 = Va.o.a(jSONObject);
                    String string2 = jSONObject.getString("name");
                    Intrinsics.c(string2, "jsonObject.getString(\"name\")");
                    DeviceAuthDialog.RequestState requestState = deviceAuthDialog.f26793K;
                    if (requestState != null) {
                        HashMap hashMap = Ma.b.f10242a;
                        Ma.b.a(requestState.f26798b);
                    }
                    z zVar = z.f10739a;
                    C0626w b7 = z.b(o.b());
                    if (!Intrinsics.areEqual(b7 == null ? null : Boolean.valueOf(b7.f10722c.contains(K.RequireConfirm)), Boolean.TRUE) || deviceAuthDialog.f26795M) {
                        deviceAuthDialog.f0(string, a2, str3, date4, date5);
                        return;
                    }
                    deviceAuthDialog.f26795M = true;
                    String string3 = deviceAuthDialog.getResources().getString(R.string.com_facebook_smart_login_confirmation_title);
                    Intrinsics.c(string3, "resources.getString(R.string.com_facebook_smart_login_confirmation_title)");
                    String string4 = deviceAuthDialog.getResources().getString(R.string.com_facebook_smart_login_confirmation_continue_as);
                    Intrinsics.c(string4, "resources.getString(R.string.com_facebook_smart_login_confirmation_continue_as)");
                    String string5 = deviceAuthDialog.getResources().getString(R.string.com_facebook_smart_login_confirmation_cancel);
                    Intrinsics.c(string5, "resources.getString(R.string.com_facebook_smart_login_confirmation_cancel)");
                    String format = String.format(string4, Arrays.copyOf(new Object[]{string2}, 1));
                    AlertDialog.Builder builder = new AlertDialog.Builder(deviceAuthDialog.getContext());
                    builder.setMessage(string3).setCancelable(true).setNegativeButton(format, new DialogInterface.OnClickListener() { // from class: Va.e
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i10) {
                            DeviceAuthDialog this$0 = DeviceAuthDialog.this;
                            Intrinsics.d(this$0, "this$0");
                            String userId = string;
                            Intrinsics.d(userId, "$userId");
                            com.google.android.gms.auth.api.signin.internal.i permissions = a2;
                            Intrinsics.d(permissions, "$permissions");
                            String accessToken2 = str3;
                            Intrinsics.d(accessToken2, "$accessToken");
                            this$0.f0(userId, permissions, accessToken2, date4, date5);
                        }
                    }).setPositiveButton(string5, new DialogInterface.OnClickListener() { // from class: Va.f
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i10) {
                            DeviceAuthDialog this$0 = DeviceAuthDialog.this;
                            Intrinsics.d(this$0, "this$0");
                            View g02 = this$0.g0(false);
                            Dialog dialog = this$0.getDialog();
                            if (dialog != null) {
                                dialog.setContentView(g02);
                            }
                            LoginClient.Request request = this$0.f26796N;
                            if (request == null) {
                                return;
                            }
                            this$0.n0(request);
                        }
                    });
                    builder.create().show();
                } catch (JSONException e10) {
                    deviceAuthDialog.i0(new ya.i(e10));
                }
            }
        });
        k10.f58460h = ya.z.f58474a;
        k10.f58456d = bundle;
        k10.d();
    }

    public final void k0() {
        RequestState requestState = this.f26793K;
        if (requestState != null) {
            requestState.f26801e = new Date().getTime();
        }
        Bundle bundle = new Bundle();
        RequestState requestState2 = this.f26793K;
        bundle.putString("code", requestState2 == null ? null : requestState2.f26799c);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(o.b());
        sb2.append('|');
        A0.R();
        String str = o.f58435e;
        if (str == null) {
            throw new ya.i("A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.");
        }
        sb2.append(str);
        bundle.putString("access_token", sb2.toString());
        String str2 = v.f58450j;
        this.f26791I = new v(null, "device/login_status", bundle, ya.z.f58475b, new a(this, 0)).d();
    }

    public final void l0() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor;
        RequestState requestState = this.f26793K;
        Long valueOf = requestState == null ? null : Long.valueOf(requestState.f26800d);
        if (valueOf != null) {
            synchronized (DeviceAuthMethodHandler.f26802d) {
                try {
                    if (DeviceAuthMethodHandler.f26803e == null) {
                        DeviceAuthMethodHandler.f26803e = new ScheduledThreadPoolExecutor(1);
                    }
                    scheduledThreadPoolExecutor = DeviceAuthMethodHandler.f26803e;
                    if (scheduledThreadPoolExecutor == null) {
                        Intrinsics.k("backgroundExecutor");
                        throw null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.f26792J = scheduledThreadPoolExecutor.schedule(new A2.b(22, this), valueOf.longValue(), TimeUnit.SECONDS);
        }
    }

    public final void m0(RequestState requestState) {
        Bitmap bitmap;
        this.f26793K = requestState;
        TextView textView = this.f26787E;
        if (textView == null) {
            Intrinsics.k("confirmationCode");
            throw null;
        }
        textView.setText(requestState.f26798b);
        HashMap hashMap = Ma.b.f10242a;
        String str = requestState.f26797a;
        EnumMap enumMap = new EnumMap(EnumC3373a.class);
        enumMap.put((EnumMap) EnumC3373a.f45339f, (EnumC3373a) 2);
        try {
            C4039b g8 = new C2960k(20).g(str, 12, enumMap);
            int i10 = g8.f50656b;
            int i11 = g8.f50655a;
            int[] iArr = new int[i10 * i11];
            if (i10 > 0) {
                int i12 = 0;
                while (true) {
                    int i13 = i12 + 1;
                    int i14 = i12 * i11;
                    if (i11 > 0) {
                        int i15 = 0;
                        while (true) {
                            int i16 = i15 + 1;
                            iArr[i14 + i15] = g8.a(i15, i12) ? -16777216 : -1;
                            if (i16 >= i11) {
                                break;
                            } else {
                                i15 = i16;
                            }
                        }
                    }
                    if (i13 >= i10) {
                        break;
                    } else {
                        i12 = i13;
                    }
                }
            }
            bitmap = Bitmap.createBitmap(i11, i10, Bitmap.Config.ARGB_8888);
            try {
                bitmap.setPixels(iArr, 0, i11, 0, 0, i11, i10);
            } catch (gf.e unused) {
            }
        } catch (gf.e unused2) {
            bitmap = null;
        }
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getResources(), bitmap);
        TextView textView2 = this.f26788F;
        if (textView2 == null) {
            Intrinsics.k("instructions");
            throw null;
        }
        textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, bitmapDrawable, (Drawable) null, (Drawable) null);
        TextView textView3 = this.f26787E;
        if (textView3 == null) {
            Intrinsics.k("confirmationCode");
            throw null;
        }
        textView3.setVisibility(0);
        View view = this.f26786D;
        if (view == null) {
            Intrinsics.k("progressBar");
            throw null;
        }
        view.setVisibility(8);
        if (!this.f26795M) {
            HashMap hashMap2 = Ma.b.f10242a;
            String str2 = requestState.f26798b;
            z zVar = z.f10739a;
            C0626w b7 = z.b(o.b());
            if (b7 != null && b7.f10722c.contains(K.Enabled)) {
                HashMap hashMap3 = Ma.b.f10242a;
                if (!hashMap3.containsKey(str2)) {
                    String str3 = "fbsdk_" + Intrinsics.j(p.j1("16.2.0", '.', '|'), "android-") + '_' + ((Object) str2);
                    NsdServiceInfo nsdServiceInfo = new NsdServiceInfo();
                    nsdServiceInfo.setServiceType("_fb._tcp.");
                    nsdServiceInfo.setServiceName(str3);
                    nsdServiceInfo.setPort(80);
                    Object systemService = o.a().getSystemService("servicediscovery");
                    if (systemService == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.net.nsd.NsdManager");
                    }
                    Ma.a aVar = new Ma.a(str3, str2);
                    hashMap3.put(str2, aVar);
                    ((NsdManager) systemService).registerService(nsdServiceInfo, 1, aVar);
                }
                j jVar = new j(getContext(), (String) null);
                if (E.a()) {
                    jVar.a("fb_smart_login_service", null, null, true, Ha.d.b());
                }
            }
        }
        if (requestState.f26801e != 0 && (new Date().getTime() - requestState.f26801e) - (requestState.f26800d * 1000) < 0) {
            l0();
        } else {
            k0();
        }
    }

    public final void n0(LoginClient.Request request) {
        Intrinsics.d(request, "request");
        this.f26796N = request;
        Bundle bundle = new Bundle();
        bundle.putString("scope", TextUtils.join(",", request.f26823b));
        String str = request.f26828g;
        if (!P4.y.l0(str)) {
            bundle.putString("redirect_uri", str);
        }
        String str2 = request.f26830i;
        if (!P4.y.l0(str2)) {
            bundle.putString("target_user_id", str2);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(o.b());
        sb2.append('|');
        A0.R();
        String str3 = o.f58435e;
        if (str3 == null) {
            throw new ya.i("A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.");
        }
        sb2.append(str3);
        bundle.putString("access_token", sb2.toString());
        HashMap hashMap = Ma.b.f10242a;
        HashMap hashMap2 = new HashMap();
        String DEVICE = Build.DEVICE;
        Intrinsics.c(DEVICE, "DEVICE");
        hashMap2.put("device", DEVICE);
        String MODEL = Build.MODEL;
        Intrinsics.c(MODEL, "MODEL");
        hashMap2.put("model", MODEL);
        String jSONObject = new JSONObject(hashMap2).toString();
        Intrinsics.c(jSONObject, "JSONObject(deviceInfo as Map<*, *>).toString()");
        bundle.putString("device_info", jSONObject);
        String str4 = v.f58450j;
        new v(null, "device/login", bundle, ya.z.f58475b, new a(this, 1)).d();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1322v
    public final Dialog onCreateDialog(Bundle bundle) {
        g gVar = new g(this, requireActivity());
        HashMap hashMap = Ma.b.f10242a;
        z zVar = z.f10739a;
        C0626w b7 = z.b(o.b());
        gVar.setContentView(g0((b7 == null || !b7.f10722c.contains(K.Enabled) || this.f26795M) ? false : true));
        return gVar;
    }

    @Override // androidx.fragment.app.I
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        RequestState requestState;
        Intrinsics.d(inflater, "inflater");
        View onCreateView = super.onCreateView(inflater, viewGroup, bundle);
        k kVar = (k) ((FacebookActivity) requireActivity()).u;
        this.f26789G = (DeviceAuthMethodHandler) (kVar == null ? null : kVar.e0().f());
        if (bundle == null || (requestState = (RequestState) bundle.getParcelable("request_state")) == null) {
            return onCreateView;
        }
        m0(requestState);
        return onCreateView;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1322v, androidx.fragment.app.I
    public final void onDestroyView() {
        this.f26794L = true;
        this.f26790H.set(true);
        super.onDestroyView();
        w wVar = this.f26791I;
        if (wVar != null) {
            wVar.cancel(true);
        }
        ScheduledFuture scheduledFuture = this.f26792J;
        if (scheduledFuture == null) {
            return;
        }
        scheduledFuture.cancel(true);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1322v, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialog) {
        Intrinsics.d(dialog, "dialog");
        super.onDismiss(dialog);
        if (this.f26794L) {
            return;
        }
        h0();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1322v, androidx.fragment.app.I
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.d(outState, "outState");
        super.onSaveInstanceState(outState);
        if (this.f26793K != null) {
            outState.putParcelable("request_state", this.f26793K);
        }
    }
}
