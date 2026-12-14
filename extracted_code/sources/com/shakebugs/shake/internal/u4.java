package com.shakebugs.shake.internal;

import android.app.Application;
import androidx.lifecycle.AbstractC1327a;
import com.shakebugs.shake.R;
import com.shakebugs.shake.internal.domain.models.ShakeReport;
import com.shakebugs.shake.internal.domain.models.User;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class u4 extends AbstractC1327a {

    /* renamed from: a, reason: collision with root package name */
    private final ShakeReport f41235a;

    /* renamed from: b, reason: collision with root package name */
    private final s8 f41236b;

    /* renamed from: c, reason: collision with root package name */
    private final u2 f41237c;

    /* renamed from: d, reason: collision with root package name */
    private final k5 f41238d;

    /* renamed from: e, reason: collision with root package name */
    private final androidx.lifecycle.J f41239e;

    /* renamed from: f, reason: collision with root package name */
    private final q8 f41240f;

    /* renamed from: g, reason: collision with root package name */
    private final q8 f41241g;

    /* renamed from: h, reason: collision with root package name */
    private final q8 f41242h;

    /* renamed from: i, reason: collision with root package name */
    private String f41243i;

    /* renamed from: j, reason: collision with root package name */
    private User f41244j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4(Application application, ShakeReport shakeReport, s8 s8Var, u2 u2Var, k5 k5Var) {
        super(application);
        Intrinsics.d(application, "application");
        Intrinsics.d(shakeReport, "shakeReport");
        this.f41235a = shakeReport;
        this.f41236b = s8Var;
        this.f41237c = u2Var;
        this.f41238d = k5Var;
        this.f41239e = new androidx.lifecycle.J();
        this.f41240f = new q8();
        this.f41241g = new q8();
        this.f41242h = new q8();
        h();
        g();
        a();
    }

    private final void g() {
        dl.J.x(androidx.lifecycle.g0.e(this), null, null, new Z1(this, null, 0), 3);
    }

    private final void h() {
        dl.J.x(androidx.lifecycle.g0.e(this), null, null, new Z1(this, null, 1), 3);
    }

    public final q8 f() {
        return this.f41240f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        this.f41242h.setValue(Boolean.TRUE);
    }

    public final void a(User user) {
        this.f41244j = user;
    }

    public final q8 c() {
        return this.f41242h;
    }

    public final androidx.lifecycle.J d() {
        return this.f41239e;
    }

    public final q8 e() {
        return this.f41241g;
    }

    private final void a() {
        j8 j8Var = new j8();
        String str = this.f41243i;
        if (str != null) {
            j8Var.a().add(new C2721b0(null, str, null, false, false, Integer.valueOf(R.string.shake_sdk_new_chat_sending), false, null, 0, null, 989, null));
        }
        this.f41239e.setValue(j8Var);
    }

    public final void a(String message) {
        Intrinsics.d(message, "message");
        User user = this.f41244j;
        String userId = user != null ? user.getUserId() : null;
        if (userId == null || userId.length() == 0) {
            b();
        }
        this.f41243i = message;
        a();
        dl.J.x(androidx.lifecycle.g0.e(this), null, null, new A2(this, message, null), 3);
    }
}
