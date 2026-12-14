package Jd;

import C2.C0216i;
import Fi.N;
import V2.r;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import be.C1521c;
import be.m;
import be.s;
import be.v;
import be.x;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import dc.C2914i0;
import de.AbstractC2952c;
import de.p;
import java.lang.Thread;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import me.C4252c;
import me.C4253d;
import sb.InterfaceC4798b;
import tc.C4881q;

/* loaded from: classes3.dex */
public final /* synthetic */ class b implements h, OnSuccessListener, InterfaceC4798b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8448a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8449b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f8450c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f8451d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f8452e;

    public /* synthetic */ b(g gVar, Object obj, long j10, TimeUnit timeUnit, int i10) {
        this.f8448a = i10;
        this.f8449b = gVar;
        this.f8452e = obj;
        this.f8450c = j10;
        this.f8451d = timeUnit;
    }

    @Override // sb.InterfaceC4798b
    public Object A() {
        Wd.d dVar = (Wd.d) this.f8449b;
        Iterable iterable = (Iterable) this.f8452e;
        jb.i iVar = (jb.i) this.f8451d;
        rb.h hVar = (rb.h) ((rb.d) dVar.f17988c);
        hVar.getClass();
        if (iterable.iterator().hasNext()) {
            String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + rb.h.g(iterable);
            SQLiteDatabase a2 = hVar.a();
            a2.beginTransaction();
            try {
                a2.compileStatement(str).execute();
                Cursor rawQuery = a2.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                try {
                    Cursor cursor = rawQuery;
                    while (cursor.moveToNext()) {
                        hVar.e(cursor.getInt(0), mb.c.MAX_RETRIES_REACHED, cursor.getString(1));
                    }
                    rawQuery.close();
                    a2.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                    a2.setTransactionSuccessful();
                } catch (Throwable th2) {
                    rawQuery.close();
                    throw th2;
                }
            } finally {
                a2.endTransaction();
            }
        }
        hVar.c(new C1521c(((tb.a) dVar.f17992g).a() + this.f8450c, iVar));
        return null;
    }

    @Override // Jd.h
    public ScheduledFuture a(final N n) {
        switch (this.f8448a) {
            case 0:
                g gVar = (g) this.f8449b;
                Runnable runnable = (Runnable) this.f8452e;
                return gVar.f8470b.schedule(new e(gVar, runnable, n, 1), this.f8450c, (TimeUnit) this.f8451d);
            default:
                final g gVar2 = (g) this.f8449b;
                final Callable callable = (Callable) this.f8452e;
                return gVar2.f8470b.schedule(new Callable() { // from class: Jd.f
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return g.this.f8469a.submit(new Aa.c(15, callable, n));
                    }
                }, this.f8450c, (TimeUnit) this.f8451d);
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        s sVar = (s) this.f8449b;
        Task task = (Task) this.f8452e;
        Task task2 = (Task) this.f8451d;
        C2914i0 c2914i0 = sVar.f23074y;
        if (this.f8450c != sVar.f23047B) {
            c2914i0.i("Ignoring getToken result, because this was not the latest attempt.", null, new Object[0]);
            return;
        }
        m mVar = sVar.f23060h;
        m mVar2 = m.f23023b;
        if (mVar != mVar2) {
            if (mVar == m.f23022a) {
                c2914i0.i("Not opening connection after token refresh, because connection was set to disconnected", null, new Object[0]);
                return;
            }
            return;
        }
        c2914i0.i("Successfully fetched token, opening connection", null, new Object[0]);
        String str = (String) task.j();
        String str2 = (String) task2.j();
        m mVar3 = sVar.f23060h;
        kotlin.jvm.internal.j.O(mVar3 == mVar2, "Trying to open network connection while in the wrong state: %s", mVar3);
        if (str == null) {
            p pVar = sVar.f23053a;
            pVar.getClass();
            pVar.t(AbstractC2952c.f42373c, Boolean.FALSE);
        }
        sVar.f23067q = str;
        sVar.f23069s = str2;
        sVar.f23060h = m.f23024c;
        C0216i c0216i = new C0216i(sVar.u, sVar.f23054b, sVar.f23055c, sVar, sVar.f23046A, str2);
        sVar.f23059g = c0216i;
        C2914i0 c2914i02 = (C2914i0) c0216i.f2349e;
        if (c2914i02.p()) {
            c2914i02.i("Opening a connection", null, new Object[0]);
        }
        x xVar = (x) c0216i.f2347c;
        r rVar = xVar.f23084a;
        C4252c c4252c = (C4252c) rVar.f16520b;
        C2914i0 c2914i03 = ((x) rVar.f16521c).f23093j;
        try {
            c4252c.c();
        } catch (C4253d e10) {
            if (c2914i03.p()) {
                c2914i03.i("Error connecting", e10, new Object[0]);
            }
            c4252c.a();
            try {
                me.f fVar = c4252c.f51878g;
                if (fVar.f51895g.getState() != Thread.State.NEW) {
                    fVar.f51895g.join();
                }
                c4252c.f51882k.join();
            } catch (InterruptedException e11) {
                c2914i03.j("Interrupted while shutting down websocket threads", e11);
            }
        }
        xVar.f23091h = xVar.f23092i.schedule(new v(xVar, 0), 30000L, TimeUnit.MILLISECONDS);
    }

    public /* synthetic */ b(Wd.d dVar, Iterable iterable, jb.i iVar, long j10) {
        this.f8448a = 3;
        this.f8449b = dVar;
        this.f8452e = iterable;
        this.f8451d = iVar;
        this.f8450c = j10;
    }

    public /* synthetic */ b(s sVar, long j10, C4881q c4881q, C4881q c4881q2) {
        this.f8448a = 2;
        this.f8449b = sVar;
        this.f8450c = j10;
        this.f8452e = c4881q;
        this.f8451d = c4881q2;
    }
}
