package com.shakebugs.shake.internal;

import android.app.Application;
import androidx.lifecycle.AbstractC1327a;
import com.shakebugs.shake.R;
import com.shakebugs.shake.actions.ShakeHomeAction;
import com.shakebugs.shake.actions.ShakeHomeChatAction;
import com.shakebugs.shake.actions.ShakeHomeSubmitAction;
import com.shakebugs.shake.internal.domain.models.User;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class z2 extends AbstractC1327a {

    /* renamed from: a, reason: collision with root package name */
    private final u5 f41469a;

    /* renamed from: b, reason: collision with root package name */
    private final h9 f41470b;

    /* renamed from: c, reason: collision with root package name */
    private final C2806x1 f41471c;

    /* renamed from: d, reason: collision with root package name */
    private final j5 f41472d;

    /* renamed from: e, reason: collision with root package name */
    private final h5 f41473e;

    /* renamed from: f, reason: collision with root package name */
    private final k5 f41474f;

    /* renamed from: g, reason: collision with root package name */
    private final u8 f41475g;

    /* renamed from: h, reason: collision with root package name */
    private final androidx.lifecycle.J f41476h;

    /* renamed from: i, reason: collision with root package name */
    private final q8 f41477i;

    /* renamed from: j, reason: collision with root package name */
    private final q8 f41478j;

    /* renamed from: k, reason: collision with root package name */
    private final q8 f41479k;

    /* renamed from: l, reason: collision with root package name */
    private final q8 f41480l;
    private List m;
    private List n;

    /* renamed from: o, reason: collision with root package name */
    private User f41481o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(Application application, u5 u5Var, h9 h9Var, C2806x1 c2806x1, j5 j5Var, h5 h5Var, k5 k5Var, u8 u8Var) {
        super(application);
        Intrinsics.d(application, "application");
        this.f41469a = u5Var;
        this.f41470b = h9Var;
        this.f41471c = c2806x1;
        this.f41472d = j5Var;
        this.f41473e = h5Var;
        this.f41474f = k5Var;
        this.f41475g = u8Var;
        this.f41476h = new androidx.lifecycle.J();
        this.f41477i = new q8();
        this.f41478j = new q8();
        this.f41479k = new q8();
        this.f41480l = new q8();
        this.m = new ArrayList();
        this.n = new ArrayList();
        b();
        j();
        i();
        h();
    }

    private final void j() {
        dl.J.x(androidx.lifecycle.g0.e(this), null, null, new R2(this, null, 2), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        this.f41480l.setValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l() {
        dl.J.x(androidx.lifecycle.g0.e(this), null, null, new R2(this, null, 3), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m() {
        dl.J.x(androidx.lifecycle.g0.e(this), null, null, new R2(this, null, 4), 3);
    }

    private final void h() {
        dl.J.x(androidx.lifecycle.g0.e(this), null, null, new R2(this, null, 0), 3);
    }

    private final void i() {
        dl.J.x(androidx.lifecycle.g0.e(this), null, null, new R2(this, null, 1), 3);
    }

    public final q8 c() {
        return this.f41479k;
    }

    public final q8 d() {
        return this.f41477i;
    }

    public final androidx.lifecycle.J e() {
        return this.f41476h;
    }

    public final q8 f() {
        return this.f41480l;
    }

    public final q8 g() {
        return this.f41478j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        j8 j8Var = new j8();
        Integer homeSubtitle = AbstractC2792t0.e().getHomeSubtitle();
        String homeSubtitleValue = AbstractC2792t0.e().getHomeSubtitleValue();
        u5 u5Var = this.f41469a;
        List a2 = u5Var != null ? u5Var.a(this.n) : null;
        h9 h9Var = this.f41470b;
        List a10 = h9Var != null ? h9Var.a(this.m, new O2(1, this, z2.class, "onTicketPressed", "onTicketPressed(Ljava/lang/String;)V", 0, 4)) : null;
        j8Var.a().add(new v2(Integer.valueOf(R.string.shake_sdk_home_title), null, 0, null, 14, null));
        j8Var.a().add(new d9(homeSubtitle, homeSubtitleValue));
        j8Var.a().add(new p5(a(), 0, null, 6, null));
        if (a2 != null) {
            j8Var.a().addAll(a2);
        }
        if (a10 != null) {
            j8Var.a().addAll(a10);
        }
        j8Var.a().add(new f4(R.string.shake_sdk_logo_text, R.drawable.shake_sdk_ic_logo_small, new D.I(0, this, z2.class, "onLogoPressed", "onLogoPressed()V", 0, 11), 0, null, 24, null));
        this.f41476h.setValue(j8Var);
    }

    private final List a() {
        ArrayList arrayList = new ArrayList();
        ArrayList<ShakeHomeAction> homeActions = AbstractC2792t0.e().getHomeActions();
        if (homeActions != null) {
            for (ShakeHomeAction shakeHomeAction : homeActions) {
                if (shakeHomeAction instanceof ShakeHomeSubmitAction) {
                    arrayList.add(new q5(shakeHomeAction.getIconValue(), shakeHomeAction.getIcon(), shakeHomeAction.getTitleValue(), shakeHomeAction.getTitle(), shakeHomeAction.getSubtitleValue(), shakeHomeAction.getSubtitle(), null, new D.I(0, this, z2.class, "onSubmitTicketPressed", "onSubmitTicketPressed()V", 0, 9), 64, null));
                } else if (shakeHomeAction instanceof ShakeHomeChatAction) {
                    User user = this.f41481o;
                    String userId = user != null ? user.getUserId() : null;
                    if (userId != null && userId.length() != 0) {
                        arrayList.add(new q5(shakeHomeAction.getIconValue(), shakeHomeAction.getIcon(), shakeHomeAction.getTitleValue(), shakeHomeAction.getTitle(), shakeHomeAction.getSubtitleValue(), shakeHomeAction.getSubtitle(), null, new D.I(0, this, z2.class, "onStartChatPressed", "onStartChatPressed()V", 0, 10), 64, null));
                    }
                } else {
                    arrayList.add(new q5(shakeHomeAction.getIconValue(), shakeHomeAction.getIcon(), shakeHomeAction.getTitleValue(), shakeHomeAction.getTitle(), shakeHomeAction.getSubtitleValue(), shakeHomeAction.getSubtitle(), null, shakeHomeAction.getHandler(), 64, null));
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        this.f41478j.setValue(str);
    }
}
