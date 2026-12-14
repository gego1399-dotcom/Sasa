package androidx.work.impl;

import M5.s;
import P4.C0684c;
import P4.t;
import P4.v;
import W4.c;
import W4.e;
import W4.f;
import W4.h;
import W4.k;
import W4.m;
import W4.u;
import androidx.room.C1406k;
import androidx.room.M;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.w;
import kotlin.jvm.internal.x;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/work/impl/WorkDatabase_Impl;", "Landroidx/work/impl/WorkDatabase;", "<init>", "()V", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {

    /* renamed from: a, reason: collision with root package name */
    public final Lazy f22593a;

    /* renamed from: b, reason: collision with root package name */
    public final Lazy f22594b;

    /* renamed from: c, reason: collision with root package name */
    public final Lazy f22595c;

    /* renamed from: d, reason: collision with root package name */
    public final Lazy f22596d;

    /* renamed from: e, reason: collision with root package name */
    public final Lazy f22597e;

    /* renamed from: f, reason: collision with root package name */
    public final Lazy f22598f;

    /* renamed from: g, reason: collision with root package name */
    public final Lazy f22599g;

    /* renamed from: h, reason: collision with root package name */
    public final Lazy f22600h = LazyKt.lazy(new s(this));

    public WorkDatabase_Impl() {
        final int i10 = 0;
        this.f22593a = LazyKt.lazy(new Function0(this) { // from class: P4.u

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ WorkDatabase_Impl f12326b;

            {
                this.f12326b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        return new W4.u(this.f12326b);
                    case 1:
                        return new W4.c(this.f12326b);
                    case 2:
                        return new W4.w(this.f12326b);
                    case 3:
                        return new W4.h(this.f12326b);
                    case 4:
                        return new W4.k(this.f12326b);
                    case 5:
                        return new W4.m(this.f12326b);
                    default:
                        return new W4.e(this.f12326b);
                }
            }
        });
        final int i11 = 1;
        this.f22594b = LazyKt.lazy(new Function0(this) { // from class: P4.u

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ WorkDatabase_Impl f12326b;

            {
                this.f12326b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        return new W4.u(this.f12326b);
                    case 1:
                        return new W4.c(this.f12326b);
                    case 2:
                        return new W4.w(this.f12326b);
                    case 3:
                        return new W4.h(this.f12326b);
                    case 4:
                        return new W4.k(this.f12326b);
                    case 5:
                        return new W4.m(this.f12326b);
                    default:
                        return new W4.e(this.f12326b);
                }
            }
        });
        final int i12 = 2;
        this.f22595c = LazyKt.lazy(new Function0(this) { // from class: P4.u

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ WorkDatabase_Impl f12326b;

            {
                this.f12326b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i12) {
                    case 0:
                        return new W4.u(this.f12326b);
                    case 1:
                        return new W4.c(this.f12326b);
                    case 2:
                        return new W4.w(this.f12326b);
                    case 3:
                        return new W4.h(this.f12326b);
                    case 4:
                        return new W4.k(this.f12326b);
                    case 5:
                        return new W4.m(this.f12326b);
                    default:
                        return new W4.e(this.f12326b);
                }
            }
        });
        final int i13 = 3;
        this.f22596d = LazyKt.lazy(new Function0(this) { // from class: P4.u

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ WorkDatabase_Impl f12326b;

            {
                this.f12326b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i13) {
                    case 0:
                        return new W4.u(this.f12326b);
                    case 1:
                        return new W4.c(this.f12326b);
                    case 2:
                        return new W4.w(this.f12326b);
                    case 3:
                        return new W4.h(this.f12326b);
                    case 4:
                        return new W4.k(this.f12326b);
                    case 5:
                        return new W4.m(this.f12326b);
                    default:
                        return new W4.e(this.f12326b);
                }
            }
        });
        final int i14 = 4;
        this.f22597e = LazyKt.lazy(new Function0(this) { // from class: P4.u

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ WorkDatabase_Impl f12326b;

            {
                this.f12326b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i14) {
                    case 0:
                        return new W4.u(this.f12326b);
                    case 1:
                        return new W4.c(this.f12326b);
                    case 2:
                        return new W4.w(this.f12326b);
                    case 3:
                        return new W4.h(this.f12326b);
                    case 4:
                        return new W4.k(this.f12326b);
                    case 5:
                        return new W4.m(this.f12326b);
                    default:
                        return new W4.e(this.f12326b);
                }
            }
        });
        final int i15 = 5;
        this.f22598f = LazyKt.lazy(new Function0(this) { // from class: P4.u

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ WorkDatabase_Impl f12326b;

            {
                this.f12326b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i15) {
                    case 0:
                        return new W4.u(this.f12326b);
                    case 1:
                        return new W4.c(this.f12326b);
                    case 2:
                        return new W4.w(this.f12326b);
                    case 3:
                        return new W4.h(this.f12326b);
                    case 4:
                        return new W4.k(this.f12326b);
                    case 5:
                        return new W4.m(this.f12326b);
                    default:
                        return new W4.e(this.f12326b);
                }
            }
        });
        final int i16 = 6;
        this.f22599g = LazyKt.lazy(new Function0(this) { // from class: P4.u

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ WorkDatabase_Impl f12326b;

            {
                this.f12326b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i16) {
                    case 0:
                        return new W4.u(this.f12326b);
                    case 1:
                        return new W4.c(this.f12326b);
                    case 2:
                        return new W4.w(this.f12326b);
                    case 3:
                        return new W4.h(this.f12326b);
                    case 4:
                        return new W4.k(this.f12326b);
                    case 5:
                        return new W4.m(this.f12326b);
                    default:
                        return new W4.e(this.f12326b);
                }
            }
        });
    }

    @Override // androidx.work.impl.WorkDatabase
    public final c b() {
        return (c) this.f22594b.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    public final e c() {
        return (e) this.f22599g.getValue();
    }

    @Override // androidx.room.H
    public final void clearAllTables() {
        performClear(true, "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // androidx.room.H
    public final List createAutoMigrations(Map autoMigrationSpecs) {
        Intrinsics.d(autoMigrationSpecs, "autoMigrationSpecs");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C0684c(13, 14, 10));
        arrayList.add(new t(0));
        arrayList.add(new C0684c(16, 17, 11));
        arrayList.add(new C0684c(17, 18, 12));
        arrayList.add(new C0684c(18, 19, 13));
        arrayList.add(new t(1));
        arrayList.add(new C0684c(20, 21, 14));
        arrayList.add(new C0684c(22, 23, 15));
        arrayList.add(new C0684c(23, 24, 16));
        return arrayList;
    }

    @Override // androidx.room.H
    public final C1406k createInvalidationTracker() {
        return new C1406k(this, new LinkedHashMap(), new LinkedHashMap(), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // androidx.room.H
    public final M createOpenDelegate() {
        return new v(this);
    }

    @Override // androidx.work.impl.WorkDatabase
    public final h d() {
        return (h) this.f22596d.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    public final k e() {
        return (k) this.f22597e.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    public final m f() {
        return (m) this.f22598f.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    public final u g() {
        return (u) this.f22593a.getValue();
    }

    @Override // androidx.room.H
    public final Set getRequiredAutoMigrationSpecClasses() {
        return new LinkedHashSet();
    }

    @Override // androidx.room.H
    public final Map getRequiredTypeConverterClasses() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        x xVar = w.f50902a;
        linkedHashMap.put(xVar.b(u.class), CollectionsKt.emptyList());
        linkedHashMap.put(xVar.b(c.class), CollectionsKt.emptyList());
        linkedHashMap.put(xVar.b(W4.w.class), CollectionsKt.emptyList());
        linkedHashMap.put(xVar.b(h.class), CollectionsKt.emptyList());
        linkedHashMap.put(xVar.b(k.class), CollectionsKt.emptyList());
        linkedHashMap.put(xVar.b(m.class), CollectionsKt.emptyList());
        linkedHashMap.put(xVar.b(e.class), CollectionsKt.emptyList());
        linkedHashMap.put(xVar.b(f.class), CollectionsKt.emptyList());
        return linkedHashMap;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final W4.w h() {
        return (W4.w) this.f22595c.getValue();
    }
}
