package W4;

import O4.C0638e;
import O4.C0641h;
import O4.EnumC0634a;
import O4.H;
import androidx.room.AbstractC1399d;
import androidx.room.I;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import q4.InterfaceC4645c;

/* loaded from: classes.dex */
public final class b extends AbstractC1399d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17544a;

    public /* synthetic */ b(int i10) {
        this.f17544a = i10;
    }

    @Override // androidx.room.AbstractC1399d
    public final void bind(InterfaceC4645c statement, Object obj) {
        int i10;
        int i11 = 1;
        switch (this.f17544a) {
            case 0:
                a aVar = (a) obj;
                Intrinsics.d(statement, "statement");
                statement.Z(1, aVar.f17542a);
                statement.Z(2, aVar.f17543b);
                return;
            case 1:
                d dVar = (d) obj;
                Intrinsics.d(statement, "statement");
                statement.Z(1, dVar.f17547a);
                statement.r(2, dVar.f17548b.longValue());
                return;
            case 2:
                Intrinsics.d(statement, "statement");
                statement.Z(1, ((g) obj).f17565a);
                statement.r(2, r8.f17566b);
                statement.r(3, r8.f17567c);
                return;
            case 3:
                j jVar = (j) obj;
                Intrinsics.d(statement, "statement");
                statement.Z(1, jVar.f17572a);
                statement.Z(2, jVar.f17573b);
                return;
            case 4:
                l lVar = (l) obj;
                Intrinsics.d(statement, "statement");
                statement.Z(1, lVar.b());
                C0641h c0641h = C0641h.f11128b;
                statement.s(2, I.Q1(lVar.a()));
                return;
            case 5:
                o oVar = (o) obj;
                Intrinsics.d(statement, "statement");
                statement.Z(1, oVar.f17583a);
                statement.r(2, I.M1(oVar.f17584b));
                statement.Z(3, oVar.f17585c);
                statement.Z(4, oVar.f17586d);
                C0641h c0641h2 = C0641h.f11128b;
                statement.s(5, I.Q1(oVar.f17587e));
                statement.s(6, I.Q1(oVar.f17588f));
                statement.r(7, oVar.f17589g);
                statement.r(8, oVar.f17590h);
                statement.r(9, oVar.f17591i);
                statement.r(10, oVar.f17593k);
                EnumC0634a backoffPolicy = oVar.f17594l;
                Intrinsics.d(backoffPolicy, "backoffPolicy");
                int ordinal = backoffPolicy.ordinal();
                if (ordinal == 0) {
                    i10 = 0;
                } else {
                    if (ordinal != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i10 = 1;
                }
                statement.r(11, i10);
                statement.r(12, oVar.m);
                statement.r(13, oVar.n);
                statement.r(14, oVar.f17595o);
                statement.r(15, oVar.f17596p);
                statement.r(16, oVar.f17597q ? 1L : 0L);
                H policy = oVar.f17598r;
                Intrinsics.d(policy, "policy");
                int ordinal2 = policy.ordinal();
                if (ordinal2 == 0) {
                    i11 = 0;
                } else if (ordinal2 != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                statement.r(17, i11);
                statement.r(18, oVar.f17599s);
                statement.r(19, oVar.f17600t);
                statement.r(20, oVar.u);
                statement.r(21, oVar.f17601v);
                statement.r(22, oVar.f17602w);
                String str = oVar.f17603x;
                if (str == null) {
                    statement.t(23);
                } else {
                    statement.Z(23, str);
                }
                Boolean bool = oVar.f17604y;
                if ((bool != null ? Integer.valueOf(bool.booleanValue() ? 1 : 0) : null) == null) {
                    statement.t(24);
                } else {
                    statement.r(24, r0.intValue());
                }
                C0638e c0638e = oVar.f17592j;
                statement.r(25, I.r1(c0638e.f11116a));
                statement.s(26, I.d1(c0638e.f11117b));
                statement.r(27, c0638e.f11118c ? 1L : 0L);
                statement.r(28, c0638e.f11119d ? 1L : 0L);
                statement.r(29, c0638e.f11120e ? 1L : 0L);
                statement.r(30, c0638e.f11121f ? 1L : 0L);
                statement.r(31, c0638e.f11122g);
                statement.r(32, c0638e.f11123h);
                statement.s(33, I.H1(c0638e.f11124i));
                return;
            default:
                v vVar = (v) obj;
                Intrinsics.d(statement, "statement");
                statement.Z(1, vVar.f17617a);
                statement.Z(2, vVar.f17618b);
                return;
        }
    }

    @Override // androidx.room.AbstractC1399d
    public final String createQuery() {
        switch (this.f17544a) {
            case 0:
                return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
            case 1:
                return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
            case 2:
                return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
            case 3:
                return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
            case 4:
                return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
            case 5:
                return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`trace_tag`,`backoff_on_system_interruptions`,`required_network_type`,`required_network_request`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            default:
                return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }
    }
}
