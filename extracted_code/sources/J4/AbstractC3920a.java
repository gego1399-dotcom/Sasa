package j4;

import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;
import q4.InterfaceC4643a;
import r4.InterfaceC4695a;
import t4.C4850a;

/* renamed from: j4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3920a {
    public final int endVersion;
    public final int startVersion;

    public AbstractC3920a(int i10, int i11) {
        this.startVersion = i10;
        this.endVersion = i11;
    }

    public void migrate(InterfaceC4695a db2) {
        Intrinsics.d(db2, "db");
        throw new NotImplementedError("Migration functionality with a SupportSQLiteDatabase (without a provided SQLiteDriver) requires overriding the migrate(SupportSQLiteDatabase) function.");
    }

    public void migrate(InterfaceC4643a connection) {
        Intrinsics.d(connection, "connection");
        if (connection instanceof C4850a) {
            migrate(((C4850a) connection).f55100a);
            return;
        }
        throw new NotImplementedError("Migration functionality with a provided SQLiteDriver requires overriding the migrate(SQLiteConnection) function.");
    }
}
