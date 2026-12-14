package com.shakebugs.shake.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class m4 extends BroadcastReceiver {

    /* renamed from: d, reason: collision with root package name */
    public static final a f40838d = new a(null);

    /* renamed from: e, reason: collision with root package name */
    private static boolean f40839e = true;

    /* renamed from: f, reason: collision with root package name */
    private static boolean f40840f = true;

    /* renamed from: a, reason: collision with root package name */
    private final e6 f40841a = t7.C();

    /* renamed from: b, reason: collision with root package name */
    private final l6 f40842b = t7.D();

    /* renamed from: c, reason: collision with root package name */
    private final b9 f40843c = t7.V();

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Intrinsics.d(context, "context");
        Intrinsics.d(intent, "intent");
        if (f40839e) {
            f40839e = false;
            f40840f = r4.c(context);
        }
        int b7 = r4.b(context);
        if (isInitialStickyBroadcast()) {
            return;
        }
        if (Intrinsics.areEqual("android.net.conn.CONNECTIVITY_CHANGE", intent.getAction())) {
            if (b7 != 0 && !f40840f) {
                f40840f = true;
                e6 e6Var = this.f40841a;
                if (e6Var != null) {
                    AbstractC2797u1.a(e6Var, null, 1, null);
                }
                l6 l6Var = this.f40842b;
                if (l6Var != null) {
                    l6Var.f();
                }
            } else if (b7 == 0) {
                f40840f = false;
            }
        }
        b9 b9Var = this.f40843c;
        if (b9Var != null) {
            b9Var.e();
        }
    }
}
