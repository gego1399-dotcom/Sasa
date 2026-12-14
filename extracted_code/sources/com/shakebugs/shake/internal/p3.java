package com.shakebugs.shake.internal;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.shakebugs.shake.Shake;
import com.shakebugs.shake.internal.ViewTreeObserverOnDrawListenerC2790s2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class p3 {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC2803w1 f40957a;

    /* renamed from: b, reason: collision with root package name */
    private final z7 f40958b;

    /* renamed from: c, reason: collision with root package name */
    private final b8 f40959c;

    /* renamed from: d, reason: collision with root package name */
    private C2722b1 f40960d;

    /* renamed from: e, reason: collision with root package name */
    private j4 f40961e;

    /* renamed from: f, reason: collision with root package name */
    private j4 f40962f;

    public static final class a implements ViewTreeObserverOnDrawListenerC2790s2.d {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f40964b;

        public a(Activity activity) {
            this.f40964b = activity;
        }

        @Override // com.shakebugs.shake.internal.ViewTreeObserverOnDrawListenerC2790s2.d
        public void a() {
        }

        @Override // com.shakebugs.shake.internal.ViewTreeObserverOnDrawListenerC2790s2.d
        public void b() {
            if (Shake.getReportConfiguration().isInvokeShakeOnScreenshot()) {
                p3.this.d(this.f40964b);
            }
            if (p3.this.e(this.f40964b)) {
                a6.a((Context) this.f40964b, "is_prompt_shown", true);
                p3.this.a((Context) this.f40964b);
            }
            if (oa.d(this.f40964b)) {
                AbstractC2792t0.h(true);
                p3.this.f40959c.d();
                return;
            }
            C2722b1 a2 = p3.this.a();
            if (a2 != null && a2.d()) {
                AbstractC2792t0.h(false);
                p3.this.f40959c.d();
                return;
            }
            if (oa.c(this.f40964b)) {
                AbstractC2792t0.h(false);
                p3.this.f40959c.d();
                return;
            }
            AbstractC2792t0.h(false);
            if (p3.this.f40958b.e()) {
                p3.this.b((Context) this.f40964b);
                p3.this.f40958b.a(false);
            } else if (AbstractC2792t0.m() || AbstractC2792t0.n()) {
                p3.this.f40959c.c();
            } else {
                p3.this.f40959c.b();
            }
        }
    }

    public p3(InterfaceC2803w1 featureFlagProvider, z7 shakeInvocationData, b8 invokeManager) {
        Intrinsics.d(featureFlagProvider, "featureFlagProvider");
        Intrinsics.d(shakeInvocationData, "shakeInvocationData");
        Intrinsics.d(invokeManager, "invokeManager");
        this.f40957a = featureFlagProvider;
        this.f40958b = shakeInvocationData;
        this.f40959c = invokeManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean e(Activity activity) {
        if (this.f40957a.e() && AbstractC2792t0.g() && !a6.a(activity, "is_prompt_shown")) {
            return Shake.getReportConfiguration().isInvokeShakeOnShakeDeviceEvent() || Shake.getReportConfiguration().isShowFloatingReportButton() || Shake.getReportConfiguration().isInvokeShakeOnScreenshot() || Shake.getReportConfiguration().isInvokeShakeOnRightEdgePan();
        }
        return false;
    }

    public final void c(Activity activity) {
        View findViewById;
        Intrinsics.d(activity, "activity");
        this.f40959c.a(new WeakReference(activity));
        if (this.f40957a.h() && (findViewById = activity.findViewById(R.id.content)) != null) {
            ViewTreeObserverOnDrawListenerC2790s2.a(findViewById, new a(activity));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(Activity activity) {
        if (Build.VERSION.SDK_INT >= 33 || w5.c("android.permission.READ_EXTERNAL_STORAGE") || w5.d("android.permission.READ_EXTERNAL_STORAGE")) {
            return;
        }
        w5.a(activity, "android.permission.READ_EXTERNAL_STORAGE");
    }

    public final void b(Activity activity) {
        if (oa.d(activity)) {
            AbstractC2792t0.h(false);
        }
        this.f40959c.d();
        this.f40959c.a((WeakReference) null);
    }

    public final C2722b1 a() {
        return this.f40960d;
    }

    public final void a(C2722b1 c2722b1) {
        this.f40960d = c2722b1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(p3 this$0) {
        Intrinsics.d(this$0, "this$0");
        j4 j4Var = this$0.f40961e;
        if (j4Var != null) {
            j4Var.d();
        }
        this$0.f40959c.b();
    }

    public final void a(Activity activity) {
        j4 j4Var = this.f40961e;
        if (j4Var != null && j4Var.b() && activity != null && !activity.isFinishing()) {
            j4 j4Var2 = this.f40961e;
            if (j4Var2 != null) {
                j4Var2.a();
            }
            this.f40961e = null;
        }
        j4 j4Var3 = this.f40962f;
        if (j4Var3 == null || !j4Var3.b() || activity == null || activity.isFinishing()) {
            return;
        }
        j4 j4Var4 = this.f40962f;
        if (j4Var4 != null) {
            j4Var4.a();
        }
        this.f40962f = null;
    }

    public final void b(Context context) {
        String string;
        String string2;
        Intrinsics.d(context, "context");
        if (!r4.c(context)) {
            string = context.getResources().getString(com.shakebugs.shake.R.string.shake_sdk_dialog_ticket_saved_title);
            Intrinsics.c(string, "context.resources.getStr…ialog_ticket_saved_title)");
            string2 = context.getResources().getString(com.shakebugs.shake.R.string.shake_sdk_dialog_ticket_saved_message);
            Intrinsics.c(string2, "context.resources.getStr…log_ticket_saved_message)");
        } else {
            string = context.getResources().getString(com.shakebugs.shake.R.string.shake_sdk_dialog_ticket_sent_title);
            Intrinsics.c(string, "context.resources.getStr…dialog_ticket_sent_title)");
            string2 = context.getResources().getString(com.shakebugs.shake.R.string.shake_sdk_dialog_ticket_sent_message);
            Intrinsics.c(string2, "context.resources.getStr…alog_ticket_sent_message)");
        }
        j4 j4Var = new j4(string, string2, null, null, null, null, true, 60, null);
        this.f40961e = j4Var;
        AbstractC2791t a2 = j4Var.a(context);
        if (a2 != null) {
            a2.c();
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Ye.p(8, this), 2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Context context) {
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        if (Shake.getReportConfiguration().isInvokeShakeOnShakeDeviceEvent()) {
            arrayList.add(context.getString(com.shakebugs.shake.R.string.shake_sdk_dialog_intro_shake_invocation));
        }
        if (Shake.getReportConfiguration().isShowFloatingReportButton()) {
            arrayList.add(context.getString(com.shakebugs.shake.R.string.shake_sdk_dialog_intro_button_invocation));
        }
        if (Shake.getReportConfiguration().isInvokeShakeOnScreenshot()) {
            arrayList.add(context.getString(com.shakebugs.shake.R.string.shake_sdk_dialog_intro_screenshot_invocation));
        }
        if (Shake.getReportConfiguration().isInvokeShakeOnRightEdgePan()) {
            arrayList.add(context.getString(com.shakebugs.shake.R.string.shake_sdk_dialog_intro_edge_invocation));
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (i10 > 0 && i10 != arrayList.size() - 1) {
                sb2.append(", ");
            } else if (i10 > 0 && i10 == arrayList.size() - 1) {
                sb2.append(context.getString(com.shakebugs.shake.R.string.shake_sdk_dialog_intro_or));
            }
            sb2.append((String) arrayList.get(i10));
        }
        String string = context.getString(com.shakebugs.shake.R.string.shake_sdk_dialog_intro_title);
        Intrinsics.c(string, "context.getString(R.stri…e_sdk_dialog_intro_title)");
        String string2 = context.getString(com.shakebugs.shake.R.string.shake_sdk_dialog_intro_message, sb2.toString());
        Intrinsics.c(string2, "context.getString(\n     …tion.toString()\n        )");
        String string3 = context.getString(com.shakebugs.shake.R.string.shake_sdk_dialog_intro_button);
        Intrinsics.c(string3, "context.getString(R.stri…_sdk_dialog_intro_button)");
        j4 j4Var = new j4(string, string2, string3, null, null, null, true, 56, null);
        this.f40962f = j4Var;
        AbstractC2791t a2 = j4Var.a(context);
        if (a2 != null) {
            a2.c();
        }
    }
}
