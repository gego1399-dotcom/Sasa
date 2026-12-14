package P4;

import androidx.work.impl.WorkDatabase_Impl;
import io.sentry.protocol.User;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import l4.C4138g;
import l4.C4139h;
import l4.C4140i;
import l4.C4141j;
import q4.InterfaceC4643a;

/* loaded from: classes.dex */
public final class v extends androidx.room.L {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WorkDatabase_Impl f12327a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(WorkDatabase_Impl workDatabase_Impl) {
        super(24, "08b926448d86528e697981ddd30459f7", "149fd8ad55885d3fe3549a37a0163243");
        this.f12327a = workDatabase_Impl;
    }

    @Override // androidx.room.L
    public final void createAllTables(InterfaceC4643a connection) {
        Intrinsics.d(connection, "connection");
        y.S("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )", connection);
        y.S("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)", connection);
        y.S("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)", connection);
        y.S("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `trace_tag` TEXT, `backoff_on_system_interruptions` INTEGER, `required_network_type` INTEGER NOT NULL, `required_network_request` BLOB NOT NULL DEFAULT x'', `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))", connection);
        y.S("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)", connection);
        y.S("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)", connection);
        y.S("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )", connection);
        y.S("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)", connection);
        y.S("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )", connection);
        y.S("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )", connection);
        y.S("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)", connection);
        y.S("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )", connection);
        y.S("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))", connection);
        y.S("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)", connection);
        y.S("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '08b926448d86528e697981ddd30459f7')", connection);
    }

    @Override // androidx.room.L
    public final void dropAllTables(InterfaceC4643a connection) {
        Intrinsics.d(connection, "connection");
        y.S("DROP TABLE IF EXISTS `Dependency`", connection);
        y.S("DROP TABLE IF EXISTS `WorkSpec`", connection);
        y.S("DROP TABLE IF EXISTS `WorkTag`", connection);
        y.S("DROP TABLE IF EXISTS `SystemIdInfo`", connection);
        y.S("DROP TABLE IF EXISTS `WorkName`", connection);
        y.S("DROP TABLE IF EXISTS `WorkProgress`", connection);
        y.S("DROP TABLE IF EXISTS `Preference`", connection);
    }

    @Override // androidx.room.L
    public final void onCreate(InterfaceC4643a connection) {
        Intrinsics.d(connection, "connection");
    }

    @Override // androidx.room.L
    public final void onOpen(InterfaceC4643a connection) {
        Intrinsics.d(connection, "connection");
        y.S("PRAGMA foreign_keys = ON", connection);
        this.f12327a.internalInitInvalidationTracker(connection);
    }

    @Override // androidx.room.L
    public final void onPostMigrate(InterfaceC4643a connection) {
        Intrinsics.d(connection, "connection");
    }

    @Override // androidx.room.L
    public final void onPreMigrate(InterfaceC4643a connection) {
        Intrinsics.d(connection, "connection");
        Qb.a.j(connection);
    }

    @Override // androidx.room.L
    public final androidx.room.K onValidateSchema(InterfaceC4643a connection) {
        Intrinsics.d(connection, "connection");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("work_spec_id", new C4138g(1, 1, "work_spec_id", "TEXT", null, true));
        linkedHashMap.put("prerequisite_id", new C4138g(2, 1, "prerequisite_id", "TEXT", null, true));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new C4139h("WorkSpec", "CASCADE", kotlin.collections.o.h("work_spec_id"), "CASCADE", kotlin.collections.o.h(User.JsonKeys.ID)));
        linkedHashSet.add(new C4139h("WorkSpec", "CASCADE", kotlin.collections.o.h("prerequisite_id"), "CASCADE", kotlin.collections.o.h(User.JsonKeys.ID)));
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        linkedHashSet2.add(new C4140i("index_Dependency_work_spec_id", false, kotlin.collections.o.h("work_spec_id"), kotlin.collections.o.h("ASC")));
        linkedHashSet2.add(new C4140i("index_Dependency_prerequisite_id", false, kotlin.collections.o.h("prerequisite_id"), kotlin.collections.o.h("ASC")));
        C4141j c4141j = new C4141j("Dependency", linkedHashMap, linkedHashSet, linkedHashSet2);
        C4141j F5 = Zl.b.F("Dependency", connection);
        if (!c4141j.equals(F5)) {
            return new androidx.room.K(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + c4141j + "\n Found:\n" + F5);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put(User.JsonKeys.ID, new C4138g(1, 1, User.JsonKeys.ID, "TEXT", null, true));
        linkedHashMap2.put("state", new C4138g(0, 1, "state", "INTEGER", null, true));
        linkedHashMap2.put("worker_class_name", new C4138g(0, 1, "worker_class_name", "TEXT", null, true));
        linkedHashMap2.put("input_merger_class_name", new C4138g(0, 1, "input_merger_class_name", "TEXT", null, true));
        linkedHashMap2.put("input", new C4138g(0, 1, "input", "BLOB", null, true));
        linkedHashMap2.put("output", new C4138g(0, 1, "output", "BLOB", null, true));
        linkedHashMap2.put("initial_delay", new C4138g(0, 1, "initial_delay", "INTEGER", null, true));
        linkedHashMap2.put("interval_duration", new C4138g(0, 1, "interval_duration", "INTEGER", null, true));
        linkedHashMap2.put("flex_duration", new C4138g(0, 1, "flex_duration", "INTEGER", null, true));
        linkedHashMap2.put("run_attempt_count", new C4138g(0, 1, "run_attempt_count", "INTEGER", null, true));
        linkedHashMap2.put("backoff_policy", new C4138g(0, 1, "backoff_policy", "INTEGER", null, true));
        linkedHashMap2.put("backoff_delay_duration", new C4138g(0, 1, "backoff_delay_duration", "INTEGER", null, true));
        linkedHashMap2.put("last_enqueue_time", new C4138g(0, 1, "last_enqueue_time", "INTEGER", "-1", true));
        linkedHashMap2.put("minimum_retention_duration", new C4138g(0, 1, "minimum_retention_duration", "INTEGER", null, true));
        linkedHashMap2.put("schedule_requested_at", new C4138g(0, 1, "schedule_requested_at", "INTEGER", null, true));
        linkedHashMap2.put("run_in_foreground", new C4138g(0, 1, "run_in_foreground", "INTEGER", null, true));
        linkedHashMap2.put("out_of_quota_policy", new C4138g(0, 1, "out_of_quota_policy", "INTEGER", null, true));
        linkedHashMap2.put("period_count", new C4138g(0, 1, "period_count", "INTEGER", "0", true));
        linkedHashMap2.put("generation", new C4138g(0, 1, "generation", "INTEGER", "0", true));
        linkedHashMap2.put("next_schedule_time_override", new C4138g(0, 1, "next_schedule_time_override", "INTEGER", "9223372036854775807", true));
        linkedHashMap2.put("next_schedule_time_override_generation", new C4138g(0, 1, "next_schedule_time_override_generation", "INTEGER", "0", true));
        linkedHashMap2.put("stop_reason", new C4138g(0, 1, "stop_reason", "INTEGER", "-256", true));
        linkedHashMap2.put("trace_tag", new C4138g(0, 1, "trace_tag", "TEXT", null, false));
        linkedHashMap2.put("backoff_on_system_interruptions", new C4138g(0, 1, "backoff_on_system_interruptions", "INTEGER", null, false));
        linkedHashMap2.put("required_network_type", new C4138g(0, 1, "required_network_type", "INTEGER", null, true));
        linkedHashMap2.put("required_network_request", new C4138g(0, 1, "required_network_request", "BLOB", "x''", true));
        linkedHashMap2.put("requires_charging", new C4138g(0, 1, "requires_charging", "INTEGER", null, true));
        linkedHashMap2.put("requires_device_idle", new C4138g(0, 1, "requires_device_idle", "INTEGER", null, true));
        linkedHashMap2.put("requires_battery_not_low", new C4138g(0, 1, "requires_battery_not_low", "INTEGER", null, true));
        linkedHashMap2.put("requires_storage_not_low", new C4138g(0, 1, "requires_storage_not_low", "INTEGER", null, true));
        linkedHashMap2.put("trigger_content_update_delay", new C4138g(0, 1, "trigger_content_update_delay", "INTEGER", null, true));
        linkedHashMap2.put("trigger_max_content_delay", new C4138g(0, 1, "trigger_max_content_delay", "INTEGER", null, true));
        linkedHashMap2.put("content_uri_triggers", new C4138g(0, 1, "content_uri_triggers", "BLOB", null, true));
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        LinkedHashSet linkedHashSet4 = new LinkedHashSet();
        linkedHashSet4.add(new C4140i("index_WorkSpec_schedule_requested_at", false, kotlin.collections.o.h("schedule_requested_at"), kotlin.collections.o.h("ASC")));
        linkedHashSet4.add(new C4140i("index_WorkSpec_last_enqueue_time", false, kotlin.collections.o.h("last_enqueue_time"), kotlin.collections.o.h("ASC")));
        C4141j c4141j2 = new C4141j("WorkSpec", linkedHashMap2, linkedHashSet3, linkedHashSet4);
        C4141j F8 = Zl.b.F("WorkSpec", connection);
        if (!c4141j2.equals(F8)) {
            return new androidx.room.K(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + c4141j2 + "\n Found:\n" + F8);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("tag", new C4138g(1, 1, "tag", "TEXT", null, true));
        linkedHashMap3.put("work_spec_id", new C4138g(2, 1, "work_spec_id", "TEXT", null, true));
        LinkedHashSet linkedHashSet5 = new LinkedHashSet();
        linkedHashSet5.add(new C4139h("WorkSpec", "CASCADE", kotlin.collections.o.h("work_spec_id"), "CASCADE", kotlin.collections.o.h(User.JsonKeys.ID)));
        LinkedHashSet linkedHashSet6 = new LinkedHashSet();
        linkedHashSet6.add(new C4140i("index_WorkTag_work_spec_id", false, kotlin.collections.o.h("work_spec_id"), kotlin.collections.o.h("ASC")));
        C4141j c4141j3 = new C4141j("WorkTag", linkedHashMap3, linkedHashSet5, linkedHashSet6);
        C4141j F10 = Zl.b.F("WorkTag", connection);
        if (!c4141j3.equals(F10)) {
            return new androidx.room.K(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + c4141j3 + "\n Found:\n" + F10);
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        linkedHashMap4.put("work_spec_id", new C4138g(1, 1, "work_spec_id", "TEXT", null, true));
        linkedHashMap4.put("generation", new C4138g(2, 1, "generation", "INTEGER", "0", true));
        linkedHashMap4.put("system_id", new C4138g(0, 1, "system_id", "INTEGER", null, true));
        LinkedHashSet linkedHashSet7 = new LinkedHashSet();
        linkedHashSet7.add(new C4139h("WorkSpec", "CASCADE", kotlin.collections.o.h("work_spec_id"), "CASCADE", kotlin.collections.o.h(User.JsonKeys.ID)));
        C4141j c4141j4 = new C4141j("SystemIdInfo", linkedHashMap4, linkedHashSet7, new LinkedHashSet());
        C4141j F11 = Zl.b.F("SystemIdInfo", connection);
        if (!c4141j4.equals(F11)) {
            return new androidx.room.K(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + c4141j4 + "\n Found:\n" + F11);
        }
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        linkedHashMap5.put("name", new C4138g(1, 1, "name", "TEXT", null, true));
        linkedHashMap5.put("work_spec_id", new C4138g(2, 1, "work_spec_id", "TEXT", null, true));
        LinkedHashSet linkedHashSet8 = new LinkedHashSet();
        linkedHashSet8.add(new C4139h("WorkSpec", "CASCADE", kotlin.collections.o.h("work_spec_id"), "CASCADE", kotlin.collections.o.h(User.JsonKeys.ID)));
        LinkedHashSet linkedHashSet9 = new LinkedHashSet();
        linkedHashSet9.add(new C4140i("index_WorkName_work_spec_id", false, kotlin.collections.o.h("work_spec_id"), kotlin.collections.o.h("ASC")));
        C4141j c4141j5 = new C4141j("WorkName", linkedHashMap5, linkedHashSet8, linkedHashSet9);
        C4141j F12 = Zl.b.F("WorkName", connection);
        if (!c4141j5.equals(F12)) {
            return new androidx.room.K(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + c4141j5 + "\n Found:\n" + F12);
        }
        LinkedHashMap linkedHashMap6 = new LinkedHashMap();
        linkedHashMap6.put("work_spec_id", new C4138g(1, 1, "work_spec_id", "TEXT", null, true));
        linkedHashMap6.put("progress", new C4138g(0, 1, "progress", "BLOB", null, true));
        LinkedHashSet linkedHashSet10 = new LinkedHashSet();
        linkedHashSet10.add(new C4139h("WorkSpec", "CASCADE", kotlin.collections.o.h("work_spec_id"), "CASCADE", kotlin.collections.o.h(User.JsonKeys.ID)));
        C4141j c4141j6 = new C4141j("WorkProgress", linkedHashMap6, linkedHashSet10, new LinkedHashSet());
        C4141j F13 = Zl.b.F("WorkProgress", connection);
        if (!c4141j6.equals(F13)) {
            return new androidx.room.K(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + c4141j6 + "\n Found:\n" + F13);
        }
        LinkedHashMap linkedHashMap7 = new LinkedHashMap();
        linkedHashMap7.put("key", new C4138g(1, 1, "key", "TEXT", null, true));
        linkedHashMap7.put("long_value", new C4138g(0, 1, "long_value", "INTEGER", null, false));
        C4141j c4141j7 = new C4141j("Preference", linkedHashMap7, new LinkedHashSet(), new LinkedHashSet());
        C4141j F14 = Zl.b.F("Preference", connection);
        if (c4141j7.equals(F14)) {
            return new androidx.room.K(true, null);
        }
        return new androidx.room.K(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + c4141j7 + "\n Found:\n" + F14);
    }
}
