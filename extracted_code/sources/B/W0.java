package B;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.view.MotionEvent;
import com.google.android.recaptcha.internal.AbstractC2550t6;
import com.google.android.recaptcha.internal.EnumC2456j1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public class W0 implements R0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f1083a;

    /* renamed from: b, reason: collision with root package name */
    public long f1084b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f1085c;

    /* JADX WARN: Multi-variable type inference failed */
    public W0(Context context, int i10, long j10) {
        this.f1083a = j10;
        Zd.e eVar = new Zd.e(context, null, 0 == true ? 1 : 0, 1, 1);
        this.f1085c = eVar;
        SQLiteDatabase writableDatabase = eVar.getWritableDatabase();
        EnumC2456j1 enumC2456j1 = EnumC2456j1.MEC_ID;
        String e10 = AbstractC2550t6.e(enumC2456j1);
        String e11 = AbstractC2550t6.e(enumC2456j1);
        String e12 = AbstractC2550t6.e(enumC2456j1);
        int i11 = (int) (i10 * 0.2f);
        int i12 = 1 < i11 ? i11 : 1;
        int length = String.valueOf(i10).length();
        StringBuilder sb2 = new StringBuilder(length + 165 + e10.length() + 25 + e11.length() + 24 + e12.length() + 7 + String.valueOf(i12).length() + 31);
        sb2.append("\n        CREATE TRIGGER tgr48932\n        AFTER INSERT ON tbl64158\n        WHEN (SELECT COUNT(*) FROM tbl64158) > ");
        sb2.append(i10);
        sb2.append("\n        BEGIN\n          DELETE FROM tbl64158 WHERE ");
        sb2.append(e10);
        A.B.z(sb2, " IN (\n            SELECT ", e11, " FROM tbl64158 ORDER BY ", e12);
        sb2.append(" LIMIT ");
        sb2.append(i12);
        sb2.append("\n          );\n        END;\n    ");
        String Y02 = kotlin.text.l.Y0(sb2.toString());
        Intrinsics.checkNotNull(writableDatabase);
        writableDatabase.beginTransaction();
        try {
            writableDatabase.execSQL("DROP TRIGGER IF EXISTS tgr48932");
            writableDatabase.execSQL(Y02);
            Unit unit = Unit.INSTANCE;
            writableDatabase.setTransactionSuccessful();
        } finally {
            writableDatabase.endTransaction();
        }
    }

    @Override // B.R0
    public boolean a() {
        return true;
    }

    @Override // B.R0
    public long b(AbstractC0159s abstractC0159s, AbstractC0159s abstractC0159s2, AbstractC0159s abstractC0159s3) {
        return Long.MAX_VALUE;
    }

    public synchronized Object c(Object obj) {
        Y6.j jVar;
        jVar = (Y6.j) ((LinkedHashMap) this.f1085c).get(obj);
        return jVar != null ? jVar.f18677a : null;
    }

    public int d(Object obj) {
        return 1;
    }

    public void e(Object obj, Object obj2) {
    }

    public synchronized Object f(Object obj, Object obj2) {
        int d7 = d(obj2);
        long j10 = d7;
        if (j10 >= this.f1083a) {
            e(obj, obj2);
            return null;
        }
        if (obj2 != null) {
            this.f1084b += j10;
        }
        Y6.j jVar = (Y6.j) ((LinkedHashMap) this.f1085c).put(obj, obj2 == null ? null : new Y6.j(d7, obj2));
        if (jVar != null) {
            this.f1084b -= jVar.f18678b;
            if (!jVar.f18677a.equals(obj2)) {
                e(obj, jVar.f18677a);
            }
        }
        k(this.f1083a);
        return jVar != null ? jVar.f18677a : null;
    }

    public long h(long j10) {
        long j11 = j10 + this.f1084b;
        if (j11 <= 0) {
            return 0L;
        }
        long j12 = this.f1083a;
        Y y6 = Y.f1088a;
        return j11 - ((j11 / j12) * j12);
    }

    public AbstractC0159s i(long j10, AbstractC0159s abstractC0159s, AbstractC0159s abstractC0159s2, AbstractC0159s abstractC0159s3) {
        long j11 = this.f1084b;
        long j12 = j10 + j11;
        long j13 = this.f1083a;
        return j12 > j13 ? ((T0) this.f1085c).p(j13 - j11, abstractC0159s, abstractC0159s3, abstractC0159s2) : abstractC0159s2;
    }

    public synchronized void k(long j10) {
        while (this.f1084b > j10) {
            Iterator it = ((LinkedHashMap) this.f1085c).entrySet().iterator();
            Map.Entry entry = (Map.Entry) it.next();
            Y6.j jVar = (Y6.j) entry.getValue();
            this.f1084b -= jVar.f18678b;
            Object key = entry.getKey();
            it.remove();
            e(key, jVar.f18677a);
        }
    }

    public void m(MotionEvent motionEvent, String str) {
        long eventTime = motionEvent.getEventTime();
        if (eventTime - this.f1084b < this.f1083a) {
            return;
        }
        SQLiteDatabase writableDatabase = ((Zd.e) this.f1085c).getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(AbstractC2550t6.e(EnumC2456j1.MEC_ACTIVITY_NAME), str.getBytes(kotlin.text.a.f50919a));
        contentValues.put(AbstractC2550t6.e(EnumC2456j1.MEC_DOWN_TIME), Long.valueOf(motionEvent.getDownTime()));
        contentValues.put(AbstractC2550t6.e(EnumC2456j1.MEC_EVENT_TIME), Long.valueOf(motionEvent.getEventTime()));
        contentValues.put(AbstractC2550t6.e(EnumC2456j1.MEC_ACTION), Integer.valueOf(motionEvent.getAction()));
        contentValues.put(AbstractC2550t6.e(EnumC2456j1.MEC_POINTER_COUNT), Integer.valueOf(motionEvent.getPointerCount()));
        contentValues.put(AbstractC2550t6.e(EnumC2456j1.MEC_META_STATE), Integer.valueOf(motionEvent.getMetaState()));
        contentValues.put(AbstractC2550t6.e(EnumC2456j1.MEC_BUTTON_STATE), Integer.valueOf(motionEvent.getButtonState()));
        contentValues.put(AbstractC2550t6.e(EnumC2456j1.MEC_X), Float.valueOf(motionEvent.getRawX()));
        contentValues.put(AbstractC2550t6.e(EnumC2456j1.MEC_Y), Float.valueOf(motionEvent.getRawY()));
        contentValues.put(AbstractC2550t6.e(EnumC2456j1.MEC_DEVICE_ID), Integer.valueOf(motionEvent.getDeviceId()));
        contentValues.put(AbstractC2550t6.e(EnumC2456j1.MEC_TOOL_TYPE), Integer.valueOf(motionEvent.getToolType(motionEvent.getActionIndex())));
        contentValues.put(AbstractC2550t6.e(EnumC2456j1.MEC_EDGE_FLAGS), Integer.valueOf(motionEvent.getEdgeFlags()));
        contentValues.put(AbstractC2550t6.e(EnumC2456j1.MEC_SOURCE), Integer.valueOf(motionEvent.getSource()));
        contentValues.put(AbstractC2550t6.e(EnumC2456j1.MEC_PRESSURE), Float.valueOf(motionEvent.getPressure()));
        contentValues.put(AbstractC2550t6.e(EnumC2456j1.MEC_SIZE), Float.valueOf(motionEvent.getSize()));
        contentValues.put(AbstractC2550t6.e(EnumC2456j1.MEC_FLAGS), Integer.valueOf(motionEvent.getFlags()));
        writableDatabase.insert("tbl64158", null, contentValues);
        this.f1084b = eventTime;
    }

    @Override // B.R0
    public AbstractC0159s p(long j10, AbstractC0159s abstractC0159s, AbstractC0159s abstractC0159s2, AbstractC0159s abstractC0159s3) {
        return ((T0) this.f1085c).p(h(j10), abstractC0159s, abstractC0159s2, i(j10, abstractC0159s, abstractC0159s3, abstractC0159s2));
    }

    @Override // B.R0
    public AbstractC0159s s(long j10, AbstractC0159s abstractC0159s, AbstractC0159s abstractC0159s2, AbstractC0159s abstractC0159s3) {
        return ((T0) this.f1085c).s(h(j10), abstractC0159s, abstractC0159s2, i(j10, abstractC0159s, abstractC0159s3, abstractC0159s2));
    }

    public W0(List list) {
        this.f1085c = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            io.sentry.android.core.anr.f fVar = (io.sentry.android.core.anr.f) it.next();
            if (fVar != null) {
                ((ArrayList) this.f1085c).add(fVar);
            }
        }
        Collections.sort((ArrayList) this.f1085c);
        if (!((ArrayList) this.f1085c).isEmpty()) {
            this.f1083a = ((io.sentry.android.core.anr.f) ((ArrayList) this.f1085c).get(0)).f48323b;
            this.f1084b = ((io.sentry.android.core.anr.f) j0.f.d(1, (ArrayList) this.f1085c)).f48323b + 10000;
        } else {
            this.f1083a = 0L;
            this.f1084b = 0L;
        }
    }

    public W0(long j10) {
        this.f1085c = new LinkedHashMap(100, 0.75f, true);
        this.f1083a = j10;
    }

    public W0(long j10, long j11, Date date) {
        this.f1083a = j10;
        this.f1084b = j11;
        this.f1085c = date;
    }

    public W0(T0 t02, long j10) {
        Y y6 = Y.f1088a;
        this.f1085c = t02;
        this.f1083a = (t02.l() + t02.g()) * 1000000;
        this.f1084b = j10 * 1000000;
    }
}
