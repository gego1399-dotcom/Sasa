package androidx.room;

import O4.C0640g;
import android.content.Context;
import android.content.Intent;
import java.io.File;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import q4.InterfaceC4644b;
import r4.InterfaceC4696b;

/* renamed from: androidx.room.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1396a {

    /* renamed from: a, reason: collision with root package name */
    public final Context f22417a;

    /* renamed from: b, reason: collision with root package name */
    public final String f22418b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC4696b f22419c;

    /* renamed from: d, reason: collision with root package name */
    public final C0640g f22420d;

    /* renamed from: e, reason: collision with root package name */
    public final List f22421e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f22422f;

    /* renamed from: g, reason: collision with root package name */
    public final D f22423g;

    /* renamed from: h, reason: collision with root package name */
    public final Executor f22424h;

    /* renamed from: i, reason: collision with root package name */
    public final Executor f22425i;

    /* renamed from: j, reason: collision with root package name */
    public final Intent f22426j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f22427k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f22428l;
    public final Set m;
    public final String n;

    /* renamed from: o, reason: collision with root package name */
    public final File f22429o;

    /* renamed from: p, reason: collision with root package name */
    public final Callable f22430p;

    /* renamed from: q, reason: collision with root package name */
    public final List f22431q;

    /* renamed from: r, reason: collision with root package name */
    public final List f22432r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f22433s;

    /* renamed from: t, reason: collision with root package name */
    public final InterfaceC4644b f22434t;
    public final Aj.k u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f22435v;

    public C1396a(Context context, String str, InterfaceC4696b interfaceC4696b, C0640g migrationContainer, List list, boolean z5, D d7, Executor queryExecutor, Executor transactionExecutor, Intent intent, boolean z6, boolean z10, Set set, String str2, File file, Callable callable, List typeConverters, List autoMigrationSpecs, boolean z11, InterfaceC4644b interfaceC4644b, Aj.k kVar) {
        Intrinsics.d(context, "context");
        Intrinsics.d(migrationContainer, "migrationContainer");
        Intrinsics.d(queryExecutor, "queryExecutor");
        Intrinsics.d(transactionExecutor, "transactionExecutor");
        Intrinsics.d(typeConverters, "typeConverters");
        Intrinsics.d(autoMigrationSpecs, "autoMigrationSpecs");
        this.f22417a = context;
        this.f22418b = str;
        this.f22419c = interfaceC4696b;
        this.f22420d = migrationContainer;
        this.f22421e = list;
        this.f22422f = z5;
        this.f22423g = d7;
        this.f22424h = queryExecutor;
        this.f22425i = transactionExecutor;
        this.f22426j = intent;
        this.f22427k = z6;
        this.f22428l = z10;
        this.m = set;
        this.n = str2;
        this.f22429o = file;
        this.f22430p = callable;
        this.f22431q = typeConverters;
        this.f22432r = autoMigrationSpecs;
        this.f22433s = z11;
        this.f22434t = interfaceC4644b;
        this.u = kVar;
        this.f22435v = true;
    }
}
