package com.shakebugs.shake.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.C1292a;
import androidx.fragment.app.k0;
import androidx.lifecycle.m0;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.shakebugs.shake.R;
import com.shakebugs.shake.ShakeGlobalReportConfiguration;
import com.shakebugs.shake.internal.AbstractC2792t0;
import com.shakebugs.shake.internal.C2733e0;
import com.shakebugs.shake.internal.C2740g;
import com.shakebugs.shake.internal.C2748i;
import com.shakebugs.shake.internal.a7;
import com.shakebugs.shake.internal.d4;
import com.shakebugs.shake.internal.domain.models.Attachment;
import com.shakebugs.shake.internal.domain.models.SystemEvent;
import com.shakebugs.shake.internal.h3;
import com.shakebugs.shake.internal.k4;
import com.shakebugs.shake.internal.k9;
import com.shakebugs.shake.internal.r3;
import com.shakebugs.shake.internal.shake.theme.ShakeThemeLoader;
import com.shakebugs.shake.internal.t4;
import com.shakebugs.shake.internal.t7;
import com.shakebugs.shake.internal.y2;
import com.shakebugs.shake.internal.y4;
import com.shakebugs.shake.internal.z7;
import com.shakebugs.shake.report.ShakeDismissListener;
import com.shakebugs.shake.ui.base.LoggerActivity;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u0019\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0013\u0010\tJ\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\b\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u0004J/\u0010\b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001b2\u0016\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001fH\u0016¢\u0006\u0004\b\b\u0010!J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b\b\u0010$J\u000f\u0010%\u001a\u00020\u0007H\u0016¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010&\u001a\u00020\u0007H\u0016¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u0007H\u0016¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010)\u001a\u00020\u0007H\u0016¢\u0006\u0004\b)\u0010\u0004R\u0018\u0010,\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010.R\u0018\u00102\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u00101¨\u00063"}, d2 = {"Lcom/shakebugs/shake/ui/ShakeActivity;", "Lcom/shakebugs/shake/ui/base/LoggerActivity;", "Lcom/shakebugs/shake/internal/k4;", "<init>", "()V", "Landroid/content/Intent;", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "", "a", "(Landroid/content/Intent;)V", "l", "", "k", "()Ljava/lang/String;", "j", "Landroid/os/Bundle;", "savedInstanceState", SystemEvent.STATE_APP_LAUNCHED, "(Landroid/os/Bundle;)V", "onNewIntent", "m", "b", "ticketId", "(Ljava/lang/String;)V", "d", "h", "c", "", "titleRes", "Ljava/util/ArrayList;", "Lcom/shakebugs/shake/internal/q1;", "Lkotlin/collections/ArrayList;", "items", "(ILjava/util/ArrayList;)V", "Lcom/shakebugs/shake/internal/domain/models/Attachment;", "attachment", "(Lcom/shakebugs/shake/internal/domain/models/Attachment;)V", "g", "i", "f", "e", "onBackPressed", "Lcom/shakebugs/shake/internal/z7;", "Lcom/shakebugs/shake/internal/z7;", "shakeInvocationData", "Landroidx/lifecycle/m0;", "Landroidx/lifecycle/m0;", "newTicketStore", "Lcom/shakebugs/shake/internal/a7;", "Lcom/shakebugs/shake/internal/a7;", "screenRecordingManager", "shake_productionRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class ShakeActivity extends LoggerActivity implements k4 {

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    private z7 shakeInvocationData;

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    private m0 newTicketStore;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    private a7 screenRecordingManager;

    public ShakeActivity() {
        super(R.layout.shake_sdk_activity);
        this.shakeInvocationData = t7.L();
        this.newTicketStore = t7.s();
        this.screenRecordingManager = t7.F();
    }

    private final void a(Intent intent) {
        int intExtra = intent.getIntExtra("shakeScreen", 0);
        if (intExtra == 0) {
            m();
            return;
        }
        if (intExtra == 1) {
            b();
            return;
        }
        if (intExtra != 3) {
            if (intExtra != 99) {
                finish();
                return;
            } else {
                d();
                return;
            }
        }
        String stringExtra = intent.getStringExtra("ticketId");
        if (stringExtra == null) {
            stringExtra = "";
        }
        a(stringExtra);
    }

    private final void j() {
        z7 z7Var = this.shakeInvocationData;
        if (z7Var != null) {
            z7Var.a();
        }
        m0 m0Var = this.newTicketStore;
        if (m0Var != null) {
            m0Var.a();
        }
    }

    private final String k() {
        int H4 = getSupportFragmentManager().H();
        C1292a G5 = H4 > 0 ? getSupportFragmentManager().G(H4 - 1) : null;
        String str = G5 != null ? G5.f21628k : null;
        return str == null ? "" : str;
    }

    private final void l() {
        ShakeThemeLoader P5 = t7.P();
        if (P5 != null) {
            getWindow().addFlags(LinearLayoutManager.INVALID_OFFSET);
            getWindow().setStatusBarColor(P5.getBackgroundColor());
            View findViewById = findViewById(R.id.shake_sdk_root_view);
            if (findViewById != null) {
                findViewById.setBackgroundColor(P5.getBackgroundColor());
            }
        }
    }

    @Override // com.shakebugs.shake.internal.k4
    public void b() {
        d4.a("NewTicket screen displayed");
        if (Intrinsics.areEqual(k(), "y4")) {
            getSupportFragmentManager().R();
        }
        y4 y4Var = new y4();
        k0 supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        C1292a c1292a = new C1292a(supportFragmentManager);
        c1292a.e(R.id.shake_sdk_root_view, y4Var, "y4", 1);
        c1292a.c("y4");
        c1292a.f21625h = 4097;
        c1292a.h();
    }

    @Override // com.shakebugs.shake.internal.k4
    public void c() {
        d4.a("Activity history screen displayed");
        if (Intrinsics.areEqual(k(), "i")) {
            getSupportFragmentManager().R();
        }
        C2748i c2748i = new C2748i();
        k0 supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        C1292a c1292a = new C1292a(supportFragmentManager);
        c1292a.e(R.id.shake_sdk_root_view, c2748i, "i", 1);
        c1292a.c("i");
        c1292a.f21625h = 4097;
        c1292a.h();
    }

    @Override // com.shakebugs.shake.internal.k4
    public void d() {
        d4.a("New chat screen displayed");
        if (Intrinsics.areEqual(k(), "t4")) {
            getSupportFragmentManager().R();
        }
        t4 t4Var = new t4();
        k0 supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        C1292a c1292a = new C1292a(supportFragmentManager);
        c1292a.e(R.id.shake_sdk_root_view, t4Var, "t4", 1);
        c1292a.c("t4");
        c1292a.f21625h = 4097;
        c1292a.h();
    }

    @Override // com.shakebugs.shake.internal.k4
    public void e() {
        onBackPressed();
    }

    @Override // com.shakebugs.shake.internal.k4
    public void f() {
        ShakeDismissListener shakeDismissListener;
        d4.c("Shake closed");
        AbstractC2792t0.h(false);
        j();
        z7 z7Var = this.shakeInvocationData;
        if (z7Var != null) {
            z7Var.a(true);
        }
        ShakeGlobalReportConfiguration e10 = AbstractC2792t0.e();
        if (e10 != null && (shakeDismissListener = e10.getShakeDismissListener()) != null) {
            shakeDismissListener.onShakeDismiss();
        }
        finish();
    }

    @Override // com.shakebugs.shake.internal.k4
    public void g() {
        d4.a("Grab screenshot pressed");
        AbstractC2792t0.h(false);
        AbstractC2792t0.f(true);
        finish();
    }

    @Override // com.shakebugs.shake.internal.k4
    public void h() {
        d4.a("Inspect screen displayed");
        if (Intrinsics.areEqual(k(), "h3")) {
            getSupportFragmentManager().R();
        }
        h3 h3Var = new h3();
        k0 supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        C1292a c1292a = new C1292a(supportFragmentManager);
        c1292a.e(R.id.shake_sdk_root_view, h3Var, "h3", 1);
        c1292a.c("h3");
        c1292a.f21625h = 4097;
        c1292a.h();
    }

    @Override // com.shakebugs.shake.internal.k4
    public void i() {
        a7 a7Var;
        ShakeDismissListener shakeDismissListener;
        d4.c("Shake closed");
        AbstractC2792t0.h(false);
        j();
        z7 z7Var = this.shakeInvocationData;
        if (z7Var != null) {
            z7Var.a(false);
        }
        ShakeGlobalReportConfiguration e10 = AbstractC2792t0.e();
        if (e10 != null && (shakeDismissListener = e10.getShakeDismissListener()) != null) {
            shakeDismissListener.onShakeDismiss();
        }
        if (!isTaskRoot() && (a7Var = this.screenRecordingManager) != null) {
            a7Var.c();
        }
        finish();
    }

    public void m() {
        d4.a("Home screen displayed");
        if (Intrinsics.areEqual(k(), "y2")) {
            getSupportFragmentManager().R();
        }
        y2 y2Var = new y2();
        k0 supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        C1292a c1292a = new C1292a(supportFragmentManager);
        c1292a.e(R.id.shake_sdk_root_view, y2Var, "y2", 1);
        c1292a.c("y2");
        c1292a.f21625h = 4097;
        c1292a.h();
    }

    @Override // e.n, android.app.Activity
    public void onBackPressed() {
        d4.a("Navigated back");
        r3.f41022a.a(this);
        int H4 = getSupportFragmentManager().H();
        C1292a G5 = getSupportFragmentManager().G(H4 - 1);
        Intrinsics.c(G5, "supportFragmentManager.g…tryAt(backStackCount - 1)");
        if (Intrinsics.areEqual(G5.f21628k, "y4")) {
            j();
        }
        if (H4 != 1) {
            super.onBackPressed();
            return;
        }
        if (!Intrinsics.areEqual(G5.f21628k, "y4") && !Intrinsics.areEqual(G5.f21628k, "e0") && !Intrinsics.areEqual(G5.f21628k, "t4")) {
            i();
        } else {
            getSupportFragmentManager().R();
            m();
        }
    }

    @Override // com.shakebugs.shake.ui.base.LoggerActivity, androidx.fragment.app.N, e.n, E1.AbstractActivityC0268h, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        d4.c("Shake opened.");
        if (savedInstanceState == null) {
            Intent intent = getIntent();
            Intrinsics.c(intent, "intent");
            a(intent);
        }
        l();
    }

    @Override // e.n, android.app.Activity
    public void onNewIntent(Intent intent) {
        Intrinsics.d(intent, "intent");
        super.onNewIntent(intent);
        a(intent);
    }

    @Override // com.shakebugs.shake.internal.k4
    public void a(String ticketId) {
        Intrinsics.d(ticketId, "ticketId");
        d4.a("Chat screen displayed");
        if (Intrinsics.areEqual(k(), "e0") || Intrinsics.areEqual(k(), "t4")) {
            getSupportFragmentManager().R();
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable("ticketId", ticketId);
        C2733e0 c2733e0 = new C2733e0();
        c2733e0.setArguments(bundle);
        k0 supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        C1292a c1292a = new C1292a(supportFragmentManager);
        c1292a.e(R.id.shake_sdk_root_view, c2733e0, "e0", 1);
        c1292a.c("e0");
        c1292a.f21625h = 4097;
        c1292a.h();
    }

    @Override // com.shakebugs.shake.internal.k4
    public void a(int titleRes, ArrayList items) {
        Intrinsics.d(items, "items");
        d4.a("Activity history detail screen displayed");
        if (Intrinsics.areEqual(k(), "g")) {
            getSupportFragmentManager().R();
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable("detailFragment", items);
        bundle.putInt("detailFragmentTitle", titleRes);
        C2740g c2740g = new C2740g();
        c2740g.setArguments(bundle);
        k0 supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        C1292a c1292a = new C1292a(supportFragmentManager);
        c1292a.e(R.id.shake_sdk_root_view, c2740g, "g", 1);
        c1292a.c("g");
        c1292a.f21625h = 4097;
        c1292a.h();
    }

    @Override // com.shakebugs.shake.internal.k4
    public void a(Attachment attachment) {
        Intrinsics.d(attachment, "attachment");
        d4.a("TicketMark screen displayed");
        if (Intrinsics.areEqual(k(), "k9")) {
            getSupportFragmentManager().R();
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable("attachmentId", attachment.getId());
        k9 k9Var = new k9();
        k9Var.setArguments(bundle);
        k0 supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        C1292a c1292a = new C1292a(supportFragmentManager);
        c1292a.e(R.id.shake_sdk_root_view, k9Var, "k9", 1);
        c1292a.c("k9");
        c1292a.f21625h = 4097;
        c1292a.h();
    }

    @Override // com.shakebugs.shake.internal.k4
    public void a() {
        d4.a("Record video pressed");
        AbstractC2792t0.h(false);
        AbstractC2792t0.e(true);
        a7 a7Var = this.screenRecordingManager;
        if (a7Var != null) {
            a7Var.a();
        }
        finish();
    }
}
