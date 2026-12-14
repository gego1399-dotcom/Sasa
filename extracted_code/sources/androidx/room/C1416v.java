package androidx.room;

import android.os.RemoteException;
import android.util.Log;
import java.util.Collection;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import xj.C5226j;

/* renamed from: androidx.room.v, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1416v {

    /* renamed from: a, reason: collision with root package name */
    public final Ve.a f22515a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f22516b;

    /* renamed from: c, reason: collision with root package name */
    public final String[] f22517c;

    /* renamed from: d, reason: collision with root package name */
    public final Set f22518d;

    public C1416v(Ve.a observer, int[] tableIds, String[] tableNames) {
        Intrinsics.d(observer, "observer");
        Intrinsics.d(tableIds, "tableIds");
        Intrinsics.d(tableNames, "tableNames");
        this.f22515a = observer;
        this.f22516b = tableIds;
        this.f22517c = tableNames;
        if (tableIds.length != tableNames.length) {
            throw new IllegalStateException("Check failed.");
        }
        this.f22518d = !(tableNames.length == 0) ? kotlin.collections.o.i(tableNames[0]) : kotlin.collections.u.f50854a;
    }

    public final void a(Set invalidatedTablesIds) {
        Intrinsics.d(invalidatedTablesIds, "invalidatedTablesIds");
        int[] iArr = this.f22516b;
        int length = iArr.length;
        Collection tables = kotlin.collections.u.f50854a;
        if (length != 0) {
            if (length != 1) {
                C5226j c5226j = new C5226j();
                int length2 = iArr.length;
                int i10 = 0;
                int i11 = 0;
                while (i10 < length2) {
                    int i12 = i11 + 1;
                    if (invalidatedTablesIds.contains(Integer.valueOf(iArr[i10]))) {
                        c5226j.add(this.f22517c[i11]);
                    }
                    i10++;
                    i11 = i12;
                }
                tables = kotlin.collections.o.b(c5226j);
            } else if (invalidatedTablesIds.contains(Integer.valueOf(iArr[0]))) {
                tables = this.f22518d;
            }
        }
        if (tables.isEmpty()) {
            return;
        }
        Ve.a aVar = this.f22515a;
        aVar.getClass();
        Intrinsics.d(tables, "tables");
        C1410o c1410o = (C1410o) aVar.f17034c;
        if (((AtomicBoolean) c1410o.f22492f).get()) {
            return;
        }
        try {
            InterfaceC1403h interfaceC1403h = (InterfaceC1403h) c1410o.f22493g;
            if (interfaceC1403h != null) {
                interfaceC1403h.S(c1410o.f22488b, (String[]) tables.toArray(new String[0]));
            }
        } catch (RemoteException e10) {
            Log.w("ROOM", "Cannot broadcast invalidation", e10);
        }
    }
}
