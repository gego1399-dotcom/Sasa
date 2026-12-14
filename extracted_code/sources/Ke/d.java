package Ke;

import He.C0421b;
import He.j0;
import bl.C1543a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import nl.AbstractC4453d;
import nl.C4452c;

/* loaded from: classes.dex */
public final class d implements r {

    /* renamed from: g, reason: collision with root package name */
    public static final int f9141g;

    /* renamed from: h, reason: collision with root package name */
    public static final Regex f9142h;

    /* renamed from: a, reason: collision with root package name */
    public final j0 f9143a;

    /* renamed from: b, reason: collision with root package name */
    public final ze.d f9144b;

    /* renamed from: c, reason: collision with root package name */
    public final C0421b f9145c;

    /* renamed from: d, reason: collision with root package name */
    public final f f9146d;

    /* renamed from: e, reason: collision with root package name */
    public final q f9147e;

    /* renamed from: f, reason: collision with root package name */
    public final C4452c f9148f;

    static {
        io.sentry.util.g gVar = C1543a.f23213b;
        f9141g = (int) C1543a.h(za.f.A0(24, bl.c.f23224g), bl.c.f23222e);
        f9142h = new Regex("com/google/firebase/sessions//");
    }

    public d(j0 timeProvider, ze.d firebaseInstallationsApi, C0421b appInfo, f configsFetcher, q settingsCache) {
        Intrinsics.d(timeProvider, "timeProvider");
        Intrinsics.d(firebaseInstallationsApi, "firebaseInstallationsApi");
        Intrinsics.d(appInfo, "appInfo");
        Intrinsics.d(configsFetcher, "configsFetcher");
        Intrinsics.d(settingsCache, "settingsCache");
        this.f9143a = timeProvider;
        this.f9144b = firebaseInstallationsApi;
        this.f9145c = appInfo;
        this.f9146d = configsFetcher;
        this.f9147e = settingsCache;
        this.f9148f = AbstractC4453d.a();
    }

    @Override // Ke.r
    public final Boolean a() {
        return this.f9147e.a().f9155a;
    }

    @Override // Ke.r
    public final C1543a b() {
        Integer num = this.f9147e.a().f9157c;
        if (num == null) {
            return null;
        }
        io.sentry.util.g gVar = C1543a.f23213b;
        return new C1543a(za.f.A0(num.intValue(), bl.c.f23222e));
    }

    @Override // Ke.r
    public final Double c() {
        return this.f9147e.a().f9156b;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b0 A[Catch: all -> 0x0052, TRY_LEAVE, TryCatch #0 {all -> 0x0052, blocks: (B:26:0x004e, B:27:0x00a6, B:29:0x00b0, B:32:0x00bd, B:38:0x0147, B:40:0x0086, B:42:0x008e, B:45:0x0094), top: B:7:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bd A[Catch: all -> 0x0052, TRY_ENTER, TryCatch #0 {all -> 0x0052, blocks: (B:26:0x004e, B:27:0x00a6, B:29:0x00b0, B:32:0x00bd, B:38:0x0147, B:40:0x0086, B:42:0x008e, B:45:0x0094), top: B:7:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008e A[Catch: all -> 0x0052, TRY_LEAVE, TryCatch #0 {all -> 0x0052, blocks: (B:26:0x004e, B:27:0x00a6, B:29:0x00b0, B:32:0x00bd, B:38:0x0147, B:40:0x0086, B:42:0x008e, B:45:0x0094), top: B:7:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0094 A[Catch: all -> 0x0052, TRY_ENTER, TryCatch #0 {all -> 0x0052, blocks: (B:26:0x004e, B:27:0x00a6, B:29:0x00b0, B:32:0x00bd, B:38:0x0147, B:40:0x0086, B:42:0x008e, B:45:0x0094), top: B:7:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    @Override // Ke.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(kotlin.coroutines.Continuation r17) {
        /*
            Method dump skipped, instructions count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ke.d.d(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
