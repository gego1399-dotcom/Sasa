package com.facebook.login;

import com.facebook.FacebookRequestError;
import com.facebook.login.DeviceAuthDialog;
import com.facebook.login.LoginClient;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import ya.i;
import ya.s;
import ya.y;

/* loaded from: classes3.dex */
public final /* synthetic */ class a implements s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26854a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DeviceAuthDialog f26855b;

    public /* synthetic */ a(DeviceAuthDialog deviceAuthDialog, int i10) {
        this.f26854a = i10;
        this.f26855b = deviceAuthDialog;
    }

    @Override // ya.s
    public final void a(y yVar) {
        switch (this.f26854a) {
            case 0:
                DeviceAuthDialog deviceAuthDialog = this.f26855b;
                if (!deviceAuthDialog.f26790H.get()) {
                    FacebookRequestError facebookRequestError = yVar.f58472c;
                    if (facebookRequestError != null) {
                        int i10 = facebookRequestError.f26764c;
                        if (i10 != 1349174 && i10 != 1349172) {
                            if (i10 != 1349152) {
                                if (i10 != 1349173) {
                                    i iVar = facebookRequestError.f26770i;
                                    if (iVar == null) {
                                        iVar = new i();
                                    }
                                    deviceAuthDialog.i0(iVar);
                                    break;
                                } else {
                                    deviceAuthDialog.h0();
                                    break;
                                }
                            } else {
                                DeviceAuthDialog.RequestState requestState = deviceAuthDialog.f26793K;
                                if (requestState != null) {
                                    HashMap hashMap = Ma.b.f10242a;
                                    Ma.b.a(requestState.f26798b);
                                }
                                LoginClient.Request request = deviceAuthDialog.f26796N;
                                if (request == null) {
                                    deviceAuthDialog.h0();
                                    break;
                                } else {
                                    deviceAuthDialog.n0(request);
                                    break;
                                }
                            }
                        } else {
                            deviceAuthDialog.l0();
                            break;
                        }
                    } else {
                        try {
                            JSONObject jSONObject = yVar.f58471b;
                            if (jSONObject == null) {
                                jSONObject = new JSONObject();
                            }
                            String string = jSONObject.getString("access_token");
                            Intrinsics.c(string, "resultObject.getString(\"access_token\")");
                            deviceAuthDialog.j0(string, jSONObject.getLong("expires_in"), Long.valueOf(jSONObject.optLong("data_access_expiration_time")));
                            break;
                        } catch (JSONException e10) {
                            deviceAuthDialog.i0(new i(e10));
                            return;
                        }
                    }
                }
                break;
            default:
                DeviceAuthDialog deviceAuthDialog2 = this.f26855b;
                if (!deviceAuthDialog2.f26794L) {
                    FacebookRequestError facebookRequestError2 = yVar.f58472c;
                    if (facebookRequestError2 != null) {
                        i iVar2 = facebookRequestError2.f26770i;
                        if (iVar2 == null) {
                            iVar2 = new i();
                        }
                        deviceAuthDialog2.i0(iVar2);
                        break;
                    } else {
                        JSONObject jSONObject2 = yVar.f58471b;
                        if (jSONObject2 == null) {
                            jSONObject2 = new JSONObject();
                        }
                        DeviceAuthDialog.RequestState requestState2 = new DeviceAuthDialog.RequestState();
                        try {
                            String string2 = jSONObject2.getString("user_code");
                            requestState2.f26798b = string2;
                            requestState2.f26797a = String.format(Locale.ENGLISH, "https://facebook.com/device?user_code=%1$s&qr=1", Arrays.copyOf(new Object[]{string2}, 1));
                            requestState2.f26799c = jSONObject2.getString("code");
                            requestState2.f26800d = jSONObject2.getLong("interval");
                            deviceAuthDialog2.m0(requestState2);
                            break;
                        } catch (JSONException e11) {
                            deviceAuthDialog2.i0(new i(e11));
                        }
                    }
                }
                break;
        }
    }
}
