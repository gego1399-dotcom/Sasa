package nc;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.internal.measurement.C2117a2;
import com.google.android.gms.internal.measurement.F4;
import com.google.android.gms.internal.measurement.K4;
import com.google.android.gms.internal.measurement.L4;
import com.google.android.gms.internal.measurement.M4;
import com.google.android.gms.internal.measurement.N3;
import com.google.android.gms.internal.measurement.N4;
import com.google.android.gms.internal.measurement.O3;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.measurement.internal.zzah;
import com.google.android.gms.measurement.internal.zzbh;
import com.google.android.gms.measurement.internal.zzoh;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import io.sentry.SentryBaseEvent;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* renamed from: nc.k, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4395k extends y1 {

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f52705g = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};

    /* renamed from: h, reason: collision with root package name */
    public static final String[] f52706h = {"associated_row_id", "ALTER TABLE upload_queue ADD COLUMN associated_row_id INTEGER;", "last_upload_timestamp", "ALTER TABLE upload_queue ADD COLUMN last_upload_timestamp INTEGER;"};

    /* renamed from: i, reason: collision with root package name */
    public static final String[] f52707i = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};

    /* renamed from: j, reason: collision with root package name */
    public static final String[] f52708j = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;", "sgtm_upload_enabled", "ALTER TABLE apps ADD COLUMN sgtm_upload_enabled INTEGER;", "target_os_version", "ALTER TABLE apps ADD COLUMN target_os_version INTEGER;", "session_stitching_token_hash", "ALTER TABLE apps ADD COLUMN session_stitching_token_hash INTEGER;", "ad_services_version", "ALTER TABLE apps ADD COLUMN ad_services_version INTEGER;", "unmatched_first_open_without_ad_id", "ALTER TABLE apps ADD COLUMN unmatched_first_open_without_ad_id INTEGER;", "npa_metadata_value", "ALTER TABLE apps ADD COLUMN npa_metadata_value INTEGER;", "attribution_eligibility_status", "ALTER TABLE apps ADD COLUMN attribution_eligibility_status INTEGER;", "sgtm_preview_key", "ALTER TABLE apps ADD COLUMN sgtm_preview_key TEXT;", "dma_consent_state", "ALTER TABLE apps ADD COLUMN dma_consent_state INTEGER;", "daily_realtime_dcu_count", "ALTER TABLE apps ADD COLUMN daily_realtime_dcu_count INTEGER;", "bundle_delivery_index", "ALTER TABLE apps ADD COLUMN bundle_delivery_index INTEGER;", "serialized_npa_metadata", "ALTER TABLE apps ADD COLUMN serialized_npa_metadata TEXT;", "unmatched_pfo", "ALTER TABLE apps ADD COLUMN unmatched_pfo INTEGER;", "unmatched_uwa", "ALTER TABLE apps ADD COLUMN unmatched_uwa INTEGER;", "ad_campaign_info", "ALTER TABLE apps ADD COLUMN ad_campaign_info BLOB;", "daily_registered_triggers_count", "ALTER TABLE apps ADD COLUMN daily_registered_triggers_count INTEGER;", "client_upload_eligibility", "ALTER TABLE apps ADD COLUMN client_upload_eligibility INTEGER;", "gmp_version_for_remote_config", "ALTER TABLE apps ADD COLUMN gmp_version_for_remote_config INTEGER;", "last_diagnostics_signal_upload_timestamp", "ALTER TABLE apps ADD COLUMN last_diagnostics_signal_upload_timestamp INTEGER;"};

    /* renamed from: k, reason: collision with root package name */
    public static final String[] f52709k = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;", "elapsed_time", "ALTER TABLE raw_events ADD COLUMN elapsed_time INTEGER;"};

    /* renamed from: l, reason: collision with root package name */
    public static final String[] f52710l = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};
    public static final String[] m = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};
    public static final String[] n = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* renamed from: o, reason: collision with root package name */
    public static final String[] f52711o = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};

    /* renamed from: p, reason: collision with root package name */
    public static final String[] f52712p = {"consent_source", "ALTER TABLE consent_settings ADD COLUMN consent_source INTEGER;", "dma_consent_settings", "ALTER TABLE consent_settings ADD COLUMN dma_consent_settings TEXT;", "storage_consent_at_bundling", "ALTER TABLE consent_settings ADD COLUMN storage_consent_at_bundling TEXT;"};

    /* renamed from: q, reason: collision with root package name */
    public static final String[] f52713q = {"idempotent", "CREATE INDEX IF NOT EXISTS trigger_uris_index ON trigger_uris (app_id);"};

    /* renamed from: e, reason: collision with root package name */
    public final C4392j f52714e;

    /* renamed from: f, reason: collision with root package name */
    public final N f52715f;

    public C4395k(E1 e12) {
        super(e12);
        this.f52715f = new N(((C4390i0) this.f50144b).f52678l);
        ((C4390i0) this.f50144b).getClass();
        this.f52714e = new C4392j(this, ((C4390i0) this.f50144b).f52668b);
    }

    public static final String g0(List list) {
        return list.isEmpty() ? "" : A.B.m(" AND (upload_type IN (", TextUtils.join(", ", list), "))");
    }

    public static final void o0(ContentValues contentValues, Object obj) {
        Preconditions.checkNotEmpty(AppMeasurementSdk.ConditionalUserProperty.VALUE);
        Preconditions.checkNotNull(obj);
        if (obj instanceof String) {
            contentValues.put(AppMeasurementSdk.ConditionalUserProperty.VALUE, (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put(AppMeasurementSdk.ConditionalUserProperty.VALUE, (Long) obj);
        } else {
            if (!(obj instanceof Double)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            contentValues.put(AppMeasurementSdk.ConditionalUserProperty.VALUE, (Double) obj);
        }
    }

    public final boolean A0(zzah zzahVar) {
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        Preconditions.checkNotNull(zzahVar);
        B();
        C();
        String str = zzahVar.f30808a;
        Preconditions.checkNotNull(str);
        if (x0(str, zzahVar.f30810c.f30839b) == null) {
            long X10 = X("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str});
            c4390i0.getClass();
            if (X10 >= 1000) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str);
        contentValues.put("origin", zzahVar.f30809b);
        contentValues.put("name", zzahVar.f30810c.f30839b);
        o0(contentValues, Preconditions.checkNotNull(zzahVar.f30810c.f()));
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.ACTIVE, Boolean.valueOf(zzahVar.f30812e));
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME, zzahVar.f30813f);
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT, Long.valueOf(zzahVar.f30815h));
        zzbh zzbhVar = zzahVar.f30814g;
        K1 k12 = c4390i0.f52676j;
        S s6 = c4390i0.f52673g;
        C4390i0.k(k12);
        contentValues.put("timed_out_event", K1.j0(zzbhVar));
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, Long.valueOf(zzahVar.f30811d));
        C4390i0.k(k12);
        contentValues.put("triggered_event", K1.j0(zzahVar.f30816i));
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_TIMESTAMP, Long.valueOf(zzahVar.f30810c.f30840c));
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE, Long.valueOf(zzahVar.f30817j));
        contentValues.put("expired_event", K1.j0(zzahVar.f30818k));
        try {
            if (s0().insertWithOnConflict("conditional_properties", null, contentValues, 5) != -1) {
                return true;
            }
            C4390i0.m(s6);
            s6.f52428g.c(S.J(str), "Failed to insert/update conditional user property (got -1)");
            return true;
        } catch (SQLiteException e10) {
            C4390i0.m(s6);
            s6.f52428g.d(S.J(str), e10, "Error storing conditional user property");
            return true;
        }
    }

    /* JADX WARN: Not initialized variable reg: 10, insn: 0x00f6: MOVE (r9 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]), block:B:37:0x00f6 */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.measurement.internal.zzah B0(java.lang.String r27, java.lang.String r28) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.C4395k.B0(java.lang.String, java.lang.String):com.google.android.gms.measurement.internal.zzah");
    }

    public final void C0(String str, String str2) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        B();
        C();
        try {
            s0().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e10) {
            C4390i0 c4390i0 = (C4390i0) this.f50144b;
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.f52428g.e("Error deleting conditional property", S.J(str), c4390i0.f52677k.c(str2), e10);
        }
    }

    public final List D0(String str, String str2, String str3) {
        Preconditions.checkNotEmpty(str);
        B();
        C();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb2 = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb2.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(String.valueOf(str3).concat("*"));
            sb2.append(" and name glob ?");
        }
        return E0(sb2.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    @Override // nc.y1
    public final void E() {
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        if (c4390i0.f52671e.M(null, AbstractC4427z.f52956e1)) {
            C4384g0 c4384g0 = c4390i0.f52674h;
            C4390i0.m(c4384g0);
            c4384g0.K(new g3.n(18, this));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0056, code lost:
    
        r3 = r2.f52673g;
        nc.C4390i0.m(r3);
        r3.f52428g.c(1000, "Read more than the max allowed conditional properties, ignoring extra");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List E0(java.lang.String r29, java.lang.String[] r30) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.C4395k.E0(java.lang.String, java.lang.String[]):java.util.List");
    }

    public final long F(String str, L4 l42, String str2, Map map, U0 u02, Long l10) {
        int delete;
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        B();
        C();
        Preconditions.checkNotNull(l42);
        Preconditions.checkNotEmpty(str);
        B();
        C();
        if (m0()) {
            E1 e12 = this.f52883c;
            long g8 = e12.f52288j.f52736g.g();
            Clock clock = c4390i0.f52678l;
            S s6 = c4390i0.f52673g;
            long elapsedRealtime = clock.elapsedRealtime();
            if (Math.abs(elapsedRealtime - g8) > ((Long) AbstractC4427z.f52917M.a(null)).longValue()) {
                e12.f52288j.f52736g.h(elapsedRealtime);
                B();
                C();
                if (m0() && (delete = s0().delete("upload_queue", f0(), new String[0])) > 0) {
                    C4390i0.m(s6);
                    s6.f52434o.c(Integer.valueOf(delete), "Deleted stale MeasurementBatch rows from upload_queue. rowsDeleted");
                }
                Preconditions.checkNotEmpty(str);
                B();
                C();
                try {
                    int K5 = c4390i0.f52671e.K(str, AbstractC4427z.f52893A);
                    if (K5 > 0) {
                        s0().delete("upload_queue", "rowid in (SELECT rowid FROM upload_queue WHERE app_id=? ORDER BY rowid DESC LIMIT -1 OFFSET ?)", new String[]{str, String.valueOf(K5)});
                    }
                } catch (SQLiteException e10) {
                    C4390i0.m(s6);
                    s6.f52428g.d(S.J(str), e10, "Error deleting over the limit queued batches. appId");
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            String str3 = (String) entry.getKey();
            String str4 = (String) entry.getValue();
            StringBuilder sb2 = new StringBuilder(Rh.C.f(1, str3) + String.valueOf(str4).length());
            sb2.append(str3);
            sb2.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb2.append(str4);
            arrayList.add(sb2.toString());
        }
        byte[] a2 = l42.a();
        ContentValues contentValues = new ContentValues();
        contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str);
        contentValues.put("measurement_batch", a2);
        contentValues.put("upload_uri", str2);
        contentValues.put("upload_headers", TextUtils.join("\r\n", arrayList));
        contentValues.put("upload_type", Integer.valueOf(u02.f52454a));
        Clock clock2 = c4390i0.f52678l;
        S s10 = c4390i0.f52673g;
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, Long.valueOf(clock2.currentTimeMillis()));
        contentValues.put("retry_count", (Integer) 0);
        if (l10 != null) {
            contentValues.put("associated_row_id", l10);
        }
        try {
            long insert = s0().insert("upload_queue", null, contentValues);
            if (insert != -1) {
                return insert;
            }
            C4390i0.m(s10);
            s10.f52428g.c(str, "Failed to insert MeasurementBatch (got -1) to upload_queue. appId");
            return -1L;
        } catch (SQLiteException e11) {
            C4390i0.m(s10);
            s10.f52428g.d(str, e11, "Error storing MeasurementBatch to upload_queue. appId");
            return -1L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0405  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final nc.X F0(java.lang.String r54) {
        /*
            Method dump skipped, instructions count: 1039
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.C4395k.F0(java.lang.String):nc.X");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List G(java.lang.String r19, com.google.android.gms.measurement.internal.zzoo r20, int r21) {
        /*
            r18 = this;
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r19)
            r18.B()
            r18.C()
            java.lang.String r0 = " AND NOT "
            java.lang.String r1 = "app_id=?"
            r2 = 0
            android.database.sqlite.SQLiteDatabase r3 = r18.s0()     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            java.lang.String r4 = "upload_queue"
            java.lang.String r5 = "rowId"
            java.lang.String r6 = "app_id"
            java.lang.String r7 = "measurement_batch"
            java.lang.String r8 = "upload_uri"
            java.lang.String r9 = "upload_headers"
            java.lang.String r10 = "upload_type"
            java.lang.String r11 = "retry_count"
            java.lang.String r12 = "creation_timestamp"
            java.lang.String r13 = "associated_row_id"
            java.lang.String r14 = "last_upload_timestamp"
            java.lang.String[] r5 = new java.lang.String[]{r5, r6, r7, r8, r9, r10, r11, r12, r13, r14}     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            r6 = r20
            java.util.List r6 = r6.f30836a     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            java.lang.String r6 = g0(r6)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            java.lang.String r7 = r18.f0()     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            int r8 = r6.length()     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            int r8 = r8 + 17
            int r9 = r7.length()     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            int r8 = r8 + r9
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            r9.<init>(r8)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            r9.append(r1)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            r9.append(r6)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            r9.append(r0)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            r9.append(r7)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            java.lang.String r6 = r9.toString()     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            java.lang.String[] r7 = new java.lang.String[]{r19}     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            java.lang.String r10 = "creation_timestamp ASC"
            if (r21 <= 0) goto L66
            java.lang.String r0 = java.lang.String.valueOf(r21)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            r11 = r0
            goto L67
        L66:
            r11 = r2
        L67:
            r8 = 0
            r9 = 0
            android.database.Cursor r2 = r3.query(r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            r0.<init>()     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
        L72:
            boolean r1 = r2.moveToNext()     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            if (r1 == 0) goto Lb9
            r1 = 0
            long r5 = r2.getLong(r1)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            r1 = 2
            byte[] r7 = r2.getBlob(r1)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            r1 = 3
            java.lang.String r8 = r2.getString(r1)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            r1 = 4
            java.lang.String r9 = r2.getString(r1)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            r1 = 5
            int r10 = r2.getInt(r1)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            r1 = 6
            int r11 = r2.getInt(r1)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            r1 = 7
            long r12 = r2.getLong(r1)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            r1 = 8
            long r14 = r2.getLong(r1)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            r1 = 9
            long r16 = r2.getLong(r1)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            r3 = r18
            r4 = r19
            nc.G1 r1 = r3.e0(r4, r5, r7, r8, r9, r10, r11, r12, r14, r16)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            if (r1 == 0) goto L72
            r0.add(r1)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            goto L72
        Lb5:
            r0 = move-exception
            goto Lbc
        Lb7:
            r0 = move-exception
            goto Lbf
        Lb9:
            r3 = r18
            goto Ld5
        Lbc:
            r3 = r18
            goto Ldc
        Lbf:
            r3 = r18
            java.lang.Object r1 = r3.f50144b     // Catch: java.lang.Throwable -> Ldb
            nc.i0 r1 = (nc.C4390i0) r1     // Catch: java.lang.Throwable -> Ldb
            nc.S r1 = r1.f52673g     // Catch: java.lang.Throwable -> Ldb
            nc.C4390i0.m(r1)     // Catch: java.lang.Throwable -> Ldb
            Kl.b r1 = r1.f52428g     // Catch: java.lang.Throwable -> Ldb
            java.lang.String r4 = "Error to querying MeasurementBatch from upload_queue. appId"
            r5 = r19
            r1.d(r5, r0, r4)     // Catch: java.lang.Throwable -> Ldb
            java.util.List r0 = java.util.Collections.EMPTY_LIST     // Catch: java.lang.Throwable -> Ldb
        Ld5:
            if (r2 == 0) goto Lda
            r2.close()
        Lda:
            return r0
        Ldb:
            r0 = move-exception
        Ldc:
            if (r2 == 0) goto Le1
            r2.close()
        Le1:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.C4395k.G(java.lang.String, com.google.android.gms.measurement.internal.zzoo, int):java.util.List");
    }

    public final void G0(X x10, boolean z5) {
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        Preconditions.checkNotNull(x10);
        B();
        C();
        String E10 = x10.E();
        C4390i0 c4390i02 = x10.f52495a;
        Preconditions.checkNotNull(E10);
        ContentValues contentValues = new ContentValues();
        contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, E10);
        EnumC4414s0 enumC4414s0 = EnumC4414s0.ANALYTICS_STORAGE;
        E1 e12 = this.f52883c;
        if (z5) {
            contentValues.put("app_instance_id", (String) null);
        } else if (e12.f(E10).i(enumC4414s0)) {
            contentValues.put("app_instance_id", x10.F());
        }
        contentValues.put("gmp_app_id", x10.H());
        if (e12.f(E10).i(EnumC4414s0.AD_STORAGE)) {
            C4384g0 c4384g0 = c4390i02.f52674h;
            C4390i0.m(c4384g0);
            c4384g0.B();
            contentValues.put("resettable_device_id_hash", x10.f52499e);
        }
        C4384g0 c4384g02 = c4390i02.f52674h;
        C4390i0.m(c4384g02);
        c4384g02.B();
        contentValues.put("last_bundle_index", Long.valueOf(x10.f52501g));
        C4384g0 c4384g03 = c4390i02.f52674h;
        C4390i0.m(c4384g03);
        c4384g03.B();
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(x10.f52502h));
        C4384g0 c4384g04 = c4390i02.f52674h;
        C4390i0.m(c4384g04);
        c4384g04.B();
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(x10.f52503i));
        contentValues.put("app_version", x10.O());
        C4384g0 c4384g05 = c4390i02.f52674h;
        C4390i0.m(c4384g05);
        c4384g05.B();
        contentValues.put("app_store", x10.f52506l);
        C4384g0 c4384g06 = c4390i02.f52674h;
        C4390i0.m(c4384g06);
        c4384g06.B();
        contentValues.put("gmp_version", Long.valueOf(x10.m));
        C4384g0 c4384g07 = c4390i02.f52674h;
        C4390i0.m(c4384g07);
        c4384g07.B();
        contentValues.put("dev_cert_hash", Long.valueOf(x10.n));
        C4384g0 c4384g08 = c4390i02.f52674h;
        C4390i0.m(c4384g08);
        c4384g08.B();
        contentValues.put("measurement_enabled", Boolean.valueOf(x10.f52507o));
        C4384g0 c4384g09 = c4390i02.f52674h;
        C4384g0 c4384g010 = c4390i02.f52674h;
        C4390i0.m(c4384g09);
        c4384g09.B();
        contentValues.put("day", Long.valueOf(x10.f52485K));
        C4390i0.m(c4384g010);
        c4384g010.B();
        contentValues.put("daily_public_events_count", Long.valueOf(x10.f52486L));
        C4390i0.m(c4384g010);
        c4384g010.B();
        contentValues.put("daily_events_count", Long.valueOf(x10.f52487M));
        C4390i0.m(c4384g010);
        c4384g010.B();
        contentValues.put("daily_conversions_count", Long.valueOf(x10.f52488N));
        C4384g0 c4384g011 = c4390i02.f52674h;
        C4390i0.m(c4384g011);
        c4384g011.B();
        contentValues.put("config_fetched_time", Long.valueOf(x10.f52493S));
        C4384g0 c4384g012 = c4390i02.f52674h;
        C4390i0.m(c4384g012);
        c4384g012.B();
        contentValues.put("failed_config_fetch_time", Long.valueOf(x10.f52494T));
        contentValues.put("app_version_int", Long.valueOf(x10.Q()));
        contentValues.put("firebase_instance_id", x10.K());
        C4390i0.m(c4384g010);
        c4384g010.B();
        contentValues.put("daily_error_events_count", Long.valueOf(x10.f52489O));
        C4390i0.m(c4384g010);
        c4384g010.B();
        contentValues.put("daily_realtime_events_count", Long.valueOf(x10.f52490P));
        C4390i0.m(c4384g010);
        c4384g010.B();
        contentValues.put("health_monitor_sample", x10.f52491Q);
        contentValues.put("android_id", (Long) 0L);
        C4384g0 c4384g013 = c4390i02.f52674h;
        C4390i0.m(c4384g013);
        c4384g013.B();
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(x10.f52508p));
        contentValues.put("dynamite_version", Long.valueOf(x10.b()));
        if (e12.f(E10).i(enumC4414s0)) {
            C4384g0 c4384g014 = c4390i02.f52674h;
            C4390i0.m(c4384g014);
            c4384g014.B();
            contentValues.put("session_stitching_token", x10.f52512t);
        }
        contentValues.put("sgtm_upload_enabled", Boolean.valueOf(x10.z()));
        C4384g0 c4384g015 = c4390i02.f52674h;
        C4390i0.m(c4384g015);
        c4384g015.B();
        contentValues.put("target_os_version", Long.valueOf(x10.f52513v));
        C4384g0 c4384g016 = c4390i02.f52674h;
        C4390i0.m(c4384g016);
        c4384g016.B();
        contentValues.put("session_stitching_token_hash", Long.valueOf(x10.f52514w));
        C2117a2.a();
        C4380f c4380f = c4390i0.f52671e;
        S s6 = c4390i0.f52673g;
        if (c4380f.M(E10, AbstractC4427z.f52922O0)) {
            C4384g0 c4384g017 = c4390i02.f52674h;
            C4390i0.m(c4384g017);
            c4384g017.B();
            contentValues.put("ad_services_version", Integer.valueOf(x10.f52515x));
            C4384g0 c4384g018 = c4390i02.f52674h;
            C4390i0.m(c4384g018);
            c4384g018.B();
            contentValues.put("attribution_eligibility_status", Long.valueOf(x10.f52476B));
        }
        C4384g0 c4384g019 = c4390i02.f52674h;
        C4390i0.m(c4384g019);
        c4384g019.B();
        contentValues.put("unmatched_first_open_without_ad_id", Boolean.valueOf(x10.f52516y));
        contentValues.put("npa_metadata_value", x10.x());
        C4384g0 c4384g020 = c4390i02.f52674h;
        C4390i0.m(c4384g020);
        c4384g020.B();
        contentValues.put("bundle_delivery_index", Long.valueOf(x10.f52480F));
        contentValues.put("sgtm_preview_key", x10.D());
        C4390i0.m(c4384g010);
        c4384g010.B();
        contentValues.put("dma_consent_state", Integer.valueOf(x10.f52478D));
        C4390i0.m(c4384g010);
        c4384g010.B();
        contentValues.put("daily_realtime_dcu_count", Integer.valueOf(x10.f52479E));
        contentValues.put("serialized_npa_metadata", x10.s());
        contentValues.put("client_upload_eligibility", Integer.valueOf(x10.t()));
        C4384g0 c4384g021 = c4390i02.f52674h;
        C4390i0.m(c4384g021);
        c4384g021.B();
        ArrayList arrayList = x10.f52511s;
        if (arrayList != null) {
            if (arrayList.isEmpty()) {
                C4390i0.m(s6);
                s6.f52431j.c(E10, "Safelisted events should not be an empty list. appId");
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", arrayList));
            }
        }
        if (c4380f.M(null, AbstractC4427z.f52914K0) && !contentValues.containsKey("safelisted_events")) {
            contentValues.put("safelisted_events", (String) null);
        }
        C4384g0 c4384g022 = c4390i02.f52674h;
        C4390i0.m(c4384g022);
        c4384g022.B();
        contentValues.put("unmatched_pfo", x10.f52517z);
        C4384g0 c4384g023 = c4390i02.f52674h;
        C4390i0.m(c4384g023);
        c4384g023.B();
        contentValues.put("unmatched_uwa", x10.f52475A);
        C4384g0 c4384g024 = c4390i02.f52674h;
        C4390i0.m(c4384g024);
        c4384g024.B();
        contentValues.put("ad_campaign_info", x10.f52482H);
        if (c4380f.M(E10, AbstractC4427z.f52971j1)) {
            C4384g0 c4384g025 = c4390i02.f52674h;
            C4390i0.m(c4384g025);
            c4384g025.B();
            contentValues.put("last_diagnostics_signal_upload_timestamp", Long.valueOf(x10.f52484J));
        }
        try {
            SQLiteDatabase s02 = s0();
            if (s02.update("apps", contentValues, "app_id = ?", new String[]{E10}) == 0 && s02.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                C4390i0.m(s6);
                s6.f52428g.c(S.J(E10), "Failed to insert/update app (got -1). appId");
            }
        } catch (SQLiteException e10) {
            C4390i0.m(s6);
            s6.f52428g.d(S.J(E10), e10, "Error storing app. appId");
        }
    }

    public final boolean H(String str) {
        U0[] u0Arr = {U0.GOOGLE_SIGNAL};
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(u0Arr[0].f52454a));
        String g02 = g0(arrayList);
        String f02 = f0();
        return X(A.B.r(new StringBuilder((g02.length() + 61) + f02.length()), "SELECT COUNT(1) > 0 FROM upload_queue WHERE app_id=?", g02, " AND NOT ", f02), new String[]{str}) != 0;
    }

    public final C4386h H0(long j10, String str, boolean z5, boolean z6, boolean z10, boolean z11) {
        return I0(j10, str, 1L, false, false, z5, false, z6, z10, z11);
    }

    public final void I(Long l10) {
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        B();
        C();
        Preconditions.checkNotNull(l10);
        try {
            if (s0().delete("upload_queue", "rowid=?", new String[]{l10.toString()}) != 1) {
                S s6 = c4390i0.f52673g;
                C4390i0.m(s6);
                s6.f52431j.b("Deleted fewer rows from upload_queue than expected");
            }
        } catch (SQLiteException e10) {
            S s10 = c4390i0.f52673g;
            C4390i0.m(s10);
            s10.f52428g.c(e10, "Failed to delete a MeasurementBatch in a upload_queue table");
            throw e10;
        }
    }

    public final C4386h I0(long j10, String str, long j11, boolean z5, boolean z6, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        Preconditions.checkNotEmpty(str);
        B();
        C();
        String[] strArr = {str};
        C4386h c4386h = new C4386h();
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase s02 = s0();
                cursor = s02.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count", "daily_realtime_dcu_count", "daily_registered_triggers_count"}, "app_id=?", new String[]{str}, null, null, null);
                if (cursor.moveToFirst()) {
                    if (cursor.getLong(0) == j10) {
                        c4386h.f52646b = cursor.getLong(1);
                        c4386h.f52645a = cursor.getLong(2);
                        c4386h.f52647c = cursor.getLong(3);
                        c4386h.f52648d = cursor.getLong(4);
                        c4386h.f52649e = cursor.getLong(5);
                        c4386h.f52650f = cursor.getLong(6);
                        c4386h.f52651g = cursor.getLong(7);
                    }
                    if (z5) {
                        c4386h.f52646b += j11;
                    }
                    if (z6) {
                        c4386h.f52645a += j11;
                    }
                    if (z10) {
                        c4386h.f52647c += j11;
                    }
                    if (z11) {
                        c4386h.f52648d += j11;
                    }
                    if (z12) {
                        c4386h.f52649e += j11;
                    }
                    if (z13) {
                        c4386h.f52650f += j11;
                    }
                    if (z14) {
                        c4386h.f52651g += j11;
                    }
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("day", Long.valueOf(j10));
                    contentValues.put("daily_public_events_count", Long.valueOf(c4386h.f52645a));
                    contentValues.put("daily_events_count", Long.valueOf(c4386h.f52646b));
                    contentValues.put("daily_conversions_count", Long.valueOf(c4386h.f52647c));
                    contentValues.put("daily_error_events_count", Long.valueOf(c4386h.f52648d));
                    contentValues.put("daily_realtime_events_count", Long.valueOf(c4386h.f52649e));
                    contentValues.put("daily_realtime_dcu_count", Long.valueOf(c4386h.f52650f));
                    contentValues.put("daily_registered_triggers_count", Long.valueOf(c4386h.f52651g));
                    s02.update("apps", contentValues, "app_id=?", strArr);
                } else {
                    S s6 = c4390i0.f52673g;
                    C4390i0.m(s6);
                    s6.f52431j.c(S.J(str), "Not updating daily counts, app is not known. appId");
                }
            } catch (SQLiteException e10) {
                S s10 = c4390i0.f52673g;
                C4390i0.m(s10);
                s10.f52428g.d(S.J(str), e10, "Error updating daily counts. appId");
            }
            if (cursor != null) {
                cursor.close();
            }
            return c4386h;
        } catch (Throwable th2) {
            if (0 != 0) {
                cursor.close();
            }
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String J() {
        /*
            r6 = this;
            android.database.sqlite.SQLiteDatabase r0 = r6.s0()
            r1 = 0
            java.lang.String r2 = "select app_id from queue order by has_realtime desc, rowid asc limit 1;"
            android.database.Cursor r0 = r0.rawQuery(r2, r1)     // Catch: java.lang.Throwable -> L22 android.database.sqlite.SQLiteException -> L24
            boolean r2 = r0.moveToFirst()     // Catch: java.lang.Throwable -> L1a android.database.sqlite.SQLiteException -> L1c
            if (r2 == 0) goto L37
            r2 = 0
            java.lang.String r1 = r0.getString(r2)     // Catch: java.lang.Throwable -> L1a android.database.sqlite.SQLiteException -> L1c
            r0.close()
            return r1
        L1a:
            r1 = move-exception
            goto L1e
        L1c:
            r2 = move-exception
            goto L27
        L1e:
            r5 = r1
            r1 = r0
            r0 = r5
            goto L3d
        L22:
            r0 = move-exception
            goto L3d
        L24:
            r0 = move-exception
            r2 = r0
            r0 = r1
        L27:
            java.lang.Object r3 = r6.f50144b     // Catch: java.lang.Throwable -> L1a
            nc.i0 r3 = (nc.C4390i0) r3     // Catch: java.lang.Throwable -> L1a
            nc.S r3 = r3.f52673g     // Catch: java.lang.Throwable -> L1a
            nc.C4390i0.m(r3)     // Catch: java.lang.Throwable -> L1a
            Kl.b r3 = r3.f52428g     // Catch: java.lang.Throwable -> L1a
            java.lang.String r4 = "Database error getting next bundle app id"
            r3.c(r2, r4)     // Catch: java.lang.Throwable -> L1a
        L37:
            if (r0 == 0) goto L3c
            r0.close()
        L3c:
            return r1
        L3d:
            if (r1 == 0) goto L42
            r1.close()
        L42:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.C4395k.J():java.lang.String");
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x006c: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:27:0x006c */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final dc.C2914i0 J0(java.lang.String r12) {
        /*
            r11 = this;
            java.lang.Object r0 = r11.f50144b
            r1 = r0
            nc.i0 r1 = (nc.C4390i0) r1
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r12)
            r11.B()
            r11.C()
            r2 = 0
            android.database.sqlite.SQLiteDatabase r3 = r11.s0()     // Catch: java.lang.Throwable -> L6e android.database.sqlite.SQLiteException -> L71
            java.lang.String r4 = "apps"
            java.lang.String r0 = "remote_config"
            java.lang.String r5 = "config_last_modified_time"
            java.lang.String r6 = "e_tag"
            java.lang.String[] r5 = new java.lang.String[]{r0, r5, r6}     // Catch: java.lang.Throwable -> L6e android.database.sqlite.SQLiteException -> L71
            java.lang.String r6 = "app_id=?"
            java.lang.String[] r7 = new java.lang.String[]{r12}     // Catch: java.lang.Throwable -> L6e android.database.sqlite.SQLiteException -> L71
            r9 = 0
            r10 = 0
            r8 = 0
            android.database.Cursor r3 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L6e android.database.sqlite.SQLiteException -> L71
            boolean r0 = r3.moveToFirst()     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            if (r0 != 0) goto L33
            goto L83
        L33:
            r0 = 0
            byte[] r0 = r3.getBlob(r0)     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            r4 = 1
            java.lang.String r4 = r3.getString(r4)     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            r5 = 2
            java.lang.String r5 = r3.getString(r5)     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            boolean r6 = r3.moveToNext()     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            if (r6 == 0) goto L5e
            nc.S r6 = r1.f52673g     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            nc.C4390i0.m(r6)     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            Kl.b r6 = r6.f52428g     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            java.lang.String r7 = "Got multiple records for app config, expected one. appId"
            nc.Q r8 = nc.S.J(r12)     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            r6.c(r8, r7)     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            goto L5e
        L59:
            r0 = move-exception
            r12 = r0
            goto L6c
        L5c:
            r0 = move-exception
            goto L73
        L5e:
            if (r0 != 0) goto L61
            goto L83
        L61:
            dc.i0 r6 = new dc.i0     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            r7 = 13
            r6.<init>(r7, r0, r5, r4)     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            r3.close()
            return r6
        L6c:
            r2 = r3
            goto L89
        L6e:
            r0 = move-exception
            r12 = r0
            goto L89
        L71:
            r0 = move-exception
            r3 = r2
        L73:
            nc.S r1 = r1.f52673g     // Catch: java.lang.Throwable -> L59
            nc.C4390i0.m(r1)     // Catch: java.lang.Throwable -> L59
            Kl.b r1 = r1.f52428g     // Catch: java.lang.Throwable -> L59
            java.lang.String r4 = "Error querying remote config. appId"
            nc.Q r12 = nc.S.J(r12)     // Catch: java.lang.Throwable -> L59
            r1.d(r12, r0, r4)     // Catch: java.lang.Throwable -> L59
        L83:
            if (r3 == 0) goto L88
            r3.close()
        L88:
            return r2
        L89:
            if (r2 == 0) goto L8e
            r2.close()
        L8e:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.C4395k.J0(java.lang.String):dc.i0");
    }

    public final void K(long j10) {
        B();
        C();
        try {
            if (s0().delete("queue", "rowid=?", new String[]{String.valueOf(j10)}) == 1) {
            } else {
                throw new SQLiteException("Deleted fewer rows from queue than expected");
            }
        } catch (SQLiteException e10) {
            S s6 = ((C4390i0) this.f50144b).f52673g;
            C4390i0.m(s6);
            s6.f52428g.c(e10, "Failed to delete a bundle in a queue table");
            throw e10;
        }
    }

    public final void K0(N4 n42, boolean z5) {
        B();
        C();
        Preconditions.checkNotNull(n42);
        Preconditions.checkNotEmpty(n42.s());
        Preconditions.checkState(n42.f2());
        L();
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        Clock clock = c4390i0.f52678l;
        S s6 = c4390i0.f52673g;
        long currentTimeMillis = clock.currentTimeMillis();
        long g22 = n42.g2();
        C4425y c4425y = AbstractC4427z.f52927R;
        if (g22 < currentTimeMillis - ((Long) c4425y.a(null)).longValue() || n42.g2() > ((Long) c4425y.a(null)).longValue() + currentTimeMillis) {
            C4390i0.m(s6);
            s6.f52431j.e("Storing bundle outside of the max uploading time span. appId, now, timestamp", S.J(n42.s()), Long.valueOf(currentTimeMillis), Long.valueOf(n42.g2()));
        }
        byte[] a2 = n42.a();
        try {
            H1 h12 = this.f52883c.f52286h;
            E1.U(h12);
            byte[] l02 = h12.l0(a2);
            C4390i0.m(s6);
            s6.f52434o.c(Integer.valueOf(l02.length), "Saving bundle, size");
            ContentValues contentValues = new ContentValues();
            contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, n42.s());
            contentValues.put("bundle_end_timestamp", Long.valueOf(n42.g2()));
            contentValues.put("data", l02);
            contentValues.put("has_realtime", Integer.valueOf(z5 ? 1 : 0));
            if (n42.s0()) {
                contentValues.put("retry_count", Integer.valueOf(n42.t0()));
            }
            try {
                if (s0().insert("queue", null, contentValues) == -1) {
                    C4390i0.m(s6);
                    s6.f52428g.c(S.J(n42.s()), "Failed to insert bundle (got -1). appId");
                }
            } catch (SQLiteException e10) {
                C4390i0.m(s6);
                s6.f52428g.d(S.J(n42.s()), e10, "Error storing bundle. appId");
            }
        } catch (IOException e11) {
            C4390i0.m(s6);
            s6.f52428g.d(S.J(n42.s()), e11, "Data loss. Failed to serialize bundle. appId");
        }
    }

    public final void L() {
        int delete;
        B();
        C();
        if (m0()) {
            E1 e12 = this.f52883c;
            long g8 = e12.f52288j.f52735f.g();
            C4390i0 c4390i0 = (C4390i0) this.f50144b;
            long elapsedRealtime = c4390i0.f52678l.elapsedRealtime();
            if (Math.abs(elapsedRealtime - g8) > ((Long) AbstractC4427z.f52917M.a(null)).longValue()) {
                e12.f52288j.f52735f.h(elapsedRealtime);
                B();
                C();
                if (!m0() || (delete = s0().delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(c4390i0.f52678l.currentTimeMillis()), String.valueOf(((Long) AbstractC4427z.f52927R.a(null)).longValue())})) <= 0) {
                    return;
                }
                S s6 = c4390i0.f52673g;
                C4390i0.m(s6);
                s6.f52434o.c(Integer.valueOf(delete), "Deleted stale rows. rowsDeleted");
            }
        }
    }

    public final void M(List list) {
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        B();
        C();
        Preconditions.checkNotNull(list);
        Preconditions.checkNotZero(list.size());
        if (m0()) {
            String join = TextUtils.join(",", list);
            String u = Rh.C.u(new StringBuilder(String.valueOf(join).length() + 2), "(", join, ")");
            if (X(Rh.C.u(new StringBuilder(u.length() + 80), "SELECT COUNT(1) FROM queue WHERE rowid IN ", u, " AND retry_count =  2147483647 LIMIT 1"), null) > 0) {
                S s6 = c4390i0.f52673g;
                C4390i0.m(s6);
                s6.f52431j.b("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase s02 = s0();
                StringBuilder sb2 = new StringBuilder(u.length() + 127);
                sb2.append("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN ");
                sb2.append(u);
                sb2.append(" AND (retry_count IS NULL OR retry_count < 2147483647)");
                s02.execSQL(sb2.toString());
            } catch (SQLiteException e10) {
                S s10 = c4390i0.f52673g;
                C4390i0.m(s10);
                s10.f52428g.c(e10, "Error incrementing retry count. error");
            }
        }
    }

    public final void N(Long l10) {
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        B();
        C();
        Preconditions.checkNotNull(l10);
        if (m0()) {
            StringBuilder sb2 = new StringBuilder(l10.toString().length() + 86);
            sb2.append("SELECT COUNT(1) FROM upload_queue WHERE rowid = ");
            sb2.append(l10);
            sb2.append(" AND retry_count =  2147483647 LIMIT 1");
            if (X(sb2.toString(), null) > 0) {
                S s6 = c4390i0.f52673g;
                C4390i0.m(s6);
                s6.f52431j.b("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase s02 = s0();
                long currentTimeMillis = c4390i0.f52678l.currentTimeMillis();
                StringBuilder sb3 = new StringBuilder(String.valueOf(currentTimeMillis).length() + 60);
                sb3.append(" SET retry_count = retry_count + 1, last_upload_timestamp = ");
                sb3.append(currentTimeMillis);
                String sb4 = sb3.toString();
                StringBuilder sb5 = new StringBuilder(sb4.length() + 34 + l10.toString().length() + 29);
                sb5.append("UPDATE upload_queue");
                sb5.append(sb4);
                sb5.append(" WHERE rowid = ");
                sb5.append(l10);
                sb5.append(" AND retry_count < 2147483647");
                s02.execSQL(sb5.toString());
            } catch (SQLiteException e10) {
                S s10 = c4390i0.f52673g;
                C4390i0.m(s10);
                s10.f52428g.c(e10, "Error incrementing retry count. error");
            }
        }
    }

    public final Object O(Cursor cursor, int i10) {
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        int type = cursor.getType(i10);
        if (type == 0) {
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.f52428g.b("Loaded invalid null value from database");
            return null;
        }
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i10));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i10));
        }
        if (type == 3) {
            return cursor.getString(i10);
        }
        if (type != 4) {
            S s10 = c4390i0.f52673g;
            C4390i0.m(s10);
            s10.f52428g.c(Integer.valueOf(type), "Loaded invalid unknown value type, ignoring it");
            return null;
        }
        S s11 = c4390i0.f52673g;
        C4390i0.m(s11);
        s11.f52428g.b("Loaded invalid blob type value, ignoring it");
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:(3:2|3|4)|(2:6|(3:8|9|10)(1:13))|14|15|(1:17)(2:20|21)|18|9|10) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00a4, code lost:
    
        r1 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00ab, code lost:
    
        r4 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00ac, code lost:
    
        r0 = r0.f52673g;
        nc.C4390i0.m(r0);
        r0.f52428g.e("Error inserting column. appId", nc.S.J(r14), "first_open_count", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00bc, code lost:
    
        r7 = r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long P(java.lang.String r14) {
        /*
            r13 = this;
            java.lang.Object r0 = r13.f50144b
            nc.i0 r0 = (nc.C4390i0) r0
            java.lang.String r1 = "select first_open_count from app2 where app_id=?"
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r14)
            java.lang.String r2 = "first_open_count"
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r2)
            r13.B()
            r13.C()
            android.database.sqlite.SQLiteDatabase r3 = r13.s0()
            r3.beginTransaction()
            r4 = 0
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            r7 = 48
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            r6.append(r1)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            java.lang.String r1 = r6.toString()     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            java.lang.String[] r6 = new java.lang.String[]{r14}     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            r7 = -1
            long r9 = r13.Y(r1, r6, r7)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            int r1 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            java.lang.String r6 = "app2"
            java.lang.String r11 = "app_id"
            if (r1 != 0) goto L72
            android.content.ContentValues r1 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            r1.<init>()     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            r1.put(r11, r14)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            r9 = 0
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            r1.put(r2, r9)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            java.lang.String r10 = "previous_install_count"
            r1.put(r10, r9)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            r9 = 0
            r10 = 5
            long r9 = r3.insertWithOnConflict(r6, r9, r1, r10)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            int r1 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r1 != 0) goto L71
            nc.S r1 = r0.f52673g     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            nc.C4390i0.m(r1)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            Kl.b r1 = r1.f52428g     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            java.lang.String r6 = "Failed to insert column (got -1). appId"
            nc.Q r9 = nc.S.J(r14)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            r1.d(r9, r2, r6)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            goto Lbd
        L6d:
            r14 = move-exception
            goto Lc1
        L6f:
            r1 = move-exception
            goto Lac
        L71:
            r9 = r4
        L72:
            android.content.ContentValues r1 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            r1.<init>()     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            r1.put(r11, r14)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            r11 = 1
            long r11 = r11 + r9
            java.lang.Long r11 = java.lang.Long.valueOf(r11)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            r1.put(r2, r11)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            java.lang.String r11 = "app_id = ?"
            java.lang.String[] r12 = new java.lang.String[]{r14}     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            int r1 = r3.update(r6, r1, r11, r12)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            long r11 = (long) r1     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            int r1 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r1 != 0) goto La6
            nc.S r1 = r0.f52673g     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            nc.C4390i0.m(r1)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            Kl.b r1 = r1.f52428g     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            java.lang.String r4 = "Failed to update column (got 0). appId"
            nc.Q r5 = nc.S.J(r14)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            r1.d(r5, r2, r4)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            goto Lbd
        La4:
            r1 = move-exception
            goto Lab
        La6:
            r3.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            r7 = r9
            goto Lbd
        Lab:
            r4 = r9
        Lac:
            nc.S r0 = r0.f52673g     // Catch: java.lang.Throwable -> L6d
            nc.C4390i0.m(r0)     // Catch: java.lang.Throwable -> L6d
            Kl.b r0 = r0.f52428g     // Catch: java.lang.Throwable -> L6d
            java.lang.String r6 = "Error inserting column. appId"
            nc.Q r14 = nc.S.J(r14)     // Catch: java.lang.Throwable -> L6d
            r0.e(r6, r14, r2, r1)     // Catch: java.lang.Throwable -> L6d
            r7 = r4
        Lbd:
            r3.endTransaction()
            return r7
        Lc1:
            r3.endTransaction()
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.C4395k.P(java.lang.String):long");
    }

    public final boolean Q(String str, String str2) {
        return X("select count(1) from raw_events where app_id = ? and name = ?", new String[]{str, str2}) > 0;
    }

    public final void R(List list) {
        Preconditions.checkNotNull(list);
        B();
        C();
        StringBuilder sb2 = new StringBuilder("rowid in (");
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (i10 != 0) {
                sb2.append(",");
            }
            sb2.append(((Long) list.get(i10)).longValue());
        }
        sb2.append(")");
        int delete = s0().delete("raw_events", sb2.toString(), null);
        if (delete != list.size()) {
            S s6 = ((C4390i0) this.f50144b).f52673g;
            C4390i0.m(s6);
            s6.f52428g.d(Integer.valueOf(delete), Integer.valueOf(list.size()), "Deleted fewer rows from raw events table than expected");
        }
    }

    public final long S(String str) {
        Preconditions.checkNotEmpty(str);
        return Y("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    public final void T(String str, Long l10, long j10, F4 f42) {
        B();
        C();
        Preconditions.checkNotNull(f42);
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(l10);
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        byte[] a2 = f42.a();
        S s6 = c4390i0.f52673g;
        S s10 = c4390i0.f52673g;
        C4390i0.m(s6);
        s6.f52434o.d(c4390i0.f52677k.a(str), Integer.valueOf(a2.length), "Saving complex main event, appId, data size");
        ContentValues contentValues = new ContentValues();
        contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str);
        contentValues.put(SentryBaseEvent.JsonKeys.EVENT_ID, l10);
        contentValues.put("children_to_process", Long.valueOf(j10));
        contentValues.put("main_event", a2);
        try {
            if (s0().insertWithOnConflict("main_event_params", null, contentValues, 5) == -1) {
                C4390i0.m(s10);
                s10.f52428g.c(S.J(str), "Failed to insert complex main event (got -1). appId");
            }
        } catch (SQLiteException e10) {
            C4390i0.m(s10);
            s10.f52428g.d(S.J(str), e10, "Error storing complex main event. appId");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0117 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02a7 A[Catch: SQLiteException -> 0x02c3, TRY_LEAVE, TryCatch #2 {SQLiteException -> 0x02c3, blocks: (B:78:0x028c, B:80:0x02a7), top: B:77:0x028c }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void U(java.lang.String r27, java.lang.Long r28, java.lang.String r29, android.os.Bundle r30) {
        /*
            Method dump skipped, instructions count: 736
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.C4395k.U(java.lang.String, java.lang.Long, java.lang.String, android.os.Bundle):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0059, code lost:
    
        if (r5 == 0) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0064  */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v9, types: [android.database.Cursor] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final nc.C4416t0 V(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.Object r0 = r4.f50144b
            nc.i0 r0 = (nc.C4390i0) r0
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r5)
            r4.B()
            r4.C()
            java.lang.String[] r5 = new java.lang.String[]{r5}
            java.lang.String r1 = "select consent_state, consent_source from consent_settings where app_id=? limit 1;"
            r2 = 0
            android.database.sqlite.SQLiteDatabase r3 = r4.s0()     // Catch: java.lang.Throwable -> L47 android.database.sqlite.SQLiteException -> L4a
            android.database.Cursor r5 = r3.rawQuery(r1, r5)     // Catch: java.lang.Throwable -> L47 android.database.sqlite.SQLiteException -> L4a
            boolean r1 = r5.moveToFirst()     // Catch: java.lang.Throwable -> L32 android.database.sqlite.SQLiteException -> L34
            if (r1 != 0) goto L36
            nc.S r1 = r0.f52673g     // Catch: java.lang.Throwable -> L32 android.database.sqlite.SQLiteException -> L34
            nc.C4390i0.m(r1)     // Catch: java.lang.Throwable -> L32 android.database.sqlite.SQLiteException -> L34
            Kl.b r1 = r1.f52434o     // Catch: java.lang.Throwable -> L32 android.database.sqlite.SQLiteException -> L34
            java.lang.String r3 = "No data found"
            r1.b(r3)     // Catch: java.lang.Throwable -> L32 android.database.sqlite.SQLiteException -> L34
        L2e:
            r5.close()
            goto L5c
        L32:
            r0 = move-exception
            goto L45
        L34:
            r1 = move-exception
            goto L4d
        L36:
            r1 = 0
            java.lang.String r1 = r5.getString(r1)     // Catch: java.lang.Throwable -> L32 android.database.sqlite.SQLiteException -> L34
            r3 = 1
            int r3 = r5.getInt(r3)     // Catch: java.lang.Throwable -> L32 android.database.sqlite.SQLiteException -> L34
            nc.t0 r2 = nc.C4416t0.c(r3, r1)     // Catch: java.lang.Throwable -> L32 android.database.sqlite.SQLiteException -> L34
            goto L2e
        L45:
            r2 = r5
            goto L62
        L47:
            r5 = move-exception
            r0 = r5
            goto L62
        L4a:
            r5 = move-exception
            r1 = r5
            r5 = r2
        L4d:
            nc.S r0 = r0.f52673g     // Catch: java.lang.Throwable -> L32
            nc.C4390i0.m(r0)     // Catch: java.lang.Throwable -> L32
            Kl.b r0 = r0.f52428g     // Catch: java.lang.Throwable -> L32
            java.lang.String r3 = "Error querying database."
            r0.c(r1, r3)     // Catch: java.lang.Throwable -> L32
            if (r5 == 0) goto L5c
            goto L2e
        L5c:
            if (r2 != 0) goto L61
            nc.t0 r5 = nc.C4416t0.f52833c
            return r5
        L61:
            return r2
        L62:
            if (r2 == 0) goto L67
            r2.close()
        L67:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.C4395k.V(java.lang.String):nc.t0");
    }

    public final void W(String str, zzoh zzohVar) {
        B();
        C();
        Preconditions.checkNotNull(zzohVar);
        Preconditions.checkNotEmpty(str);
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        Clock clock = c4390i0.f52678l;
        S s6 = c4390i0.f52673g;
        long currentTimeMillis = clock.currentTimeMillis();
        C4425y c4425y = AbstractC4427z.f52990u0;
        long longValue = currentTimeMillis - ((Long) c4425y.a(null)).longValue();
        long j10 = zzohVar.f30827b;
        if (j10 < longValue || j10 > ((Long) c4425y.a(null)).longValue() + currentTimeMillis) {
            C4390i0.m(s6);
            s6.f52431j.e("Storing trigger URI outside of the max retention time span. appId, now, timestamp", S.J(str), Long.valueOf(currentTimeMillis), Long.valueOf(j10));
        }
        C4390i0.m(s6);
        s6.f52434o.b("Saving trigger URI");
        ContentValues contentValues = new ContentValues();
        contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str);
        contentValues.put("trigger_uri", zzohVar.f30826a);
        contentValues.put("source", Integer.valueOf(zzohVar.f30828c));
        contentValues.put("timestamp_millis", Long.valueOf(j10));
        try {
            if (s0().insert("trigger_uris", null, contentValues) == -1) {
                C4390i0.m(s6);
                s6.f52428g.c(S.J(str), "Failed to insert trigger URI (got -1). appId");
            }
        } catch (SQLiteException e10) {
            C4390i0.m(s6);
            s6.f52428g.d(S.J(str), e10, "Error storing trigger URI. appId");
        }
    }

    public final long X(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor rawQuery = s0().rawQuery(str, strArr);
                if (!rawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j10 = rawQuery.getLong(0);
                rawQuery.close();
                return j10;
            } catch (SQLiteException e10) {
                S s6 = ((C4390i0) this.f50144b).f52673g;
                C4390i0.m(s6);
                s6.f52428g.d(str, e10, "Database error");
                throw e10;
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                cursor.close();
            }
            throw th2;
        }
    }

    public final long Y(String str, String[] strArr, long j10) {
        Cursor cursor = null;
        try {
            try {
                cursor = s0().rawQuery(str, strArr);
                if (cursor.moveToFirst()) {
                    j10 = cursor.getLong(0);
                }
                cursor.close();
                return j10;
            } catch (SQLiteException e10) {
                S s6 = ((C4390i0) this.f50144b).f52673g;
                C4390i0.m(s6);
                s6.f52428g.d(str, e10, "Database error");
                throw e10;
            }
        } catch (Throwable th2) {
            if (cursor != null) {
                cursor.close();
            }
            throw th2;
        }
    }

    public final String Z(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                cursor = s0().rawQuery(str, strArr);
                if (!cursor.moveToFirst()) {
                    cursor.close();
                    return "";
                }
                String string = cursor.getString(0);
                cursor.close();
                return string;
            } catch (SQLiteException e10) {
                S s6 = ((C4390i0) this.f50144b).f52673g;
                C4390i0.m(s6);
                s6.f52428g.d(str, e10, "Database error");
                throw e10;
            }
        } catch (Throwable th2) {
            if (cursor != null) {
                cursor.close();
            }
            throw th2;
        }
    }

    public final void a0(ContentValues contentValues) {
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        try {
            SQLiteDatabase s02 = s0();
            if (contentValues.getAsString(HiAnalyticsConstant.BI_KEY_APP_ID) == null) {
                S s6 = c4390i0.f52673g;
                C4390i0.m(s6);
                s6.f52430i.c(S.J(HiAnalyticsConstant.BI_KEY_APP_ID), "Value of the primary key is not set.");
                return;
            }
            new StringBuilder(10).append("app_id = ?");
            if (s02.update("consent_settings", contentValues, r6.toString(), new String[]{r5}) == 0 && s02.insertWithOnConflict("consent_settings", null, contentValues, 5) == -1) {
                S s10 = c4390i0.f52673g;
                C4390i0.m(s10);
                s10.f52428g.d(S.J("consent_settings"), S.J(HiAnalyticsConstant.BI_KEY_APP_ID), "Failed to insert/update table (got -1). key");
            }
        } catch (SQLiteException e10) {
            S s11 = c4390i0.f52673g;
            C4390i0.m(s11);
            s11.f52428g.e("Error storing into table. key", S.J("consent_settings"), S.J(HiAnalyticsConstant.BI_KEY_APP_ID), e10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final nc.C4408p b0(java.lang.String r31, java.lang.String r32, java.lang.String r33) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.C4395k.b0(java.lang.String, java.lang.String, java.lang.String):nc.p");
    }

    public final void c0(String str, C4408p c4408p) {
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        Preconditions.checkNotNull(c4408p);
        B();
        C();
        ContentValues contentValues = new ContentValues();
        String str2 = c4408p.f52771a;
        contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str2);
        contentValues.put("name", c4408p.f52772b);
        contentValues.put("lifetime_count", Long.valueOf(c4408p.f52773c));
        contentValues.put("current_bundle_count", Long.valueOf(c4408p.f52774d));
        contentValues.put("last_fire_timestamp", Long.valueOf(c4408p.f52776f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(c4408p.f52777g));
        contentValues.put("last_bundled_day", c4408p.f52778h);
        contentValues.put("last_sampled_complex_event_id", c4408p.f52779i);
        contentValues.put("last_sampling_rate", c4408p.f52780j);
        contentValues.put("current_session_count", Long.valueOf(c4408p.f52775e));
        Boolean bool = c4408p.f52781k;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (s0().insertWithOnConflict(str, null, contentValues, 5) == -1) {
                S s6 = c4390i0.f52673g;
                C4390i0.m(s6);
                s6.f52428g.c(S.J(str2), "Failed to insert/update event aggregates (got -1). appId");
            }
        } catch (SQLiteException e10) {
            S s10 = c4390i0.f52673g;
            C4390i0.m(s10);
            s10.f52428g.d(S.J(c4408p.f52771a), e10, "Error storing event aggregates. appId");
        }
    }

    public final void d0(String str, String str2) {
        Preconditions.checkNotEmpty(str2);
        B();
        C();
        try {
            s0().delete(str, "app_id=?", new String[]{str2});
        } catch (SQLiteException e10) {
            S s6 = ((C4390i0) this.f50144b).f52673g;
            C4390i0.m(s6);
            s6.f52428g.d(S.J(str2), e10, "Error deleting snapshot. appId");
        }
    }

    public final G1 e0(String str, long j10, byte[] bArr, String str2, String str3, int i10, int i11, long j11, long j12, long j13) {
        U0 u02;
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        if (TextUtils.isEmpty(str2)) {
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.n.b("Upload uri is null or empty. Destination is unknown. Dropping batch. ");
            return null;
        }
        try {
            K4 k42 = (K4) H1.m0(L4.z(), bArr);
            U0[] values = U0.values();
            int length = values.length;
            int i12 = 0;
            while (true) {
                if (i12 >= length) {
                    u02 = U0.UNKNOWN;
                    break;
                }
                u02 = values[i12];
                if (u02.f52454a == i10) {
                    break;
                }
                i12++;
            }
            if (u02 != U0.GOOGLE_SIGNAL && u02 != U0.GOOGLE_SIGNAL_PENDING && i11 > 0) {
                ArrayList arrayList = new ArrayList();
                Iterator it = Collections.unmodifiableList(((L4) k42.f30299b).s()).iterator();
                while (it.hasNext()) {
                    M4 m42 = (M4) ((N4) it.next()).j();
                    m42.c();
                    ((N4) m42.f30299b).W0(i11);
                    arrayList.add((N4) m42.f());
                }
                k42.c();
                ((L4) k42.f30299b).E();
                k42.c();
                ((L4) k42.f30299b).D(arrayList);
            }
            HashMap hashMap = new HashMap();
            if (str3 != null) {
                String[] split = str3.split("\r\n");
                int length2 = split.length;
                int i13 = 0;
                while (true) {
                    if (i13 >= length2) {
                        break;
                    }
                    String str4 = split[i13];
                    if (str4.isEmpty()) {
                        break;
                    }
                    String[] split2 = str4.split(ContainerUtils.KEY_VALUE_DELIMITER, 2);
                    if (split2.length != 2) {
                        S s10 = c4390i0.f52673g;
                        C4390i0.m(s10);
                        s10.f52428g.c(str4, "Invalid upload header: ");
                        break;
                    }
                    hashMap.put(split2[0], split2[1]);
                    i13++;
                }
            }
            return new G1(j10, (L4) k42.f(), str2, hashMap, u02, j11, j12, j13, i11);
        } catch (IOException e10) {
            S s11 = c4390i0.f52673g;
            C4390i0.m(s11);
            s11.f52428g.d(str, e10, "Failed to queued MeasurementBatch from upload_queue. appId");
            return null;
        }
    }

    public final String f0() {
        long currentTimeMillis = ((C4390i0) this.f50144b).f52678l.currentTimeMillis();
        Locale locale = Locale.US;
        Long l10 = (Long) AbstractC4427z.f52929S.a(null);
        l10.getClass();
        String str = "(upload_type = 1 AND ABS(creation_timestamp - " + currentTimeMillis + ") > " + l10 + ")";
        String l11 = Rh.C.l(((Long) AbstractC4427z.f52927R.a(null)).longValue(), ")", j0.f.n("(upload_type != 1 AND ABS(creation_timestamp - ", currentTimeMillis, ") > "));
        StringBuilder sb2 = new StringBuilder(str.length() + 5 + l11.length() + 1);
        A.B.z(sb2, "(", str, " OR ", l11);
        sb2.append(")");
        return sb2.toString();
    }

    public final void h0(String str, C4416t0 c4416t0) {
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(c4416t0);
        B();
        C();
        ContentValues contentValues = new ContentValues();
        contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str);
        contentValues.put("consent_state", c4416t0.g());
        contentValues.put("consent_source", Integer.valueOf(c4416t0.f52835b));
        a0(contentValues);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.List] */
    public final List i0(String str) {
        ArrayList arrayList;
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        B();
        C();
        ArrayList arrayList2 = new ArrayList();
        try {
            SQLiteDatabase s02 = s0();
            s02.beginTransaction();
            Cursor cursor = null;
            try {
                try {
                    cursor = s02.query("diagnostic_signals", new String[]{"signal_name", "metadata", "count"}, "app_id=?", new String[]{str}, null, null, "rowid", null);
                    if (cursor.moveToFirst()) {
                        boolean isEmpty = str.isEmpty();
                        do {
                            String string = cursor.getString(0);
                            String str2 = cursor.isNull(1) ? "" : (String) Preconditions.checkNotNull(cursor.getString(1));
                            if (string == null) {
                                S s6 = c4390i0.f52673g;
                                C4390i0.m(s6);
                                s6.f52428g.c(S.J(str), "Read null value from diagnostic signals table, ignoring it. appId");
                            } else {
                                long j10 = cursor.getLong(2);
                                N3 s10 = O3.s();
                                s10.c();
                                ((O3) s10.f30299b).t(string);
                                s10.c();
                                ((O3) s10.f30299b).w(j10);
                                s10.c();
                                ((O3) s10.f30299b).v(str2);
                                if (isEmpty) {
                                    s10.c();
                                    ((O3) s10.f30299b).u();
                                }
                                arrayList2.add((O3) s10.f());
                            }
                        } while (cursor.moveToNext());
                        s02.delete("diagnostic_signals", "app_id=?", new String[]{str});
                        s02.setTransactionSuccessful();
                        arrayList = arrayList2;
                    } else {
                        s02.setTransactionSuccessful();
                        arrayList = arrayList2;
                    }
                } catch (SQLiteException e10) {
                    S s11 = c4390i0.f52673g;
                    C4390i0.m(s11);
                    s11.f52428g.d(S.J(str), e10, "Error querying or deleting diagnostic signals. appId");
                    arrayList = Collections.EMPTY_LIST;
                }
                if (cursor != null) {
                    cursor.close();
                }
                s02.endTransaction();
                return arrayList;
            } catch (Throwable th2) {
                if (0 != 0) {
                    cursor.close();
                }
                s02.endTransaction();
                throw th2;
            }
        } catch (SQLiteException e11) {
            S s12 = c4390i0.f52673g;
            C4390i0.m(s12);
            s12.f52428g.d(S.J(str), e11, "Error opening database for diagnostic signals. appId");
            return Collections.EMPTY_LIST;
        }
    }

    public final void j0(String str, C4416t0 c4416t0) {
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(c4416t0);
        B();
        C();
        h0(str, V(str));
        ContentValues contentValues = new ContentValues();
        contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str);
        contentValues.put("storage_consent_at_bundling", c4416t0.g());
        a0(contentValues);
    }

    public final C4416t0 k0(String str) {
        Preconditions.checkNotNull(str);
        B();
        C();
        return C4416t0.c(100, Z("select storage_consent_at_bundling from consent_settings where app_id=? limit 1;", new String[]{str}));
    }

    public final C4408p l0(String str, F4 f42, String str2) {
        C4408p b0 = b0("events", str, f42.x());
        if (b0 != null) {
            long j10 = b0.f52775e + 1;
            long j11 = b0.f52774d + 1;
            return new C4408p(b0.f52771a, b0.f52772b, b0.f52773c + 1, j11, j10, b0.f52776f, b0.f52777g, b0.f52778h, b0.f52779i, b0.f52780j, b0.f52781k);
        }
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        S s6 = c4390i0.f52673g;
        C4390i0.m(s6);
        s6.f52431j.d(S.J(str), c4390i0.f52677k.a(str2), "Event aggregate wasn't created during raw event logging. appId, event");
        return new C4408p(str, f42.x(), 1L, 1L, 1L, f42.z(), 0L, null, null, null, null);
    }

    public final boolean m0() {
        return ((C4390i0) this.f50144b).f52668b.getDatabasePath("google_app_measurement.db").exists();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0227 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0193 A[Catch: all -> 0x007d, SQLiteException -> 0x0080, LOOP:0: B:48:0x0193->B:57:?, LOOP_START, TRY_LEAVE, TryCatch #4 {SQLiteException -> 0x0080, blocks: (B:24:0x0075, B:25:0x00cd, B:27:0x00f3, B:28:0x0105, B:30:0x0109, B:31:0x0119, B:33:0x011f, B:34:0x012f, B:43:0x0160, B:44:0x0168, B:46:0x0173, B:48:0x0193, B:50:0x01a1, B:51:0x01ab, B:53:0x01e9, B:62:0x01d9, B:63:0x01f0, B:66:0x014d, B:70:0x0202), top: B:23:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01f0 A[Catch: all -> 0x007d, SQLiteException -> 0x0080, TryCatch #4 {SQLiteException -> 0x0080, blocks: (B:24:0x0075, B:25:0x00cd, B:27:0x00f3, B:28:0x0105, B:30:0x0109, B:31:0x0119, B:33:0x011f, B:34:0x012f, B:43:0x0160, B:44:0x0168, B:46:0x0173, B:48:0x0193, B:50:0x01a1, B:51:0x01ab, B:53:0x01e9, B:62:0x01d9, B:63:0x01f0, B:66:0x014d, B:70:0x0202), top: B:23:0x0075 }] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void n0(java.lang.String r21, long r22, long r24, G6.d r26) {
        /*
            Method dump skipped, instructions count: 561
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.C4395k.n0(java.lang.String, long, long, G6.d):void");
    }

    public final void p0() {
        C();
        s0().beginTransaction();
    }

    public final void q0() {
        C();
        s0().setTransactionSuccessful();
    }

    public final void r0() {
        C();
        s0().endTransaction();
    }

    public final SQLiteDatabase s0() {
        B();
        try {
            return this.f52714e.getWritableDatabase();
        } catch (SQLiteException e10) {
            S s6 = ((C4390i0) this.f50144b).f52673g;
            C4390i0.m(s6);
            s6.f52431j.c(e10, "Error opening database");
            throw e10;
        }
    }

    public final void t0(String str) {
        C4408p b0;
        d0("events_snapshot", str);
        Cursor cursor = null;
        try {
            try {
                cursor = s0().query("events", (String[]) Collections.singletonList("name").toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
                if (cursor.moveToFirst()) {
                    do {
                        String string = cursor.getString(0);
                        if (string != null && (b0 = b0("events", str, string)) != null) {
                            c0("events_snapshot", b0);
                        }
                    } while (cursor.moveToNext());
                }
            } catch (SQLiteException e10) {
                S s6 = ((C4390i0) this.f50144b).f52673g;
                C4390i0.m(s6);
                s6.f52428g.d(S.J(str), e10, "Error creating snapshot. appId");
            }
            if (cursor != null) {
                cursor.close();
            }
        } finally {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0059, code lost:
    
        if (r8 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x005b, code lost:
    
        c0("events", r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c1, code lost:
    
        if (r8 != null) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u0(java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.C4395k.u0(java.lang.String):void");
    }

    public final void v0(String str, String str2) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        B();
        C();
        try {
            s0().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e10) {
            C4390i0 c4390i0 = (C4390i0) this.f50144b;
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.f52428g.e("Error deleting user property. appId", S.J(str), c4390i0.f52677k.c(str2), e10);
        }
    }

    public final boolean w0(I1 i12) {
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        Preconditions.checkNotNull(i12);
        B();
        C();
        String str = i12.f52349a;
        String str2 = i12.f52350b;
        String str3 = i12.f52351c;
        if (x0(str, str3) == null) {
            if (K1.A0(str3)) {
                if (X("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{str}) >= Math.max(Math.min(c4390i0.f52671e.K(str, AbstractC4427z.f52935V), 100), 25)) {
                    return false;
                }
            } else if (!"_npa".equals(str3)) {
                long X10 = X("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{str, str2});
                c4390i0.getClass();
                if (X10 >= 25) {
                    return false;
                }
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str);
        contentValues.put("origin", str2);
        contentValues.put("name", str3);
        contentValues.put("set_timestamp", Long.valueOf(i12.f52352d));
        o0(contentValues, i12.f52353e);
        try {
            if (s0().insertWithOnConflict("user_attributes", null, contentValues, 5) != -1) {
                return true;
            }
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.f52428g.c(S.J(str), "Failed to insert/update user property (got -1). appId");
            return true;
        } catch (SQLiteException e10) {
            S s10 = c4390i0.f52673g;
            C4390i0.m(s10);
            s10.f52428g.d(S.J(str), e10, "Error storing user property. appId");
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final nc.I1 x0(java.lang.String r12, java.lang.String r13) {
        /*
            r11 = this;
            java.lang.Object r0 = r11.f50144b
            r1 = r0
            nc.i0 r1 = (nc.C4390i0) r1
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r12)
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r13)
            r11.B()
            r11.C()
            r2 = 0
            android.database.sqlite.SQLiteDatabase r3 = r11.s0()     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L7a
            java.lang.String r4 = "user_attributes"
            java.lang.String r0 = "set_timestamp"
            java.lang.String r5 = "value"
            java.lang.String r6 = "origin"
            java.lang.String[] r5 = new java.lang.String[]{r0, r5, r6}     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L7a
            java.lang.String r6 = "app_id=? and name=?"
            java.lang.String[] r7 = new java.lang.String[]{r12, r13}     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L7a
            r9 = 0
            r10 = 0
            r8 = 0
            android.database.Cursor r3 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L7a
            boolean r0 = r3.moveToFirst()     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L71
            if (r0 != 0) goto L37
            goto L95
        L37:
            r0 = 0
            long r8 = r3.getLong(r0)     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L71
            r0 = 1
            java.lang.Object r10 = r11.O(r3, r0)     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L71
            if (r10 != 0) goto L44
            goto L95
        L44:
            r0 = 2
            java.lang.String r6 = r3.getString(r0)     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L71
            nc.I1 r4 = new nc.I1     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L71
            r5 = r12
            r7 = r13
            r4.<init>(r5, r6, r7, r8, r10)     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L6a
            boolean r12 = r3.moveToNext()     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L6a
            if (r12 == 0) goto L6d
            nc.S r12 = r1.f52673g     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L6a
            nc.C4390i0.m(r12)     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L6a
            Kl.b r12 = r12.f52428g     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L6a
            java.lang.String r13 = "Got multiple records for user property, expected one. appId"
            nc.Q r0 = nc.S.J(r5)     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L6a
            r12.c(r0, r13)     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L6a
            goto L6d
        L67:
            r0 = move-exception
            r12 = r0
            goto L75
        L6a:
            r0 = move-exception
        L6b:
            r12 = r0
            goto L7f
        L6d:
            r3.close()
            return r4
        L71:
            r0 = move-exception
            r5 = r12
            r7 = r13
            goto L6b
        L75:
            r2 = r3
            goto L9b
        L77:
            r0 = move-exception
            r12 = r0
            goto L9b
        L7a:
            r0 = move-exception
            r5 = r12
            r7 = r13
            r12 = r0
            r3 = r2
        L7f:
            nc.S r13 = r1.f52673g     // Catch: java.lang.Throwable -> L67
            nc.C4390i0.m(r13)     // Catch: java.lang.Throwable -> L67
            Kl.b r13 = r13.f52428g     // Catch: java.lang.Throwable -> L67
            java.lang.String r0 = "Error querying user property. appId"
            nc.Q r4 = nc.S.J(r5)     // Catch: java.lang.Throwable -> L67
            nc.L r1 = r1.f52677k     // Catch: java.lang.Throwable -> L67
            java.lang.String r1 = r1.c(r7)     // Catch: java.lang.Throwable -> L67
            r13.e(r0, r4, r1, r12)     // Catch: java.lang.Throwable -> L67
        L95:
            if (r3 == 0) goto L9a
            r3.close()
        L9a:
            return r2
        L9b:
            if (r2 == 0) goto La0
            r2.close()
        La0:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.C4395k.x0(java.lang.String, java.lang.String):nc.I1");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009e  */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List y0(java.lang.String r13) {
        /*
            r12 = this;
            java.lang.Object r0 = r12.f50144b
            r1 = r0
            nc.i0 r1 = (nc.C4390i0) r1
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r13)
            r12.B()
            r12.C()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.String r10 = "1000"
            r11 = 0
            android.database.sqlite.SQLiteDatabase r2 = r12.s0()     // Catch: java.lang.Throwable -> L70 android.database.sqlite.SQLiteException -> L87
            java.lang.String r3 = "user_attributes"
            java.lang.String r4 = "name"
            java.lang.String r5 = "origin"
            java.lang.String r6 = "set_timestamp"
            java.lang.String r7 = "value"
            java.lang.String[] r4 = new java.lang.String[]{r4, r5, r6, r7}     // Catch: java.lang.Throwable -> L70 android.database.sqlite.SQLiteException -> L87
            java.lang.String r5 = "app_id=?"
            java.lang.String[] r6 = new java.lang.String[]{r13}     // Catch: java.lang.Throwable -> L70 android.database.sqlite.SQLiteException -> L87
            java.lang.String r9 = "rowid"
            r1.getClass()     // Catch: java.lang.Throwable -> L70 android.database.sqlite.SQLiteException -> L87
            r7 = 0
            r8 = 0
            android.database.Cursor r11 = r2.query(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L70 android.database.sqlite.SQLiteException -> L87
            boolean r2 = r11.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L4f java.lang.Throwable -> L70
            if (r2 == 0) goto L9c
        L3f:
            r2 = 0
            java.lang.String r6 = r11.getString(r2)     // Catch: android.database.sqlite.SQLiteException -> L4f java.lang.Throwable -> L70
            r2 = 1
            java.lang.String r2 = r11.getString(r2)     // Catch: android.database.sqlite.SQLiteException -> L4f java.lang.Throwable -> L70
            if (r2 != 0) goto L4d
            java.lang.String r2 = ""
        L4d:
            r5 = r2
            goto L52
        L4f:
            r0 = move-exception
            r4 = r13
            goto L8a
        L52:
            r2 = 2
            long r7 = r11.getLong(r2)     // Catch: android.database.sqlite.SQLiteException -> L4f java.lang.Throwable -> L70
            r2 = 3
            java.lang.Object r9 = r12.O(r11, r2)     // Catch: android.database.sqlite.SQLiteException -> L4f java.lang.Throwable -> L70
            if (r9 != 0) goto L73
            nc.S r2 = r1.f52673g     // Catch: android.database.sqlite.SQLiteException -> L4f java.lang.Throwable -> L70
            nc.C4390i0.m(r2)     // Catch: android.database.sqlite.SQLiteException -> L4f java.lang.Throwable -> L70
            Kl.b r2 = r2.f52428g     // Catch: android.database.sqlite.SQLiteException -> L4f java.lang.Throwable -> L70
            java.lang.String r3 = "Read invalid user property value, ignoring it. appId"
            nc.Q r4 = nc.S.J(r13)     // Catch: android.database.sqlite.SQLiteException -> L4f java.lang.Throwable -> L70
            r2.c(r4, r3)     // Catch: android.database.sqlite.SQLiteException -> L4f java.lang.Throwable -> L70
            r4 = r13
            goto L7c
        L70:
            r0 = move-exception
            r13 = r0
            goto La2
        L73:
            nc.I1 r3 = new nc.I1     // Catch: android.database.sqlite.SQLiteException -> L4f java.lang.Throwable -> L70
            r4 = r13
            r3.<init>(r4, r5, r6, r7, r9)     // Catch: java.lang.Throwable -> L70 android.database.sqlite.SQLiteException -> L85
            r0.add(r3)     // Catch: java.lang.Throwable -> L70 android.database.sqlite.SQLiteException -> L85
        L7c:
            boolean r13 = r11.moveToNext()     // Catch: java.lang.Throwable -> L70 android.database.sqlite.SQLiteException -> L85
            if (r13 != 0) goto L83
            goto L9c
        L83:
            r13 = r4
            goto L3f
        L85:
            r0 = move-exception
            goto L8a
        L87:
            r0 = move-exception
            r4 = r13
            r13 = r0
        L8a:
            nc.S r13 = r1.f52673g     // Catch: java.lang.Throwable -> L70
            nc.C4390i0.m(r13)     // Catch: java.lang.Throwable -> L70
            Kl.b r13 = r13.f52428g     // Catch: java.lang.Throwable -> L70
            java.lang.String r1 = "Error querying user properties. appId"
            nc.Q r2 = nc.S.J(r4)     // Catch: java.lang.Throwable -> L70
            r13.d(r2, r0, r1)     // Catch: java.lang.Throwable -> L70
            java.util.List r0 = java.util.Collections.EMPTY_LIST     // Catch: java.lang.Throwable -> L70
        L9c:
            if (r11 == 0) goto La1
            r11.close()
        La1:
            return r0
        La2:
            if (r11 == 0) goto La7
            r11.close()
        La7:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.C4395k.y0(java.lang.String):java.util.List");
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b1, code lost:
    
        nc.C4390i0.m(r13);
        r13.f52428g.c(1000, "Read more than the max allowed user properties, ignoring excess");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012e  */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List z0(java.lang.String r23, java.lang.String r24, java.lang.String r25) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.C4395k.z0(java.lang.String, java.lang.String, java.lang.String):java.util.List");
    }
}
