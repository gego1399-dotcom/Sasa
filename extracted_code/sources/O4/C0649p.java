package O4;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.tasks.Task;
import com.huawei.hms.push.constant.RemoteMessageConst;
import dl.C3059o0;
import dl.InterfaceC3061p0;
import io.sentry.SentryBaseEvent;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import tc.C4866b;
import tc.C4874j;
import tc.InterfaceC4867c;
import ub.AbstractC4917a;

/* renamed from: O4.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0649p implements v1.k, InterfaceC4867c, rb.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f11144a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11145b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11146c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0649p(Aj.k kVar, dl.H h6, Function2 function2) {
        this.f11144a = kVar;
        this.f11145b = h6;
        this.f11146c = (Cj.i) function2;
    }

    @Override // rb.f
    public Object apply(Object obj) {
        long insert;
        rb.h hVar = (rb.h) this.f11144a;
        jb.h hVar2 = (jb.h) this.f11145b;
        jb.l lVar = hVar2.f49989c;
        String str = hVar2.f49987a;
        jb.i iVar = (jb.i) this.f11146c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        long simpleQueryForLong = hVar.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * hVar.a().compileStatement("PRAGMA page_count").simpleQueryForLong();
        rb.a aVar = hVar.f54601d;
        if (simpleQueryForLong >= aVar.f54585a) {
            hVar.e(1L, mb.c.CACHE_FULL, str);
            return -1L;
        }
        Long b7 = rb.h.b(sQLiteDatabase, iVar);
        if (b7 != null) {
            insert = b7.longValue();
        } else {
            ContentValues contentValues = new ContentValues();
            contentValues.put("backend_name", iVar.f49997a);
            contentValues.put(RemoteMessageConst.Notification.PRIORITY, Integer.valueOf(AbstractC4917a.a(iVar.f49999c)));
            contentValues.put("next_request_ms", (Integer) 0);
            byte[] bArr = iVar.f49998b;
            if (bArr != null) {
                contentValues.put("extras", Base64.encodeToString(bArr, 0));
            }
            insert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        int i10 = aVar.f54589e;
        byte[] bArr2 = lVar.f50007b;
        boolean z5 = bArr2.length <= i10;
        ContentValues contentValues2 = new ContentValues();
        contentValues2.put("context_id", Long.valueOf(insert));
        contentValues2.put("transport_name", str);
        contentValues2.put("timestamp_ms", Long.valueOf(hVar2.f49990d));
        contentValues2.put("uptime_ms", Long.valueOf(hVar2.f49991e));
        contentValues2.put("payload_encoding", lVar.f50006a.f45282a);
        contentValues2.put("code", hVar2.f49988b);
        contentValues2.put("num_attempts", (Integer) 0);
        contentValues2.put("inline", Boolean.valueOf(z5));
        contentValues2.put(RRWebOptionsEvent.JsonKeys.PAYLOAD, z5 ? bArr2 : new byte[0]);
        contentValues2.put("product_id", hVar2.f49993g);
        contentValues2.put("pseudonymous_id", hVar2.f49994h);
        contentValues2.put("experiment_ids_clear_blob", hVar2.f49995i);
        contentValues2.put("experiment_ids_encrypted_blob", hVar2.f49996j);
        long insert2 = sQLiteDatabase.insert("events", null, contentValues2);
        if (!z5) {
            int ceil = (int) Math.ceil(bArr2.length / i10);
            for (int i11 = 1; i11 <= ceil; i11++) {
                byte[] copyOfRange = Arrays.copyOfRange(bArr2, (i11 - 1) * i10, Math.min(i11 * i10, bArr2.length));
                ContentValues contentValues3 = new ContentValues();
                contentValues3.put(SentryBaseEvent.JsonKeys.EVENT_ID, Long.valueOf(insert2));
                contentValues3.put("sequence_num", Integer.valueOf(i11));
                contentValues3.put("bytes", copyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues3);
            }
        }
        for (Map.Entry entry : Collections.unmodifiableMap(hVar2.f49992f).entrySet()) {
            ContentValues contentValues4 = new ContentValues();
            contentValues4.put(SentryBaseEvent.JsonKeys.EVENT_ID, Long.valueOf(insert2));
            contentValues4.put("name", (String) entry.getKey());
            contentValues4.put(AppMeasurementSdk.ConditionalUserProperty.VALUE, (String) entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues4);
        }
        return Long.valueOf(insert2);
    }

    @Override // tc.InterfaceC4867c
    public Object e(Task task) {
        C4874j c4874j = (C4874j) this.f11144a;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.f11145b;
        C4866b c4866b = (C4866b) this.f11146c;
        if (task.m()) {
            c4874j.d(task.j());
        } else if (task.i() != null) {
            c4874j.c(task.i());
        } else if (atomicBoolean.getAndSet(true)) {
            c4866b.f55146a.f55158a.q(null);
        }
        return androidx.room.I.Y0(null);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [Cj.i, kotlin.jvm.functions.Function2] */
    @Override // v1.k
    public Object f(v1.i iVar) {
        Aj.k kVar = (Aj.k) this.f11144a;
        dl.H h6 = (dl.H) this.f11145b;
        ?? r22 = (Cj.i) this.f11146c;
        A2.a aVar = new A2.a(6, (InterfaceC3061p0) kVar.get(C3059o0.f43021a));
        EnumC0644k enumC0644k = EnumC0644k.f11132a;
        v1.o oVar = iVar.f56601c;
        if (oVar != null) {
            oVar.z(aVar, enumC0644k);
        }
        return dl.J.x(dl.J.b(kVar), null, h6, new I4.j((Function2) r22, iVar, (Continuation) null), 1);
    }

    public /* synthetic */ C0649p(Object obj, Object obj2, Object obj3) {
        this.f11144a = obj;
        this.f11145b = obj2;
        this.f11146c = obj3;
    }
}
