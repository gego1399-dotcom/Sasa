package androidx.room;

import O4.C0640g;
import Rd.A0;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import i4.InterfaceC3683b;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import nc.J0;
import q4.InterfaceC4643a;
import q4.InterfaceC4644b;
import q4.InterfaceC4645c;
import r4.InterfaceC4695a;
import r4.InterfaceC4696b;
import r4.InterfaceC4697c;
import t4.C4850a;

/* renamed from: androidx.room.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1420z {

    /* renamed from: a, reason: collision with root package name */
    public boolean f22520a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f22521b;

    /* renamed from: c, reason: collision with root package name */
    public final C1396a f22522c;

    /* renamed from: d, reason: collision with root package name */
    public final L f22523d;

    /* renamed from: e, reason: collision with root package name */
    public final List f22524e;

    /* renamed from: f, reason: collision with root package name */
    public final InterfaceC3683b f22525f;

    /* renamed from: g, reason: collision with root package name */
    public final InterfaceC4697c f22526g;

    /* renamed from: h, reason: collision with root package name */
    public InterfaceC4695a f22527h;

    public C1420z(C1396a c1396a, C5.i iVar, D.J j10) {
        D d7 = c1396a.f22423g;
        this.f22522c = c1396a;
        this.f22523d = new C1418x();
        List list = c1396a.f22421e;
        this.f22524e = list == null ? CollectionsKt.emptyList() : list;
        List plus = CollectionsKt.plus(list == null ? CollectionsKt.emptyList() : list, new C1419y(new W7.p(4, this)));
        Context context = c1396a.f22417a;
        String str = c1396a.f22418b;
        InterfaceC4696b interfaceC4696b = c1396a.f22419c;
        C0640g migrationContainer = c1396a.f22420d;
        boolean z5 = c1396a.f22422f;
        Executor queryExecutor = c1396a.f22424h;
        Executor transactionExecutor = c1396a.f22425i;
        Intent intent = c1396a.f22426j;
        boolean z6 = c1396a.f22427k;
        boolean z10 = c1396a.f22428l;
        Set set = c1396a.m;
        String str2 = c1396a.n;
        File file = c1396a.f22429o;
        Callable callable = c1396a.f22430p;
        List typeConverters = c1396a.f22431q;
        List autoMigrationSpecs = c1396a.f22432r;
        boolean z11 = c1396a.f22433s;
        InterfaceC4644b interfaceC4644b = c1396a.f22434t;
        Aj.k kVar = c1396a.u;
        Intrinsics.d(context, "context");
        Intrinsics.d(migrationContainer, "migrationContainer");
        Intrinsics.d(queryExecutor, "queryExecutor");
        Intrinsics.d(transactionExecutor, "transactionExecutor");
        Intrinsics.d(typeConverters, "typeConverters");
        Intrinsics.d(autoMigrationSpecs, "autoMigrationSpecs");
        C1396a c1396a2 = new C1396a(context, str, interfaceC4696b, migrationContainer, plus, z5, d7, queryExecutor, transactionExecutor, intent, z6, z10, set, str2, file, callable, typeConverters, autoMigrationSpecs, z11, interfaceC4644b, kVar);
        c1396a2.f22435v = c1396a.f22435v;
        InterfaceC4697c interfaceC4697c = (InterfaceC4697c) iVar.invoke(c1396a2);
        this.f22526g = interfaceC4697c;
        J0 j02 = new J0(interfaceC4697c);
        String str3 = c1396a.f22418b;
        this.f22525f = new i4.s(j02, str3 == null ? ":memory:" : str3, j10);
        boolean z12 = d7 == D.f22368c;
        if (interfaceC4697c != null) {
            interfaceC4697c.setWriteAheadLoggingEnabled(z12);
        }
    }

    public static final void a(C1420z c1420z, InterfaceC4643a interfaceC4643a) {
        Object m66constructorimpl;
        L l10 = c1420z.f22523d;
        b(interfaceC4643a);
        C1396a c1396a = c1420z.f22522c;
        D d7 = c1396a.f22423g;
        D d8 = D.f22368c;
        if (d7 == d8) {
            P4.y.S("PRAGMA journal_mode = WAL", interfaceC4643a);
        } else {
            P4.y.S("PRAGMA journal_mode = TRUNCATE", interfaceC4643a);
        }
        if (c1396a.f22423g == d8) {
            P4.y.S("PRAGMA synchronous = NORMAL", interfaceC4643a);
        } else {
            P4.y.S("PRAGMA synchronous = FULL", interfaceC4643a);
        }
        InterfaceC4645c p22 = interfaceC4643a.p2("PRAGMA user_version");
        try {
            p22.l2();
            int i10 = (int) p22.getLong(0);
            A0.n(p22, null);
            if (i10 != l10.getVersion()) {
                P4.y.S("BEGIN EXCLUSIVE TRANSACTION", interfaceC4643a);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    if (i10 == 0) {
                        c1420z.c(interfaceC4643a);
                    } else {
                        c1420z.d(interfaceC4643a, i10, l10.getVersion());
                    }
                    P4.y.S("PRAGMA user_version = " + l10.getVersion(), interfaceC4643a);
                    m66constructorimpl = Result.m66constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
                }
                if (Result.m73isSuccessimpl(m66constructorimpl)) {
                    P4.y.S("END TRANSACTION", interfaceC4643a);
                }
                Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(m66constructorimpl);
                if (m69exceptionOrNullimpl != null) {
                    P4.y.S("ROLLBACK TRANSACTION", interfaceC4643a);
                    throw m69exceptionOrNullimpl;
                }
            }
            c1420z.e(interfaceC4643a);
        } finally {
        }
    }

    public static void b(InterfaceC4643a interfaceC4643a) {
        InterfaceC4645c p22 = interfaceC4643a.p2("PRAGMA busy_timeout");
        try {
            p22.l2();
            long j10 = p22.getLong(0);
            A0.n(p22, null);
            if (j10 < 3000) {
                P4.y.S("PRAGMA busy_timeout = 3000", interfaceC4643a);
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                A0.n(p22, th2);
                throw th3;
            }
        }
    }

    public final void c(InterfaceC4643a connection) {
        Intrinsics.d(connection, "connection");
        InterfaceC4645c p22 = connection.p2("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z5 = false;
            if (p22.l2()) {
                if (p22.getLong(0) == 0) {
                    z5 = true;
                }
            }
            A0.n(p22, null);
            L l10 = this.f22523d;
            l10.createAllTables(connection);
            if (!z5) {
                K onValidateSchema = l10.onValidateSchema(connection);
                if (!onValidateSchema.f22380a) {
                    throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + onValidateSchema.f22381b).toString());
                }
            }
            f(connection);
            l10.onCreate(connection);
            Iterator it = this.f22524e.iterator();
            while (it.hasNext()) {
                ((B) it.next()).getClass();
                if (connection instanceof C4850a) {
                    InterfaceC4695a db2 = ((C4850a) connection).f55100a;
                    Intrinsics.d(db2, "db");
                }
            }
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x009d A[EDGE_INSN: B:131:0x009d->B:115:0x009d BREAK  A[LOOP:4: B:93:0x0025->B:116:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(q4.InterfaceC4643a r13, int r14, int r15) {
        /*
            Method dump skipped, instructions count: 505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.C1420z.d(q4.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(q4.InterfaceC4643a r10) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.C1420z.e(q4.a):void");
    }

    public final void f(InterfaceC4643a interfaceC4643a) {
        P4.y.S("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)", interfaceC4643a);
        P4.y.S(Zl.b.q(this.f22523d.getIdentityHash()), interfaceC4643a);
    }

    public C1420z(C1396a c1396a, L l10, E e10) {
        int i10;
        InterfaceC3683b A9;
        D d7 = c1396a.f22423g;
        InterfaceC4696b interfaceC4696b = c1396a.f22419c;
        InterfaceC4644b interfaceC4644b = c1396a.f22434t;
        String str = c1396a.f22418b;
        this.f22522c = c1396a;
        this.f22523d = l10;
        List list = c1396a.f22421e;
        this.f22524e = list == null ? CollectionsKt.emptyList() : list;
        if (interfaceC4644b != null) {
            this.f22526g = null;
            if (interfaceC4644b.g()) {
                A9 = new i4.s(new V2.r(this, interfaceC4644b), str == null ? ":memory:" : str, e10);
            } else if (str == null) {
                A9 = AbstractC2205j0.B(new V2.r(this, interfaceC4644b));
            } else {
                V2.r rVar = new V2.r(this, interfaceC4644b);
                int ordinal = d7.ordinal();
                if (ordinal == 1) {
                    i10 = 1;
                } else {
                    if (ordinal != 2) {
                        throw new IllegalStateException(("Can't get max number of reader for journal mode '" + d7 + '\'').toString());
                    }
                    i10 = 4;
                }
                int ordinal2 = d7.ordinal();
                if (ordinal2 != 1 && ordinal2 != 2) {
                    throw new IllegalStateException(("Can't get max number of writers for journal mode '" + d7 + '\'').toString());
                }
                A9 = AbstractC2205j0.A(rVar, str, i10);
            }
            this.f22525f = A9;
        } else if (interfaceC4696b != null) {
            Context context = c1396a.f22417a;
            Intrinsics.d(context, "context");
            InterfaceC4697c a2 = interfaceC4696b.a(new C2.T(context, str, new Hh.H(this, l10.getVersion()), false, false));
            this.f22526g = a2;
            this.f22525f = new i4.s(new J0(a2), str == null ? ":memory:" : str, e10);
        } else {
            throw new IllegalArgumentException("SQLiteManager was constructed with both null driver and open helper factory!");
        }
        boolean z5 = d7 == D.f22368c;
        InterfaceC4697c interfaceC4697c = this.f22526g;
        if (interfaceC4697c != null) {
            interfaceC4697c.setWriteAheadLoggingEnabled(z5);
        }
    }
}
