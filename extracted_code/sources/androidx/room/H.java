package androidx.room;

import Rd.A0;
import Rj.InterfaceC0848d;
import android.content.Intent;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import dc.C2912h0;
import j4.AbstractC3920a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import k4.AbstractC4017a;
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import q4.InterfaceC4643a;
import q4.InterfaceC4644b;
import q4.InterfaceC4645c;
import r4.InterfaceC4695a;
import r4.InterfaceC4697c;
import r4.InterfaceC4699e;
import t4.C4850a;

/* loaded from: classes.dex */
public abstract class H {
    public static final C Companion = new C();
    public static final int MAX_BIND_PARAMETER_CNT = 999;
    private boolean allowMainThreadQueries;
    private AbstractC4017a autoCloser;
    private C1396a configuration;
    private C1420z connectionManager;
    private dl.G coroutineScope;
    private Executor internalQueryExecutor;
    private C1406k internalTracker;
    private Executor internalTransactionExecutor;
    protected List<? extends B> mCallbacks;
    protected volatile InterfaceC4695a mDatabase;
    private Aj.k transactionContext;
    private final h4.a closeBarrier = new h4.a(new Pd.c(0, this, H.class, "onClosed", "onClosed()V", 0, 3));
    private final ThreadLocal<Aj.k> suspendingTransactionContext = new ThreadLocal<>();
    private final Map<InterfaceC0848d, Object> typeConverters = new LinkedHashMap();
    private boolean useTempTrackingTable = true;

    public static final void access$onClosed(H h6) {
        dl.G g8 = h6.coroutineScope;
        if (g8 == null) {
            Intrinsics.k("coroutineScope");
            throw null;
        }
        dl.J.h(g8, null);
        C1410o c1410o = h6.getInvalidationTracker().f22479i;
        if (c1410o != null) {
            c1410o.d();
        }
        C1420z c1420z = h6.connectionManager;
        if (c1420z == null) {
            Intrinsics.k("connectionManager");
            throw null;
        }
        c1420z.f22525f.close();
        InterfaceC4697c interfaceC4697c = c1420z.f22526g;
        if (interfaceC4697c != null) {
            interfaceC4697c.close();
        }
    }

    @kotlin.c
    public static /* synthetic */ void getMCallbacks$annotations() {
    }

    @kotlin.c
    public static /* synthetic */ void getMDatabase$annotations() {
    }

    public static /* synthetic */ Cursor query$default(H h6, InterfaceC4699e interfaceC4699e, CancellationSignal cancellationSignal, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: query");
        }
        if ((i10 & 2) != 0) {
            cancellationSignal = null;
        }
        return h6.query(interfaceC4699e, cancellationSignal);
    }

    public final Object a(Function0 function0) {
        if (!inCompatibilityMode()) {
            return A2.k.O(this, false, true, new al.q(1, function0));
        }
        beginTransaction();
        try {
            Object invoke = function0.invoke();
            setTransactionSuccessful();
            return invoke;
        } finally {
            endTransaction();
        }
    }

    public final void addTypeConverter$room_runtime(InterfaceC0848d kclass, Object converter) {
        Intrinsics.d(kclass, "kclass");
        Intrinsics.d(converter, "converter");
        this.typeConverters.put(kclass, converter);
    }

    public void assertNotMainThread() {
        if (!this.allowMainThreadQueries && isMainThread$room_runtime()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public void assertNotSuspendingTransaction() {
        if (!inCompatibilityMode() || inTransaction()) {
            return;
        }
        Aj.k kVar = this.suspendingTransactionContext.get();
        if ((kVar != null ? (O) kVar.get(O.f22386b) : null) != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    @kotlin.c
    public void beginTransaction() {
        assertNotMainThread();
        assertNotMainThread();
        InterfaceC4695a writableDatabase = getOpenHelper().getWritableDatabase();
        if (!writableDatabase.G()) {
            C1406k invalidationTracker = getInvalidationTracker();
            invalidationTracker.getClass();
            A0.Q(new Mg.k(invalidationTracker, null, 2));
        }
        if (writableDatabase.a2()) {
            writableDatabase.h0();
        } else {
            writableDatabase.I();
        }
    }

    public abstract void clearAllTables();

    public void close() {
        h4.a aVar = this.closeBarrier;
        synchronized (aVar) {
            if (aVar.f46140c.compareAndSet(false, true)) {
                Unit unit = Unit.INSTANCE;
                while (aVar.f46139b.get() != 0) {
                }
                aVar.f46138a.invoke();
            }
        }
    }

    public r4.f compileStatement(String sql) {
        Intrinsics.d(sql, "sql");
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return getOpenHelper().getWritableDatabase().d1(sql);
    }

    public List<AbstractC3920a> createAutoMigrations(Map<InterfaceC0848d, Object> autoMigrationSpecs) {
        Intrinsics.d(autoMigrationSpecs, "autoMigrationSpecs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.collections.z.l(autoMigrationSpecs.size()));
        Iterator<T> it = autoMigrationSpecs.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(A2.k.A((InterfaceC0848d) entry.getKey()), entry.getValue());
        }
        return getAutoMigrations(linkedHashMap);
    }

    public final C1420z createConnectionManager$room_runtime(C1396a configuration) {
        L l10;
        Intrinsics.d(configuration, "configuration");
        try {
            M createOpenDelegate = createOpenDelegate();
            Intrinsics.b(createOpenDelegate, "null cannot be cast to non-null type androidx.room.RoomOpenDelegate");
            l10 = (L) createOpenDelegate;
        } catch (NotImplementedError unused) {
            l10 = null;
        }
        return l10 == null ? new C1420z(configuration, new C5.i(4, this), new D.J(this)) : new C1420z(configuration, l10, new E(2, 1, I.class, this, "compatTransactionCoroutineExecute", "compatTransactionCoroutineExecute(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"));
    }

    public abstract C1406k createInvalidationTracker();

    public M createOpenDelegate() {
        throw new NotImplementedError(null, 1, null);
    }

    @kotlin.c
    public InterfaceC4697c createOpenHelper(C1396a config) {
        Intrinsics.d(config, "config");
        throw new NotImplementedError(null, 1, null);
    }

    @kotlin.c
    public void endTransaction() {
        getOpenHelper().getWritableDatabase().r0();
        if (inTransaction()) {
            return;
        }
        C1406k invalidationTracker = getInvalidationTracker();
        invalidationTracker.f22473c.e(invalidationTracker.f22476f, invalidationTracker.f22477g);
    }

    @kotlin.c
    public List<AbstractC3920a> getAutoMigrations(Map<Class<Object>, Object> autoMigrationSpecs) {
        Intrinsics.d(autoMigrationSpecs, "autoMigrationSpecs");
        return CollectionsKt.emptyList();
    }

    public final h4.a getCloseBarrier$room_runtime() {
        return this.closeBarrier;
    }

    public final dl.G getCoroutineScope() {
        dl.G g8 = this.coroutineScope;
        if (g8 != null) {
            return g8;
        }
        Intrinsics.k("coroutineScope");
        throw null;
    }

    public final InterfaceC4644b getDriver() {
        C1396a c1396a = this.configuration;
        if (c1396a == null) {
            Intrinsics.k("configuration");
            throw null;
        }
        InterfaceC4644b interfaceC4644b = c1396a.f22434t;
        if (interfaceC4644b != null) {
            return interfaceC4644b;
        }
        throw new IllegalStateException("No SQLiteDriver was configured with Room.");
    }

    public C1406k getInvalidationTracker() {
        C1406k c1406k = this.internalTracker;
        if (c1406k != null) {
            return c1406k;
        }
        Intrinsics.k("internalTracker");
        throw null;
    }

    public InterfaceC4697c getOpenHelper() {
        C1420z c1420z = this.connectionManager;
        if (c1420z == null) {
            Intrinsics.k("connectionManager");
            throw null;
        }
        InterfaceC4697c interfaceC4697c = c1420z.f22526g;
        if (interfaceC4697c != null) {
            return interfaceC4697c;
        }
        throw new IllegalStateException("Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room.");
    }

    public final String getPath() {
        C1396a c1396a = this.configuration;
        if (c1396a == null) {
            Intrinsics.k("configuration");
            throw null;
        }
        String str = c1396a.f22418b;
        if (str == null) {
            return null;
        }
        if (c1396a != null) {
            return c1396a.f22417a.getDatabasePath(str).getPath();
        }
        Intrinsics.k("configuration");
        throw null;
    }

    public final Aj.k getQueryContext() {
        dl.G g8 = this.coroutineScope;
        if (g8 != null) {
            return g8.getCoroutineContext();
        }
        Intrinsics.k("coroutineScope");
        throw null;
    }

    public Executor getQueryExecutor() {
        Executor executor = this.internalQueryExecutor;
        if (executor != null) {
            return executor;
        }
        Intrinsics.k("internalQueryExecutor");
        throw null;
    }

    public Set<InterfaceC0848d> getRequiredAutoMigrationSpecClasses() {
        int collectionSizeOrDefault;
        Set<Class<Object>> requiredAutoMigrationSpecs = getRequiredAutoMigrationSpecs();
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(requiredAutoMigrationSpecs, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator<T> it = requiredAutoMigrationSpecs.iterator();
        while (it.hasNext()) {
            arrayList.add(A2.k.D((Class) it.next()));
        }
        return CollectionsKt.K0(arrayList);
    }

    @kotlin.c
    public Set<Class<Object>> getRequiredAutoMigrationSpecs() {
        return kotlin.collections.u.f50854a;
    }

    public Map<InterfaceC0848d, List<InterfaceC0848d>> getRequiredTypeConverterClasses() {
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        Set<Map.Entry<Class<?>, List<Class<?>>>> entrySet = getRequiredTypeConverters().entrySet();
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(entrySet, 10);
        int l10 = kotlin.collections.z.l(collectionSizeOrDefault);
        if (l10 < 16) {
            l10 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(l10);
        Iterator<T> it = entrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Class cls = (Class) entry.getKey();
            List list = (List) entry.getValue();
            InterfaceC0848d D10 = A2.k.D(cls);
            List list2 = list;
            collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
            ArrayList arrayList = new ArrayList(collectionSizeOrDefault2);
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList.add(A2.k.D((Class) it2.next()));
            }
            Pair pair = new Pair(D10, arrayList);
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    public final Map<InterfaceC0848d, List<InterfaceC0848d>> getRequiredTypeConverterClassesMap$room_runtime() {
        return getRequiredTypeConverterClasses();
    }

    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        return kotlin.collections.t.f50853a;
    }

    public final ThreadLocal<Aj.k> getSuspendingTransactionContext() {
        return this.suspendingTransactionContext;
    }

    public final Aj.k getTransactionContext$room_runtime() {
        Aj.k kVar = this.transactionContext;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.k("transactionContext");
        throw null;
    }

    public Executor getTransactionExecutor() {
        Executor executor = this.internalTransactionExecutor;
        if (executor != null) {
            return executor;
        }
        Intrinsics.k("internalTransactionExecutor");
        throw null;
    }

    @kotlin.c
    public <T> T getTypeConverter(Class<T> klass) {
        Intrinsics.d(klass, "klass");
        return (T) this.typeConverters.get(A2.k.D(klass));
    }

    public final boolean getUseTempTrackingTable$room_runtime() {
        return this.useTempTrackingTable;
    }

    public final boolean inCompatibilityMode() {
        C1420z c1420z = this.connectionManager;
        if (c1420z != null) {
            return c1420z.f22526g != null;
        }
        Intrinsics.k("connectionManager");
        throw null;
    }

    public boolean inTransaction() {
        return isOpenInternal$room_runtime() && getOpenHelper().getWritableDatabase().G();
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b8, code lost:
    
        throw new java.lang.IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x006f A[LOOP:0: B:2:0x0038->B:13:0x006f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0077 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x015a A[LOOP:5: B:56:0x012b->B:68:0x015a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0162 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void init(androidx.room.C1396a r18) {
        /*
            Method dump skipped, instructions count: 725
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.H.init(androidx.room.a):void");
    }

    @kotlin.c
    public void internalInitInvalidationTracker(InterfaceC4695a db2) {
        Intrinsics.d(db2, "db");
        internalInitInvalidationTracker(new C4850a(db2));
    }

    public final boolean isMainThread$room_runtime() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public boolean isOpen() {
        C1420z c1420z = this.connectionManager;
        if (c1420z == null) {
            Intrinsics.k("connectionManager");
            throw null;
        }
        InterfaceC4695a interfaceC4695a = c1420z.f22527h;
        if (interfaceC4695a != null) {
            return interfaceC4695a.isOpen();
        }
        return false;
    }

    public final boolean isOpenInternal$room_runtime() {
        C1420z c1420z = this.connectionManager;
        if (c1420z == null) {
            Intrinsics.k("connectionManager");
            throw null;
        }
        InterfaceC4695a interfaceC4695a = c1420z.f22527h;
        if (interfaceC4695a != null) {
            return interfaceC4695a.isOpen();
        }
        return false;
    }

    public final void performClear(boolean z5, String... tableNames) {
        Intrinsics.d(tableNames, "tableNames");
        assertNotMainThread();
        assertNotSuspendingTransaction();
        A0.Q(new G(this, z5, tableNames, (Continuation) null));
    }

    public final Cursor query(InterfaceC4699e query) {
        Intrinsics.d(query, "query");
        return query$default(this, query, null, 2, null);
    }

    public void runInTransaction(Runnable body) {
        Intrinsics.d(body, "body");
        a(new B5.Y(14, body));
    }

    @kotlin.c
    public void setTransactionSuccessful() {
        getOpenHelper().getWritableDatabase().f0();
    }

    public final void setUseTempTrackingTable$room_runtime(boolean z5) {
        this.useTempTrackingTable = z5;
    }

    public final <R> Object useConnection(boolean z5, Function2 function2, Continuation<? super R> continuation) {
        C1420z c1420z = this.connectionManager;
        if (c1420z != null) {
            return c1420z.f22525f.V(z5, function2, continuation);
        }
        Intrinsics.k("connectionManager");
        throw null;
    }

    public final <T> T getTypeConverter(InterfaceC0848d klass) {
        Intrinsics.d(klass, "klass");
        T t9 = (T) this.typeConverters.get(klass);
        Intrinsics.b(t9, "null cannot be cast to non-null type T of androidx.room.RoomDatabase.getTypeConverter");
        return t9;
    }

    public final void internalInitInvalidationTracker(InterfaceC4643a connection) {
        Intrinsics.d(connection, "connection");
        C1406k invalidationTracker = getInvalidationTracker();
        invalidationTracker.getClass();
        d0 d0Var = invalidationTracker.f22473c;
        d0Var.getClass();
        InterfaceC4645c p22 = connection.p2("PRAGMA query_only");
        try {
            p22.l2();
            boolean v12 = p22.v1();
            A0.n(p22, null);
            if (!v12) {
                P4.y.S("PRAGMA temp_store = MEMORY", connection);
                P4.y.S("PRAGMA recursive_triggers = 1", connection);
                P4.y.S("DROP TABLE IF EXISTS room_table_modification_log", connection);
                if (d0Var.f22457d) {
                    P4.y.S("CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)", connection);
                } else {
                    P4.y.S(kotlin.text.p.k1("CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)", "TEMP", ""), connection);
                }
                C1413s c1413s = d0Var.f22461h;
                ReentrantLock reentrantLock = c1413s.f22505a;
                reentrantLock.lock();
                try {
                    c1413s.f22508d = true;
                    Unit unit = Unit.INSTANCE;
                } finally {
                    reentrantLock.unlock();
                }
            }
            synchronized (invalidationTracker.f22480j) {
                try {
                    C1410o c1410o = invalidationTracker.f22479i;
                    if (c1410o != null) {
                        Intent intent = invalidationTracker.f22478h;
                        if (intent == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        c1410o.c(intent);
                        Unit unit2 = Unit.INSTANCE;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } finally {
        }
    }

    public Cursor query(String query, Object[] objArr) {
        Intrinsics.d(query, "query");
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return getOpenHelper().getWritableDatabase().D1(new C2912h0(query, objArr));
    }

    public <V> V runInTransaction(Callable<V> body) {
        Intrinsics.d(body, "body");
        return (V) a(new B5.Y(15, body));
    }

    public Cursor query(InterfaceC4699e query, CancellationSignal cancellationSignal) {
        Intrinsics.d(query, "query");
        assertNotMainThread();
        assertNotSuspendingTransaction();
        if (cancellationSignal != null) {
            return getOpenHelper().getWritableDatabase().e1(query, cancellationSignal);
        }
        return getOpenHelper().getWritableDatabase().D1(query);
    }
}
