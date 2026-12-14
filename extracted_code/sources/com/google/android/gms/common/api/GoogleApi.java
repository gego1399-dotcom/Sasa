package com.google.android.gms.common.api;

import Fb.b;
import Fb.k;
import Fb.m;
import ac.HandlerC1144e;
import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.os.UserHandle;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.ApiExceptionMapper;
import com.google.android.gms.common.api.internal.ApiKey;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.api.internal.C2033e;
import com.google.android.gms.common.api.internal.C2034f;
import com.google.android.gms.common.api.internal.C2044p;
import com.google.android.gms.common.api.internal.D;
import com.google.android.gms.common.api.internal.F;
import com.google.android.gms.common.api.internal.G;
import com.google.android.gms.common.api.internal.GoogleApiManager;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import com.google.android.gms.common.api.internal.LifecycleFragment;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.ListenerHolders;
import com.google.android.gms.common.api.internal.RegisterListenerMethod;
import com.google.android.gms.common.api.internal.RegistrationMethods;
import com.google.android.gms.common.api.internal.StatusExceptionMapper;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.api.internal.UnregisterListenerMethod;
import com.google.android.gms.common.api.internal.w;
import com.google.android.gms.common.api.internal.z;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.wrappers.AttributionSourceWrapper;
import com.google.android.gms.tasks.Task;
import java.util.Collections;
import java.util.Set;
import tc.C4874j;
import tc.C4881q;
import y.C5264g;

/* loaded from: classes.dex */
public abstract class GoogleApi<O extends b> implements HasApiKey<O> {

    /* renamed from: a, reason: collision with root package name */
    public final Context f28721a;

    /* renamed from: b, reason: collision with root package name */
    public final String f28722b;

    /* renamed from: c, reason: collision with root package name */
    public final AttributionSourceWrapper f28723c;

    /* renamed from: d, reason: collision with root package name */
    public final Api f28724d;

    /* renamed from: e, reason: collision with root package name */
    public final b f28725e;

    /* renamed from: f, reason: collision with root package name */
    public final ApiKey f28726f;

    /* renamed from: g, reason: collision with root package name */
    public final Looper f28727g;

    /* renamed from: h, reason: collision with root package name */
    public final int f28728h;

    /* renamed from: i, reason: collision with root package name */
    public final UserHandle f28729i;

    /* renamed from: j, reason: collision with root package name */
    public final C2044p f28730j;

    /* renamed from: k, reason: collision with root package name */
    public final StatusExceptionMapper f28731k;

    /* renamed from: l, reason: collision with root package name */
    public final GoogleApiManager f28732l;

    public static class Settings {
        public static final Settings DEFAULT_SETTINGS = new Builder().build();

        /* renamed from: a, reason: collision with root package name */
        public final StatusExceptionMapper f28733a;

        /* renamed from: b, reason: collision with root package name */
        public final Looper f28734b;

        /* renamed from: c, reason: collision with root package name */
        public final UserHandle f28735c;

        public static class Builder {

            /* renamed from: a, reason: collision with root package name */
            public StatusExceptionMapper f28736a;

            /* renamed from: b, reason: collision with root package name */
            public Looper f28737b;

            /* renamed from: c, reason: collision with root package name */
            public UserHandle f28738c;

            public Settings build() {
                if (this.f28736a == null) {
                    this.f28736a = new ApiExceptionMapper();
                }
                if (this.f28737b == null) {
                    this.f28737b = Looper.getMainLooper();
                }
                return new Settings(this.f28736a, this.f28737b, this.f28738c);
            }

            public Builder setLooper(Looper looper) {
                Preconditions.checkNotNull(looper, "Looper must not be null.");
                this.f28737b = looper;
                return this;
            }

            public Builder setMapper(StatusExceptionMapper statusExceptionMapper) {
                Preconditions.checkNotNull(statusExceptionMapper, "StatusExceptionMapper must not be null.");
                this.f28736a = statusExceptionMapper;
                return this;
            }

            public Builder setUserHandle(UserHandle userHandle) {
                if (Build.VERSION.SDK_INT >= 33) {
                    this.f28738c = userHandle;
                }
                return this;
            }
        }

        private Settings(StatusExceptionMapper statusExceptionMapper, Account account, Looper looper, UserHandle userHandle) {
            this.f28733a = statusExceptionMapper;
            this.f28734b = looper;
            this.f28735c = userHandle;
        }

        public /* synthetic */ Settings(StatusExceptionMapper statusExceptionMapper, Looper looper, UserHandle userHandle) {
            this(statusExceptionMapper, null, looper, userHandle);
        }
    }

    public GoogleApi(Activity activity, Api<O> api, O o3, Settings settings) {
        this(activity, activity, api, o3, settings);
    }

    public final void a(int i10, BaseImplementation.ApiMethodImpl apiMethodImpl) {
        apiMethodImpl.d();
        GoogleApiManager googleApiManager = this.f28732l;
        googleApiManager.getClass();
        w wVar = new w(new D(i10, apiMethodImpl), googleApiManager.f28804i.get(), this);
        HandlerC1144e handlerC1144e = googleApiManager.n;
        handlerC1144e.sendMessage(handlerC1144e.obtainMessage(4, wVar));
    }

    public GoogleApiClient asGoogleApiClient() {
        return this.f28730j;
    }

    public final C4881q b(int i10, TaskApiCall taskApiCall) {
        C4874j c4874j = new C4874j();
        GoogleApiManager googleApiManager = this.f28732l;
        googleApiManager.getClass();
        googleApiManager.b(c4874j, taskApiCall.f28870c, this);
        w wVar = new w(new F(i10, taskApiCall, c4874j, this.f28731k), googleApiManager.f28804i.get(), this);
        HandlerC1144e handlerC1144e = googleApiManager.n;
        handlerC1144e.sendMessage(handlerC1144e.obtainMessage(4, wVar));
        return c4874j.f55147a;
    }

    public ClientSettings.Builder createClientSettingsBuilder() {
        ClientSettings.Builder builder = new ClientSettings.Builder();
        Set set = Collections.EMPTY_SET;
        if (builder.f29020a == null) {
            builder.f29020a = new C5264g(0);
        }
        builder.f29020a.addAll(set);
        Context context = this.f28721a;
        builder.f29022c = context.getClass().getName();
        builder.setRealClientPackageName(context.getPackageName());
        return builder;
    }

    public Task disconnectService() {
        GoogleApiManager googleApiManager = this.f28732l;
        googleApiManager.getClass();
        C2034f c2034f = new C2034f(this.f28726f);
        HandlerC1144e handlerC1144e = googleApiManager.n;
        handlerC1144e.sendMessage(handlerC1144e.obtainMessage(14, c2034f));
        return c2034f.b().f55147a;
    }

    public <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends k, A>> T doBestEffortWrite(T t9) {
        a(2, t9);
        return t9;
    }

    public <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends k, A>> T doRead(T t9) {
        a(0, t9);
        return t9;
    }

    @Deprecated
    public <A extends Api.AnyClient, T extends RegisterListenerMethod<A, ?>, U extends UnregisterListenerMethod<A, ?>> Task doRegisterEventListener(T t9, U u) {
        Preconditions.checkNotNull(t9);
        Preconditions.checkNotNull(u);
        Preconditions.checkNotNull(t9.getListenerKey(), "Listener has already been released.");
        Preconditions.checkNotNull(u.getListenerKey(), "Listener has already been released.");
        Preconditions.checkArgument(Objects.equal(t9.getListenerKey(), u.getListenerKey()), "Listener registration and unregistration methods must be constructed with the same ListenerHolder.");
        return this.f28732l.g(this, t9, u, m.f5107a);
    }

    public Task doUnregisterEventListener(ListenerHolder.ListenerKey<?> listenerKey) {
        return doUnregisterEventListener(listenerKey, 0);
    }

    public <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends k, A>> T doWrite(T t9) {
        a(1, t9);
        return t9;
    }

    @Override // com.google.android.gms.common.api.HasApiKey
    public final ApiKey getApiKey() {
        return this.f28726f;
    }

    public O getApiOptions() {
        return (O) this.f28725e;
    }

    public Context getApplicationContext() {
        return this.f28721a;
    }

    public String getContextAttributionTag() {
        return this.f28722b;
    }

    @Deprecated
    public String getContextFeatureId() {
        return this.f28722b;
    }

    public Looper getLooper() {
        return this.f28727g;
    }

    public <L> ListenerHolder<L> registerListener(L l10, String str) {
        return ListenerHolders.createListenerHolder(l10, this.f28727g, str);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @java.lang.Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public GoogleApi(android.app.Activity r2, com.google.android.gms.common.api.Api<O> r3, O r4, com.google.android.gms.common.api.internal.StatusExceptionMapper r5) {
        /*
            r1 = this;
            com.google.android.gms.common.api.GoogleApi$Settings$Builder r0 = new com.google.android.gms.common.api.GoogleApi$Settings$Builder
            r0.<init>()
            r0.setMapper(r5)
            android.os.Looper r5 = r2.getMainLooper()
            r0.setLooper(r5)
            com.google.android.gms.common.api.GoogleApi$Settings r5 = r0.build()
            r1.<init>(r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.GoogleApi.<init>(android.app.Activity, com.google.android.gms.common.api.Api, Fb.b, com.google.android.gms.common.api.internal.StatusExceptionMapper):void");
    }

    public <TResult, A extends Api.AnyClient> Task doBestEffortWrite(TaskApiCall<A, TResult> taskApiCall) {
        return b(2, taskApiCall);
    }

    public <TResult, A extends Api.AnyClient> Task doRead(TaskApiCall<A, TResult> taskApiCall) {
        return b(0, taskApiCall);
    }

    public Task doUnregisterEventListener(ListenerHolder.ListenerKey<?> listenerKey, int i10) {
        Preconditions.checkNotNull(listenerKey, "Listener key cannot be null.");
        GoogleApiManager googleApiManager = this.f28732l;
        googleApiManager.getClass();
        C4874j c4874j = new C4874j();
        googleApiManager.b(c4874j, i10, this);
        w wVar = new w(new G(listenerKey, c4874j), googleApiManager.f28804i.get(), this);
        HandlerC1144e handlerC1144e = googleApiManager.n;
        handlerC1144e.sendMessage(handlerC1144e.obtainMessage(13, wVar));
        return c4874j.f55147a;
    }

    public <TResult, A extends Api.AnyClient> Task doWrite(TaskApiCall<A, TResult> taskApiCall) {
        return b(1, taskApiCall);
    }

    public GoogleApi(Context context, Activity activity, Api api, b bVar, Settings settings) {
        Preconditions.checkNotNull(context, "Null context is not permitted.");
        Preconditions.checkNotNull(api, "Api must not be null.");
        Preconditions.checkNotNull(settings, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context context2 = (Context) Preconditions.checkNotNull(context.getApplicationContext(), "The provided context did not have an application context.");
        this.f28721a = context2;
        int i10 = Build.VERSION.SDK_INT;
        String attributionTag = (i10 < 30 || i10 < 30) ? null : context.getAttributionTag();
        this.f28722b = attributionTag;
        this.f28723c = i10 >= 31 ? new AttributionSourceWrapper(context.getAttributionSource()) : null;
        this.f28724d = api;
        this.f28725e = bVar;
        this.f28727g = settings.f28734b;
        UserHandle userHandle = settings.f28735c;
        this.f28729i = userHandle;
        ApiKey sharedApiKey = ApiKey.getSharedApiKey(api, bVar, attributionTag, userHandle);
        this.f28726f = sharedApiKey;
        this.f28730j = new C2044p(this);
        GoogleApiManager d7 = GoogleApiManager.d(context2);
        this.f28732l = d7;
        this.f28728h = d7.f28803h.getAndIncrement();
        this.f28731k = settings.f28733a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            LifecycleFragment fragment = LifecycleCallback.getFragment(activity);
            C2033e c2033e = (C2033e) fragment.getCallbackOrNull("ConnectionlessLifecycleHelper", C2033e.class);
            c2033e = c2033e == null ? new C2033e(fragment, d7, GoogleApiAvailability.getInstance()) : c2033e;
            Preconditions.checkNotNull(sharedApiKey, "ApiKey cannot be null");
            c2033e.f28880e.add(sharedApiKey);
            d7.e(c2033e);
        }
        HandlerC1144e handlerC1144e = d7.n;
        handlerC1144e.sendMessage(handlerC1144e.obtainMessage(7, this));
    }

    public <A extends Api.AnyClient> Task doRegisterEventListener(RegistrationMethods<A, ?> registrationMethods) {
        Preconditions.checkNotNull(registrationMethods);
        Preconditions.checkNotNull(registrationMethods.register.getListenerKey(), "Listener has already been released.");
        z zVar = registrationMethods.f28859a;
        Preconditions.checkNotNull(zVar.getListenerKey(), "Listener has already been released.");
        return this.f28732l.g(this, registrationMethods.register, zVar, registrationMethods.f28860b);
    }

    public GoogleApi(Context context, Api<O> api, O o3, Settings settings) {
        this(context, null, api, o3, settings);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @java.lang.Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public GoogleApi(android.content.Context r2, com.google.android.gms.common.api.Api<O> r3, O r4, com.google.android.gms.common.api.internal.StatusExceptionMapper r5) {
        /*
            r1 = this;
            com.google.android.gms.common.api.GoogleApi$Settings$Builder r0 = new com.google.android.gms.common.api.GoogleApi$Settings$Builder
            r0.<init>()
            r0.setMapper(r5)
            com.google.android.gms.common.api.GoogleApi$Settings r5 = r0.build()
            r1.<init>(r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.GoogleApi.<init>(android.content.Context, com.google.android.gms.common.api.Api, Fb.b, com.google.android.gms.common.api.internal.StatusExceptionMapper):void");
    }
}
