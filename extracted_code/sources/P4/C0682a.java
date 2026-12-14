package P4;

import kotlin.jvm.internal.Intrinsics;
import r4.InterfaceC4695a;

/* renamed from: P4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0682a extends androidx.room.B {

    /* renamed from: a, reason: collision with root package name */
    public final O4.A f12261a;

    public C0682a(O4.A clock) {
        Intrinsics.d(clock, "clock");
        this.f12261a = clock;
    }

    @Override // androidx.room.B
    public final void a(InterfaceC4695a db2) {
        Intrinsics.d(db2, "db");
        db2.I();
        try {
            StringBuilder sb2 = new StringBuilder("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < ");
            this.f12261a.getClass();
            sb2.append(System.currentTimeMillis() - r.f12320a);
            sb2.append(" AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))");
            db2.L(sb2.toString());
            db2.f0();
        } finally {
            db2.r0();
        }
    }
}
