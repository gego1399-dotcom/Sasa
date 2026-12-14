package nc;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Pair;
import android.util.SparseArray;
import com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes.dex */
public final class Z extends AbstractC4407o0 {

    /* renamed from: A, reason: collision with root package name */
    public static final Pair f52535A = new Pair("", 0L);

    /* renamed from: d, reason: collision with root package name */
    public SharedPreferences f52536d;

    /* renamed from: e, reason: collision with root package name */
    public SharedPreferences f52537e;

    /* renamed from: f, reason: collision with root package name */
    public Q4.d f52538f;

    /* renamed from: g, reason: collision with root package name */
    public final I2.w0 f52539g;

    /* renamed from: h, reason: collision with root package name */
    public final A2.d f52540h;

    /* renamed from: i, reason: collision with root package name */
    public String f52541i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f52542j;

    /* renamed from: k, reason: collision with root package name */
    public long f52543k;

    /* renamed from: l, reason: collision with root package name */
    public final I2.w0 f52544l;
    public final Y m;
    public final A2.d n;

    /* renamed from: o, reason: collision with root package name */
    public final Em.X f52545o;

    /* renamed from: p, reason: collision with root package name */
    public final Y f52546p;

    /* renamed from: q, reason: collision with root package name */
    public final I2.w0 f52547q;

    /* renamed from: r, reason: collision with root package name */
    public final I2.w0 f52548r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f52549s;

    /* renamed from: t, reason: collision with root package name */
    public final Y f52550t;
    public final Y u;

    /* renamed from: v, reason: collision with root package name */
    public final I2.w0 f52551v;

    /* renamed from: w, reason: collision with root package name */
    public final A2.d f52552w;

    /* renamed from: x, reason: collision with root package name */
    public final A2.d f52553x;

    /* renamed from: y, reason: collision with root package name */
    public final I2.w0 f52554y;

    /* renamed from: z, reason: collision with root package name */
    public final Em.X f52555z;

    public Z(C4390i0 c4390i0) {
        super(c4390i0);
        this.f52544l = new I2.w0(this, "session_timeout", 1800000L);
        this.m = new Y(this, "start_new_session", true);
        this.f52547q = new I2.w0(this, "last_pause_time", 0L);
        this.f52548r = new I2.w0(this, PerseusUserLocalDataStoreImpl.SESSION_ID_KEY, 0L);
        this.n = new A2.d(this, "non_personalized_ads");
        this.f52545o = new Em.X(this, "last_received_uri_timestamps_by_source");
        this.f52546p = new Y(this, "allow_remote_dynamite", false);
        this.f52539g = new I2.w0(this, "first_open_time", 0L);
        Preconditions.checkNotEmpty("app_install_time");
        this.f52540h = new A2.d(this, "app_instance_id");
        this.f52550t = new Y(this, "app_backgrounded", false);
        this.u = new Y(this, "deep_link_retrieval_complete", false);
        this.f52551v = new I2.w0(this, "deep_link_retrieval_attempts", 0L);
        this.f52552w = new A2.d(this, "firebase_feature_rollouts");
        this.f52553x = new A2.d(this, "deferred_attribution_cache");
        this.f52554y = new I2.w0(this, "deferred_attribution_cache_timestamp", 0L);
        this.f52555z = new Em.X(this, "default_event_parameters");
    }

    @Override // nc.AbstractC4407o0
    public final boolean C() {
        return true;
    }

    public final SharedPreferences F() {
        B();
        D();
        Preconditions.checkNotNull(this.f52536d);
        return this.f52536d;
    }

    public final SharedPreferences G() {
        B();
        D();
        if (this.f52537e == null) {
            C4390i0 c4390i0 = (C4390i0) this.f50144b;
            String valueOf = String.valueOf(c4390i0.f52668b.getPackageName());
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            Kl.b bVar = s6.f52434o;
            String concat = valueOf.concat("_preferences");
            bVar.c(concat, "Default prefs file");
            this.f52537e = c4390i0.f52668b.getSharedPreferences(concat, 0);
        }
        return this.f52537e;
    }

    public final SparseArray H() {
        Bundle s6 = this.f52545o.s();
        int[] intArray = s6.getIntArray("uriSources");
        long[] longArray = s6.getLongArray("uriTimestamps");
        if (intArray == null || longArray == null) {
            return new SparseArray();
        }
        if (intArray.length != longArray.length) {
            S s10 = ((C4390i0) this.f50144b).f52673g;
            C4390i0.m(s10);
            s10.f52428g.b("Trigger URI source and timestamp array lengths do not match");
            return new SparseArray();
        }
        SparseArray sparseArray = new SparseArray();
        for (int i10 = 0; i10 < intArray.length; i10++) {
            sparseArray.put(intArray[i10], Long.valueOf(longArray[i10]));
        }
        return sparseArray;
    }

    public final C4416t0 I() {
        B();
        return C4416t0.c(F().getInt("consent_source", 100), F().getString("consent_settings", "G1"));
    }

    public final void J(boolean z5) {
        B();
        S s6 = ((C4390i0) this.f50144b).f52673g;
        C4390i0.m(s6);
        s6.f52434o.c(Boolean.valueOf(z5), "App measurement setting deferred collection");
        SharedPreferences.Editor edit = F().edit();
        edit.putBoolean("deferred_analytics_collection", z5);
        edit.apply();
    }

    public final boolean K(long j10) {
        return j10 - this.f52544l.g() > this.f52547q.g();
    }
}
