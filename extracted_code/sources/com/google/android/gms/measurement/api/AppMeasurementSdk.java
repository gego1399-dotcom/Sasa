package com.google.android.gms.measurement.api;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.B3;
import com.google.android.gms.internal.measurement.BinderC2118a3;
import com.google.android.gms.internal.measurement.C2268p3;
import com.google.android.gms.internal.measurement.C2278q3;
import com.google.android.gms.internal.measurement.C2287r3;
import com.google.android.gms.internal.measurement.C2347x3;
import com.google.android.gms.internal.measurement.C2367z3;
import com.google.android.gms.internal.measurement.F3;
import com.google.android.gms.internal.measurement.M3;
import com.google.android.gms.internal.measurement.zzdd;
import java.util.List;
import java.util.Map;
import nc.InterfaceC4422w0;
import nc.InterfaceC4424x0;

/* loaded from: classes.dex */
public class AppMeasurementSdk {

    /* renamed from: a, reason: collision with root package name */
    public final M3 f30802a;

    /* loaded from: classes3.dex */
    public static final class ConditionalUserProperty {
        public static final String ACTIVE = "active";
        public static final String CREATION_TIMESTAMP = "creation_timestamp";
        public static final String EXPIRED_EVENT_NAME = "expired_event_name";
        public static final String EXPIRED_EVENT_PARAMS = "expired_event_params";
        public static final String NAME = "name";
        public static final String ORIGIN = "origin";
        public static final String TIMED_OUT_EVENT_NAME = "timed_out_event_name";
        public static final String TIMED_OUT_EVENT_PARAMS = "timed_out_event_params";
        public static final String TIME_TO_LIVE = "time_to_live";
        public static final String TRIGGERED_EVENT_NAME = "triggered_event_name";
        public static final String TRIGGERED_EVENT_PARAMS = "triggered_event_params";
        public static final String TRIGGERED_TIMESTAMP = "triggered_timestamp";
        public static final String TRIGGER_EVENT_NAME = "trigger_event_name";
        public static final String TRIGGER_TIMEOUT = "trigger_timeout";
        public static final String VALUE = "value";

        private ConditionalUserProperty() {
        }
    }

    /* loaded from: classes3.dex */
    public interface EventInterceptor extends InterfaceC4422w0 {
        @Override // nc.InterfaceC4422w0
        void interceptEvent(String str, String str2, Bundle bundle, long j10);
    }

    public interface OnEventListener extends InterfaceC4424x0 {
        @Override // nc.InterfaceC4424x0
        void onEvent(String str, String str2, Bundle bundle, long j10);
    }

    public AppMeasurementSdk(M3 m32) {
        this.f30802a = m32;
    }

    public static AppMeasurementSdk getInstance(Context context) {
        return M3.e(context, null).f29825c;
    }

    public void beginAdUnitExposure(String str) {
        M3 m32 = this.f30802a;
        m32.c(new C2347x3(m32, str, 0));
    }

    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        M3 m32 = this.f30802a;
        m32.c(new C2287r3(m32, str, str2, bundle));
    }

    public void endAdUnitExposure(String str) {
        M3 m32 = this.f30802a;
        m32.c(new C2347x3(m32, str, 1));
    }

    public long generateEventId() {
        return this.f30802a.j();
    }

    public String getAppIdOrigin() {
        return this.f30802a.f29829g;
    }

    public String getAppInstanceId() {
        BinderC2118a3 binderC2118a3 = new BinderC2118a3();
        M3 m32 = this.f30802a;
        m32.c(new C2367z3(m32, binderC2118a3, 1));
        return binderC2118a3.F0(50L);
    }

    public List<Bundle> getConditionalUserProperties(String str, String str2) {
        return this.f30802a.i(str, str2);
    }

    public String getCurrentScreenClass() {
        BinderC2118a3 binderC2118a3 = new BinderC2118a3();
        M3 m32 = this.f30802a;
        m32.c(new C2367z3(m32, binderC2118a3, 4));
        return binderC2118a3.F0(500L);
    }

    public String getCurrentScreenName() {
        BinderC2118a3 binderC2118a3 = new BinderC2118a3();
        M3 m32 = this.f30802a;
        m32.c(new C2367z3(m32, binderC2118a3, 3));
        return binderC2118a3.F0(500L);
    }

    public String getGmpAppId() {
        BinderC2118a3 binderC2118a3 = new BinderC2118a3();
        M3 m32 = this.f30802a;
        m32.c(new C2367z3(m32, binderC2118a3, 0));
        return binderC2118a3.F0(500L);
    }

    public int getMaxUserProperties(String str) {
        return this.f30802a.b(str);
    }

    public Map<String, Object> getUserProperties(String str, String str2, boolean z5) {
        return this.f30802a.a(str, str2, z5);
    }

    public void logEvent(String str, String str2, Bundle bundle) {
        M3 m32 = this.f30802a;
        m32.c(new F3(m32, null, null, str, str2, bundle, true, true));
    }

    public void logEventNoInterceptor(String str, String str2, Bundle bundle, long j10) {
        Long valueOf = Long.valueOf(j10);
        M3 m32 = this.f30802a;
        m32.c(new F3(m32, valueOf, 0L, str, str2, bundle, true, false));
    }

    public void performAction(Bundle bundle) {
        BinderC2118a3 binderC2118a3 = new BinderC2118a3();
        M3 m32 = this.f30802a;
        m32.c(new B3(m32, bundle, binderC2118a3));
    }

    public Bundle performActionWithResponse(Bundle bundle) {
        BinderC2118a3 binderC2118a3 = new BinderC2118a3();
        M3 m32 = this.f30802a;
        m32.c(new B3(m32, bundle, binderC2118a3));
        return binderC2118a3.H0(5000L);
    }

    public void registerOnMeasurementEventListener(OnEventListener onEventListener) {
        this.f30802a.g(onEventListener);
    }

    public void setConditionalUserProperty(Bundle bundle) {
        M3 m32 = this.f30802a;
        m32.c(new C2278q3(m32, bundle, 0));
    }

    @Deprecated
    public void setConsent(Bundle bundle) {
    }

    public void setCurrentScreen(Activity activity, String str, String str2) {
        zzdd f6 = zzdd.f(activity);
        M3 m32 = this.f30802a;
        m32.c(new C2287r3(m32, f6, str, str2));
    }

    public void setEventInterceptor(EventInterceptor eventInterceptor) {
        this.f30802a.f(eventInterceptor);
    }

    @Deprecated
    public void setMeasurementEnabled(Boolean bool) {
    }

    public void setUserProperty(String str, String str2, Object obj) {
        M3 m32 = this.f30802a;
        m32.c(new C2268p3(m32, str, str2, obj, true));
    }

    public void unregisterOnMeasurementEventListener(OnEventListener onEventListener) {
        this.f30802a.h(onEventListener);
    }

    @Deprecated
    public void setMeasurementEnabled(boolean z5) {
    }

    @Deprecated
    public static AppMeasurementSdk getInstance(Context context, String str, String str2, String str3, Bundle bundle) {
        return M3.e(context, bundle).f29825c;
    }
}
