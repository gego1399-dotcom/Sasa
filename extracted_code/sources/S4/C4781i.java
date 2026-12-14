package s4;

import android.database.sqlite.SQLiteStatement;

/* renamed from: s4.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4781i extends C4780h implements r4.f {

    /* renamed from: b, reason: collision with root package name */
    public final SQLiteStatement f54774b;

    public C4781i(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.f54774b = sQLiteStatement;
    }

    @Override // r4.f
    public final void A() {
        this.f54774b.execute();
    }
}
