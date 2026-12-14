package P4;

import android.content.Context;
import android.content.SharedPreferences;
import j4.AbstractC3920a;
import kotlin.jvm.internal.Intrinsics;
import r4.InterfaceC4695a;

/* renamed from: P4.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0687f extends AbstractC3920a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12288a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final Context f12289b;

    public C0687f(Context context, int i10, int i11) {
        super(i10, i11);
        this.f12289b = context;
    }

    @Override // j4.AbstractC3920a
    public final void migrate(InterfaceC4695a db2) {
        switch (this.f12288a) {
            case 0:
                Intrinsics.d(db2, "db");
                if (this.endVersion >= 10) {
                    db2.x1(new Object[]{"reschedule_needed", 1});
                    return;
                } else {
                    this.f12289b.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
                    return;
                }
            default:
                Intrinsics.d(db2, "db");
                db2.L("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
                Context context = this.f12289b;
                SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
                if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
                    long j10 = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
                    long j11 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
                    db2.I();
                    try {
                        db2.x1(new Object[]{"last_cancel_all_time_ms", Long.valueOf(j10)});
                        db2.x1(new Object[]{"reschedule_needed", Long.valueOf(j11)});
                        sharedPreferences.edit().clear().apply();
                        db2.f0();
                    } finally {
                    }
                }
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("androidx.work.util.id", 0);
                if (sharedPreferences2.contains("next_job_scheduler_id") || sharedPreferences2.contains("next_job_scheduler_id")) {
                    int i10 = sharedPreferences2.getInt("next_job_scheduler_id", 0);
                    int i11 = sharedPreferences2.getInt("next_alarm_manager_id", 0);
                    db2.I();
                    try {
                        db2.x1(new Object[]{"next_job_scheduler_id", Integer.valueOf(i10)});
                        db2.x1(new Object[]{"next_alarm_manager_id", Integer.valueOf(i11)});
                        sharedPreferences2.edit().clear().apply();
                        db2.f0();
                        return;
                    } finally {
                    }
                }
                return;
        }
    }

    public C0687f(Context context) {
        super(9, 10);
        this.f12289b = context;
    }
}
