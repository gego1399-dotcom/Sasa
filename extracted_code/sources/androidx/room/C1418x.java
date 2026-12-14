package androidx.room;

import kotlin.jvm.internal.Intrinsics;
import q4.InterfaceC4643a;

/* renamed from: androidx.room.x, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1418x extends L {
    public C1418x() {
        super(-1, "", "");
    }

    @Override // androidx.room.L
    public final void createAllTables(InterfaceC4643a connection) {
        Intrinsics.d(connection, "connection");
        throw new IllegalStateException("NOP delegate should never be called");
    }

    @Override // androidx.room.L
    public final void dropAllTables(InterfaceC4643a connection) {
        Intrinsics.d(connection, "connection");
        throw new IllegalStateException("NOP delegate should never be called");
    }

    @Override // androidx.room.L
    public final void onCreate(InterfaceC4643a connection) {
        Intrinsics.d(connection, "connection");
        throw new IllegalStateException("NOP delegate should never be called");
    }

    @Override // androidx.room.L
    public final void onOpen(InterfaceC4643a connection) {
        Intrinsics.d(connection, "connection");
        throw new IllegalStateException("NOP delegate should never be called");
    }

    @Override // androidx.room.L
    public final void onPostMigrate(InterfaceC4643a connection) {
        Intrinsics.d(connection, "connection");
        throw new IllegalStateException("NOP delegate should never be called");
    }

    @Override // androidx.room.L
    public final void onPreMigrate(InterfaceC4643a connection) {
        Intrinsics.d(connection, "connection");
        throw new IllegalStateException("NOP delegate should never be called");
    }

    @Override // androidx.room.L
    public final K onValidateSchema(InterfaceC4643a connection) {
        Intrinsics.d(connection, "connection");
        throw new IllegalStateException("NOP delegate should never be called");
    }
}
