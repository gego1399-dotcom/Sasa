package dc;

import com.google.android.gms.common.config.GservicesValue;
import com.google.android.gms.common.internal.Preconditions;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* renamed from: dc.s, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2932s {

    /* renamed from: A, reason: collision with root package name */
    public static final Vc.c f42229A;

    /* renamed from: B, reason: collision with root package name */
    public static final Vc.c f42230B;

    /* renamed from: C, reason: collision with root package name */
    public static final Vc.c f42231C;

    /* renamed from: D, reason: collision with root package name */
    public static final Vc.c f42232D;

    /* renamed from: E, reason: collision with root package name */
    public static final Vc.c f42233E;

    /* renamed from: a, reason: collision with root package name */
    public static final Vc.c f42234a;

    /* renamed from: b, reason: collision with root package name */
    public static final Vc.c f42235b;

    /* renamed from: c, reason: collision with root package name */
    public static final Vc.c f42236c;

    /* renamed from: d, reason: collision with root package name */
    public static final Vc.c f42237d;

    /* renamed from: e, reason: collision with root package name */
    public static final Vc.c f42238e;

    /* renamed from: f, reason: collision with root package name */
    public static final Vc.c f42239f;

    /* renamed from: g, reason: collision with root package name */
    public static final Vc.c f42240g;

    /* renamed from: h, reason: collision with root package name */
    public static final Vc.c f42241h;

    /* renamed from: i, reason: collision with root package name */
    public static final Vc.c f42242i;

    /* renamed from: j, reason: collision with root package name */
    public static final Vc.c f42243j;

    /* renamed from: k, reason: collision with root package name */
    public static final Vc.c f42244k;

    /* renamed from: l, reason: collision with root package name */
    public static final Vc.c f42245l;
    public static final Vc.c m;
    public static final Vc.c n;

    /* renamed from: o, reason: collision with root package name */
    public static final Vc.c f42246o;

    /* renamed from: p, reason: collision with root package name */
    public static final Vc.c f42247p;

    /* renamed from: q, reason: collision with root package name */
    public static final Vc.c f42248q;

    /* renamed from: r, reason: collision with root package name */
    public static final Vc.c f42249r;

    /* renamed from: s, reason: collision with root package name */
    public static final Vc.c f42250s;

    /* renamed from: t, reason: collision with root package name */
    public static final Vc.c f42251t;
    public static final Vc.c u;

    /* renamed from: v, reason: collision with root package name */
    public static final Vc.c f42252v;

    /* renamed from: w, reason: collision with root package name */
    public static final Vc.c f42253w;

    /* renamed from: x, reason: collision with root package name */
    public static final Vc.c f42254x;

    /* renamed from: y, reason: collision with root package name */
    public static final Vc.c f42255y;

    /* renamed from: z, reason: collision with root package name */
    public static final Vc.c f42256z;

    static {
        GservicesValue<Boolean> value = GservicesValue.value("analytics.service_enabled", false);
        Boolean bool = Boolean.FALSE;
        Preconditions.checkNotNull(value);
        f42234a = new Vc.c(GservicesValue.value("analytics.service_client_enabled", true), Boolean.TRUE);
        f42235b = Vc.c.c("analytics.log_tag", "GAv4", "GAv4-SVC");
        Vc.c.b("analytics.max_tokens", 60L, 60L);
        Preconditions.checkNotNull(GservicesValue.value("analytics.tokens_per_sec", Float.valueOf(0.5f)));
        f42236c = Vc.c.a(2000, 20000, "analytics.max_stored_hits");
        Vc.c.a(2000, 2000, "analytics.max_stored_hits_per_app");
        Vc.c.a(100, 100, "analytics.max_stored_properties_per_app");
        f42237d = Vc.c.b("analytics.local_dispatch_millis", 1800000L, 120000L);
        f42238e = Vc.c.b("analytics.initial_local_dispatch_millis", 5000L, 5000L);
        Vc.c.b("analytics.min_local_dispatch_millis", 120000L, 120000L);
        Vc.c.b("analytics.max_local_dispatch_millis", 7200000L, 7200000L);
        f42239f = Vc.c.b("analytics.dispatch_alarm_millis", 7200000L, 7200000L);
        f42240g = Vc.c.b("analytics.max_dispatch_alarm_millis", 32400000L, 32400000L);
        f42241h = Vc.c.a(20, 20, "analytics.max_hits_per_dispatch");
        f42242i = Vc.c.a(20, 20, "analytics.max_hits_per_batch");
        f42243j = Vc.c.c("analytics.insecure_host", "http://www.google-analytics.com", "http://www.google-analytics.com");
        f42244k = Vc.c.c("analytics.secure_host", "https://ssl.google-analytics.com", "https://ssl.google-analytics.com");
        f42245l = Vc.c.c("analytics.simple_endpoint", "/collect", "/collect");
        m = Vc.c.c("analytics.batching_endpoint", "/batch", "/batch");
        n = Vc.c.a(2036, 2036, "analytics.max_get_length");
        f42246o = Vc.c.c("analytics.batching_strategy.k", "BATCH_BY_COUNT", "BATCH_BY_COUNT");
        f42247p = Vc.c.c("analytics.compression_strategy.k", "GZIP", "GZIP");
        Vc.c.a(20, 20, "analytics.max_hits_per_request.k");
        f42248q = Vc.c.a(JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE, JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE, "analytics.max_hit_length.k");
        f42249r = Vc.c.a(JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE, JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE, "analytics.max_post_length.k");
        f42250s = Vc.c.a(JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE, JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE, "analytics.max_batch_post_length");
        f42251t = Vc.c.c("analytics.fallback_responses.k", "404,502", "404,502");
        u = Vc.c.a(3600, 3600, "analytics.batch_retry_interval.seconds.k");
        Vc.c.b("analytics.service_monitor_interval", 86400000L, 86400000L);
        f42252v = Vc.c.a(60000, 60000, "analytics.http_connection.connect_timeout_millis");
        f42253w = Vc.c.a(61000, 61000, "analytics.http_connection.read_timeout_millis");
        f42254x = Vc.c.b("analytics.campaigns.time_limit", 86400000L, 86400000L);
        Vc.c.c("analytics.first_party_experiment_id", "", "");
        Vc.c.a(0, 0, "analytics.first_party_experiment_variant");
        f42255y = new Vc.c(GservicesValue.value("analytics.test.disable_receiver", false), bool);
        f42256z = Vc.c.b("analytics.service_client.idle_disconnect_millis", 10000L, 10000L);
        f42229A = Vc.c.b("analytics.service_client.connect_timeout_millis", 5000L, 5000L);
        Vc.c.b("analytics.service_client.second_connect_delay_millis", 5000L, 5000L);
        Vc.c.b("analytics.service_client.unexpected_reconnect_millis", 60000L, 60000L);
        f42230B = Vc.c.b("analytics.service_client.reconnect_throttle_millis", 1800000L, 1800000L);
        f42231C = Vc.c.b("analytics.monitoring.sample_period_millis", 86400000L, 86400000L);
        f42232D = Vc.c.b("analytics.initialization_warning_threshold", 5000L, 5000L);
        f42233E = new Vc.c(GservicesValue.value("analytics.gcm_task_service", false), bool);
    }
}
