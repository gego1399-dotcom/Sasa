package com.incognia.internal;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.tasks.Task;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.l;
import tc.AbstractC4875k;
import tc.C4881q;

/* loaded from: classes.dex */
public final class k8E {

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f37530J;
    public final Lazy PqK;

    /* renamed from: V, reason: collision with root package name */
    public final Lazy f37531V;

    /* renamed from: W, reason: collision with root package name */
    public String f37532W;

    /* renamed from: b, reason: collision with root package name */
    public final Context f37533b;

    /* renamed from: f9, reason: collision with root package name */
    public final Nkf f37534f9;
    public final Lazy gmP;
    public final Lazy olU;
    public final Nkf sVU;

    /* renamed from: R, reason: collision with root package name */
    public static final long f37529R = TimeUnit.SECONDS.toMillis(10);
    public static final Uri DOu = Uri.parse((String) wGk.bI.getValue());
    public static final String IB = (String) wGk.COP.getValue();

    public k8E(Context context, W6 w6) {
        this.f37533b = context;
        long j10 = f37529R;
        this.f37534f9 = new Nkf(w6, j10);
        this.sVU = new Nkf(w6, j10);
        this.gmP = LazyKt.lazy(new Ppm(this));
        this.f37530J = LazyKt.lazy(new Yz(this));
        this.PqK = LazyKt.lazy(new i8U(this));
        this.f37531V = LazyKt.lazy(new se(this));
        this.olU = LazyKt.lazy(new bkG(this));
    }

    public static final boolean b(k8E k8e, String str) {
        k8e.getClass();
        if (StringsKt.g2(str).toString().length() == 0) {
            return false;
        }
        try {
            Class.forName(str);
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public final synchronized String W() {
        String str;
        String str2 = this.f37532W;
        if (str2 != null) {
            return str2;
        }
        if (((Boolean) this.f37530J.getValue()).booleanValue()) {
            String str3 = CnH.DOu;
            if (!(str3 != null ? new Regex("[Nn]exus.*5[xX]").c(str3) : false)) {
                try {
                    str = AdvertisingIdClient.getAdvertisingIdInfo(this.f37533b).getId();
                } catch (Throwable th2) {
                    if (eSs.f37155b.get()) {
                        Log.w("Incognia", l.Z0("GooglePlayServices access error: \n                        |Unable to obtain AdvertisingIdClient.getAdvertisingIdInfo(): \n                        |" + th2.getMessage()));
                    }
                }
                this.f37532W = str;
                return str;
            }
        }
        str = null;
        this.f37532W = str;
        return str;
    }

    public final synchronized Integer f9() {
        try {
            if (this.sVU.b()) {
                this.sVU.b(Integer.valueOf(((Boolean) this.gmP.getValue()).booleanValue() ? GoogleApiAvailability.GOOGLE_PLAY_SERVICES_VERSION_CODE : -1));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (Integer) this.sVU.sVU;
    }

    public final String sVU() {
        Object m66constructorimpl;
        String string;
        try {
            Result.Companion companion = Result.INSTANCE;
            Cursor query = this.f37533b.getContentResolver().query(DOu, null, null, new String[]{IB}, null);
            if (query != null) {
                try {
                    string = (!query.moveToFirst() || query.getColumnCount() <= 1) ? null : query.getString(1);
                    query.close();
                } finally {
                }
            } else {
                string = null;
            }
            m66constructorimpl = Result.m66constructorimpl(string);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        return (String) (Result.m72isFailureimpl(m66constructorimpl) ? null : m66constructorimpl);
    }

    public static final boolean b(k8E k8e, Class... clsArr) {
        k8e.getClass();
        if (StringsKt.g2("com.google.android.gms.location.FusedLocationProviderClient").toString().length() == 0 || StringsKt.g2("getCurrentLocation").toString().length() == 0) {
            return false;
        }
        try {
            FusedLocationProviderClient.class.getMethod("getCurrentLocation", (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            return true;
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return false;
        }
    }

    public final void b(O o3) {
        if (((Boolean) this.PqK.getValue()).booleanValue()) {
            Context context = OQ.f36095b;
            if (context != null) {
                Task appSetIdInfo = AppSet.getClient(context).getAppSetIdInfo();
                B5.K k10 = new B5.K(18, new hIA(o3));
                C4881q c4881q = (C4881q) appSetIdInfo;
                c4881q.getClass();
                c4881q.f(AbstractC4875k.f55148a, k10);
                c4881q.d(new dg.O(o3));
                return;
            }
            throw new NullPointerException("Using SDK context before initialization");
        }
        o3.invoke(null);
    }

    public final synchronized Boolean b() {
        Boolean bool;
        if (this.f37534f9.b()) {
            if (((Boolean) this.f37530J.getValue()).booleanValue()) {
                String str = CnH.DOu;
                if (!(str != null ? new Regex("[Nn]exus.*5[xX]").c(str) : false)) {
                    try {
                        bool = Boolean.valueOf(!AdvertisingIdClient.getAdvertisingIdInfo(this.f37533b).isLimitAdTrackingEnabled());
                    } catch (Throwable th2) {
                        if (eSs.f37155b.get()) {
                            Log.w("Incognia", l.Z0("GooglePlayServices access error: \n                        |Unable to obtain AdvertisingIdClient.getAdvertisingIdInfo(): \n                        |" + th2.getMessage()));
                        }
                    }
                    this.f37534f9.b(bool);
                }
            }
            bool = null;
            this.f37534f9.b(bool);
        }
        return (Boolean) this.f37534f9.sVU;
    }

    public static final void b(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    public static final void b(Function1 function1, Exception exc) {
        function1.invoke(null);
    }
}
