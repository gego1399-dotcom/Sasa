package androidx.room;

import android.content.Intent;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.room.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1406k {

    /* renamed from: a, reason: collision with root package name */
    public final H f22471a;

    /* renamed from: b, reason: collision with root package name */
    public final String[] f22472b;

    /* renamed from: c, reason: collision with root package name */
    public final d0 f22473c;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f22474d;

    /* renamed from: e, reason: collision with root package name */
    public final ReentrantLock f22475e;

    /* renamed from: f, reason: collision with root package name */
    public final C1404i f22476f;

    /* renamed from: g, reason: collision with root package name */
    public final defpackage.c f22477g;

    /* renamed from: h, reason: collision with root package name */
    public Intent f22478h;

    /* renamed from: i, reason: collision with root package name */
    public C1410o f22479i;

    /* renamed from: j, reason: collision with root package name */
    public final Object f22480j;

    /* JADX WARN: Type inference failed for: r1v4, types: [androidx.room.i] */
    public C1406k(H h6, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, String... strArr) {
        this.f22471a = h6;
        this.f22472b = strArr;
        d0 d0Var = new d0(h6, linkedHashMap, linkedHashMap2, strArr, h6.getUseTempTrackingTable$room_runtime(), new C1405j(1, 0, C1406k.class, this, "notifyInvalidatedObservers", "notifyInvalidatedObservers(Ljava/util/Set;)V"));
        this.f22473c = d0Var;
        this.f22474d = new LinkedHashMap();
        this.f22475e = new ReentrantLock();
        final int i10 = 0;
        this.f22476f = new Function0(this) { // from class: androidx.room.i

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1406k f22470b;

            {
                this.f22470b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        this.f22470b.getClass();
                        return Unit.INSTANCE;
                    default:
                        C1406k c1406k = this.f22470b;
                        return Boolean.valueOf(!c1406k.f22471a.inCompatibilityMode() || c1406k.f22471a.isOpenInternal$room_runtime());
                }
            }
        };
        this.f22477g = new defpackage.c(this);
        Intrinsics.c(Collections.newSetFromMap(new IdentityHashMap()), "newSetFromMap(...)");
        this.f22480j = new Object();
        final int i11 = 1;
        d0Var.f22464k = new Function0(this) { // from class: androidx.room.i

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1406k f22470b;

            {
                this.f22470b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        this.f22470b.getClass();
                        return Unit.INSTANCE;
                    default:
                        C1406k c1406k = this.f22470b;
                        return Boolean.valueOf(!c1406k.f22471a.inCompatibilityMode() || c1406k.f22471a.isOpenInternal$room_runtime());
                }
            }
        };
    }

    public final Object a(Cj.i iVar) {
        Object f6 = this.f22473c.f(iVar);
        return f6 == Bj.h.getCOROUTINE_SUSPENDED() ? f6 : Unit.INSTANCE;
    }
}
