package mi;

import O4.C0650q;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.location.Location;
import android.util.Log;
import android.view.View;
import com.google.android.gms.location.LocationSettingsResult;
import com.google.android.gms.location.LocationSettingsStates;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import de.C2959j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import k3.InterfaceC4016g;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import o2.C4479d;
import sb.InterfaceC4798b;
import tc.InterfaceC4870f;
import x5.C5185a;
import x5.C5188d;

/* renamed from: mi.x0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C4321x0 implements Sh.c, ni.b, v1.k, InterfaceC4016g, InterfaceC4798b, InterfaceC4870f, OnSuccessListener, OnFailureListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52072a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f52073b;

    public /* synthetic */ C4321x0(int i10, Object obj) {
        this.f52072a = i10;
        this.f52073b = obj;
    }

    @Override // sb.InterfaceC4798b
    public Object A() {
        SQLiteDatabase a2;
        int i10 = this.f52072a;
        Object obj = this.f52073b;
        switch (i10) {
            case 5:
                rb.h hVar = (rb.h) ((rb.c) obj);
                hVar.getClass();
                int i11 = mb.a.f51750e;
                C2959j c2959j = new C2959j(10);
                c2959j.f42403b = null;
                c2959j.f42406e = new ArrayList();
                c2959j.f42404c = null;
                c2959j.f42405d = "";
                HashMap hashMap = new HashMap();
                a2 = hVar.a();
                a2.beginTransaction();
                try {
                    mb.a aVar = (mb.a) rb.h.h(a2.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new C0650q(hVar, hashMap, c2959j, 11));
                    a2.setTransactionSuccessful();
                    return aVar;
                } finally {
                }
            case 6:
                rb.h hVar2 = (rb.h) ((rb.d) obj);
                long a10 = hVar2.f54599b.a() - hVar2.f54601d.f54588d;
                a2 = hVar2.a();
                a2.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(a10)};
                    Cursor rawQuery = a2.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    try {
                        Cursor cursor = rawQuery;
                        while (cursor.moveToNext()) {
                            hVar2.e(cursor.getInt(0), mb.c.MESSAGE_TOO_OLD, cursor.getString(1));
                        }
                        rawQuery.close();
                        int delete = a2.delete("events", "timestamp_ms < ?", strArr);
                        a2.setTransactionSuccessful();
                        a2.endTransaction();
                        return Integer.valueOf(delete);
                    } catch (Throwable th2) {
                        rawQuery.close();
                        throw th2;
                    }
                } finally {
                }
            case 7:
                rb.h hVar3 = (rb.h) ((rb.c) ((Wd.d) obj).f17994i);
                a2 = hVar3.a();
                a2.beginTransaction();
                try {
                    a2.compileStatement("DELETE FROM log_event_dropped").execute();
                    a2.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + hVar3.f54599b.a()).execute();
                    a2.setTransactionSuccessful();
                    return null;
                } finally {
                }
            default:
                Em.X x10 = (Em.X) obj;
                Iterator it = ((Iterable) ((rb.h) ((rb.d) x10.f4419c)).c(new io.sentry.android.core.performance.d(22))).iterator();
                while (it.hasNext()) {
                    ((Bd.o) x10.f4420d).R((jb.i) it.next(), 1, false);
                }
                return null;
        }
    }

    @Override // ni.b
    public boolean a(View view) {
        for (Class cls : (Class[]) this.f52073b) {
            if (cls.isInstance(view)) {
                return true;
            }
        }
        return false;
    }

    @Override // k3.InterfaceC4016g
    public long b(long j10) {
        return C2.P.k((j10 * r0.f50494e) / 1000000, 0L, ((k3.s) this.f52073b).f50499j - 1);
    }

    public void c() {
        Function2 function2 = (Function2) this.f52073b;
        synchronized (r0.n.f54460c) {
            r0.n.f54465h = CollectionsKt.e0(r0.n.f54465h, function2);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // v1.k
    public Object f(v1.i iVar) {
        iVar.b(((o2.v) ((C4479d) this.f52073b).f53358b).a());
        return "evaluateJavascript Future";
    }

    @Override // Sh.c
    public void k(Object obj) {
        int i10 = this.f52072a;
        C4285f c4285f = (C4285f) this.f52073b;
        switch (i10) {
            case 0:
                if (!(obj instanceof List)) {
                    Result.Companion companion = Result.INSTANCE;
                    c4285f.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewPoint.pigeon_newInstance'.", "")))));
                    break;
                } else {
                    List list = (List) obj;
                    if (list.size() <= 1) {
                        Result.Companion companion2 = Result.INSTANCE;
                        c4285f.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                        break;
                    } else {
                        Result.Companion companion3 = Result.INSTANCE;
                        Object obj2 = list.get(0);
                        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.String");
                        Object obj3 = list.get(1);
                        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                        c4285f.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a((String) obj2, (String) obj3, (String) list.get(2))))));
                        break;
                    }
                }
            default:
                if (!(obj instanceof List)) {
                    Result.Companion companion4 = Result.INSTANCE;
                    c4285f.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.X509Certificate.pigeon_newInstance'.", "")))));
                    break;
                } else {
                    List list2 = (List) obj;
                    if (list2.size() <= 1) {
                        Result.Companion companion5 = Result.INSTANCE;
                        c4285f.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                        break;
                    } else {
                        Result.Companion companion6 = Result.INSTANCE;
                        Object obj4 = list2.get(0);
                        Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                        Object obj5 = list2.get(1);
                        Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                        c4285f.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a((String) obj4, (String) obj5, (String) list2.get(2))))));
                        break;
                    }
                }
        }
    }

    @Override // tc.InterfaceC4870f
    public void onComplete(Task task) {
        C5185a c5185a = (C5185a) this.f52073b;
        if (!task.m()) {
            c5185a.a();
            return;
        }
        com.google.android.gms.location.h hVar = (com.google.android.gms.location.h) task.j();
        if (hVar == null) {
            c5185a.a();
        } else {
            LocationSettingsStates locationSettingsStates = ((LocationSettingsResult) hVar.f5106a).f30619b;
            c5185a.f57393a.success(Boolean.valueOf((locationSettingsStates != null && locationSettingsStates.f30620a) || (locationSettingsStates != null && locationSettingsStates.f30621b)));
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        Rh.p pVar = (Rh.p) this.f52073b;
        Log.e("Geolocator", "Error trying to get last the last known GPS location");
        pVar.onError(2);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        switch (this.f52072a) {
            case 11:
                C5188d c5188d = (C5188d) this.f52073b;
                c5188d.h(c5188d.f57410f);
                break;
            default:
                ((Rh.p) this.f52073b).a((Location) obj);
                break;
        }
    }
}
