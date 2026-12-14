package com.shakebugs.shake.internal;

import android.content.Context;
import android.content.Intent;
import com.shakebugs.shake.internal.shake.recording.ScreenRecordingService;
import com.shakebugs.shake.ui.permissions.RequestPermissionActivity;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class a7 {

    /* renamed from: f, reason: collision with root package name */
    public static final a f40297f = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final Context f40298a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC2803w1 f40299b;

    /* renamed from: c, reason: collision with root package name */
    private final f7 f40300c;

    /* renamed from: d, reason: collision with root package name */
    private final f7 f40301d;

    /* renamed from: e, reason: collision with root package name */
    private z6 f40302e;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public a7(Context context, InterfaceC2803w1 featureFlagProvider, f7 inAppRecordingStorage, f7 autoRecordingStorage) {
        Intrinsics.d(context, "context");
        Intrinsics.d(featureFlagProvider, "featureFlagProvider");
        Intrinsics.d(inAppRecordingStorage, "inAppRecordingStorage");
        Intrinsics.d(autoRecordingStorage, "autoRecordingStorage");
        this.f40298a = context;
        this.f40299b = featureFlagProvider;
        this.f40300c = inAppRecordingStorage;
        this.f40301d = autoRecordingStorage;
    }

    public final void a(e7 permission) {
        Intrinsics.d(permission, "permission");
        if (permission.c()) {
            a(permission, this.f40301d);
        }
    }

    public final void b(e7 permission) {
        Intrinsics.d(permission, "permission");
        if (permission.c()) {
            a(permission, this.f40300c);
        }
    }

    public final void c() {
        if (this.f40299b.b() && this.f40299b.e()) {
            a(0);
        }
    }

    public final void d() {
        if (this.f40299b.e()) {
            a(1);
        }
    }

    public final void a() {
        this.f40300c.a();
    }

    public final boolean b() {
        return oa.a(this.f40298a, ScreenRecordingService.class);
    }

    public final void a(z6 z6Var) {
        this.f40302e = z6Var;
        if (b()) {
            this.f40298a.stopService(new Intent(this.f40298a, (Class<?>) ScreenRecordingService.class));
        } else {
            a((String) null);
        }
    }

    public final void a(String str) {
        z6 z6Var = this.f40302e;
        if (z6Var != null) {
            z6Var.a(str);
        }
        this.f40302e = null;
    }

    private final void a(int i10) {
        if (b()) {
            return;
        }
        try {
            Intent a2 = RequestPermissionActivity.a(this.f40298a, i10);
            a2.setFlags(268435456);
            this.f40298a.startActivity(a2);
        } catch (Exception e10) {
            d4.a("Failed to request screen recording.", e10);
        }
    }

    private final void a(e7 e7Var, f7 f7Var) {
        if (b()) {
            return;
        }
        try {
            Intent intent = new Intent(this.f40298a, (Class<?>) ScreenRecordingService.class);
            intent.putExtra("EXTRA_RESULT_CODE", e7Var.a());
            intent.putExtra("EXTRA_DATA", e7Var.b());
            intent.putExtra("EXTRA_DIRECTORY", f7Var);
            this.f40298a.startForegroundService(intent);
        } catch (Exception e10) {
            d4.a("Failed to start screen recording.", e10);
        }
    }
}
