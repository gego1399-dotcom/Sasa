package eh;

import Em.X;
import Kj.o;
import T2.p;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteQuery;
import android.os.Handler;
import bh.C1524b;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import r4.InterfaceC4699e;
import s4.C4780h;

/* loaded from: classes.dex */
public final /* synthetic */ class h implements o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44119a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f44120b;

    public /* synthetic */ h(int i10, Object obj) {
        this.f44119a = i10;
        this.f44120b = obj;
    }

    @Override // Kj.o
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.f44119a) {
            case 0:
                X x10 = (X) this.f44120b;
                long longValue = ((Long) obj).longValue();
                String stackTrace = (String) obj2;
                String threadName = (String) obj3;
                boolean booleanValue = ((Boolean) obj4).booleanValue();
                Intrinsics.d(stackTrace, "stackTrace");
                Intrinsics.d(threadName, "threadName");
                ((Handler) x10.f4420d).post(new p(27, x10, new C1524b(longValue, booleanValue, threadName, stackTrace)));
                return Unit.INSTANCE;
            default:
                InterfaceC4699e interfaceC4699e = (InterfaceC4699e) this.f44120b;
                SQLiteQuery sQLiteQuery = (SQLiteQuery) obj4;
                Intrinsics.checkNotNull(sQLiteQuery);
                interfaceC4699e.c(new C4780h(sQLiteQuery));
                return new SQLiteCursor((SQLiteCursorDriver) obj2, (String) obj3, sQLiteQuery);
        }
    }
}
