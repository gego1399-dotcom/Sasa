package com.shakebugs.shake.internal;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.lifecycle.InterfaceC1349x;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.shakebugs.shake.R;
import com.shakebugs.shake.form.ShakePicker;
import com.shakebugs.shake.internal.domain.models.Attachment;
import com.shakebugs.shake.internal.domain.models.ShakeReport;
import com.shakebugs.shake.internal.domain.models.SystemEvent;
import i.AbstractC3615b;
import java.io.File;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0012\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u0017J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u0012\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001f\u0010\u0017J\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010 \u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010\u0003J\u000f\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010\u0003J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b\u0012\u0010#J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010#J\u0017\u0010%\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b%\u0010#J\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&H\u0002¢\u0006\u0004\b\u0012\u0010)J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b$\u0010\u0017J\u0017\u0010%\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b%\u0010\u0017J\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b \u0010\u0017J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0012\u0010\u0017J\u0017\u0010+\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u0014H\u0002¢\u0006\u0004\b+\u0010\u0017R\u0018\u0010.\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u00100R\u0016\u00104\u001a\u0004\u0018\u0001028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u00103R\u0016\u00107\u001a\u0004\u0018\u0001058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00106R\u0014\u0010:\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u00109R\"\u0010>\u001a\u0010\u0012\f\u0012\n <*\u0004\u0018\u00010&0&0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010=¨\u0006?"}, d2 = {"Lcom/shakebugs/shake/internal/y4;", "Lcom/shakebugs/shake/internal/u;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", SystemEvent.STATE_APP_LAUNCHED, "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "k", "i", "j", "Lcom/shakebugs/shake/internal/j8;", "shakeUi", "a", "(Lcom/shakebugs/shake/internal/j8;)V", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, "e", "(Z)V", "Lcom/shakebugs/shake/internal/x5;", ShakePicker.TYPE, "(Lcom/shakebugs/shake/internal/x5;)V", "g", "", "attachmentSize", "(J)V", "f", "h", "Lcom/shakebugs/shake/internal/domain/models/Attachment;", "attachment", "(Lcom/shakebugs/shake/internal/domain/models/Attachment;)V", "c", "b", "", "path", "mimeType", "(Ljava/lang/String;Ljava/lang/String;)V", "enabled", "d", "Lcom/shakebugs/shake/internal/z4;", "Lcom/shakebugs/shake/internal/z4;", "viewModel", "Lcom/shakebugs/shake/internal/y9;", "Lcom/shakebugs/shake/internal/y9;", "toolbarListener", "Landroidx/lifecycle/m0;", "Landroidx/lifecycle/m0;", "newTicketStore", "Lcom/shakebugs/shake/internal/z7;", "Lcom/shakebugs/shake/internal/z7;", "invocationData", "Lcom/shakebugs/shake/internal/x4;", "Lcom/shakebugs/shake/internal/x4;", "uiAdapter", "Li/b;", "kotlin.jvm.PlatformType", "Li/b;", "getContent", "shake_productionRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class y4 extends AbstractC2795u {

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    private z4 viewModel;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    private y9 toolbarListener;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final androidx.lifecycle.m0 newTicketStore;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final z7 invocationData;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final x4 uiAdapter;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final AbstractC3615b getContent;

    /* JADX WARN: Multi-variable type inference failed */
    public y4() {
        super(R.layout.shake_sdk_new_ticket_fragment, null, 2, 0 == true ? 1 : 0);
        this.newTicketStore = t7.s();
        this.invocationData = t7.L();
        this.uiAdapter = new x4();
        AbstractC3615b registerForActivityResult = registerForActivityResult(new j.c(0), new Va.j(17, this));
        Intrinsics.c(registerForActivityResult, "registerForActivityResul…ttachment(it) }\n        }");
        this.getContent = registerForActivityResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(Attachment attachment) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(Function1 tmp0, Object obj) {
        Intrinsics.d(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(Function1 tmp0, Object obj) {
        Intrinsics.d(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(Function1 tmp0, Object obj) {
        Intrinsics.d(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(Function1 tmp0, Object obj) {
        Intrinsics.d(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(Function1 tmp0, Object obj) {
        Intrinsics.d(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(Function1 tmp0, Object obj) {
        Intrinsics.d(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // androidx.fragment.app.I
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        r3 r3Var = r3.f41022a;
        androidx.fragment.app.N requireActivity = requireActivity();
        Intrinsics.c(requireActivity, "requireActivity()");
        r3Var.a(requireActivity);
    }

    @Override // com.shakebugs.shake.internal.AbstractC2795u, androidx.fragment.app.I
    public void onViewCreated(View view, Bundle savedInstanceState) {
        ShakeReport shakeReport;
        androidx.lifecycle.J k10;
        q8 c2;
        q8 q5;
        q8 n;
        q8 p10;
        q8 o3;
        q8 g8;
        q8 f6;
        androidx.lifecycle.J i10;
        q8 h6;
        q8 e10;
        q8 j10;
        q8 d7;
        androidx.lifecycle.J m;
        String d8;
        String b7;
        Intrinsics.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        k();
        i();
        j();
        z7 z7Var = this.invocationData;
        String str = (z7Var == null || (b7 = z7Var.b()) == null) ? "" : b7;
        z7 z7Var2 = this.invocationData;
        String str2 = (z7Var2 == null || (d8 = z7Var2.d()) == null) ? "" : d8;
        z7 z7Var3 = this.invocationData;
        if (z7Var3 == null || (shakeReport = z7Var3.c()) == null) {
            shakeReport = new ShakeReport(null, false, null, null, null, null, null, null, null, null, null, null, null, 0, BitmapDescriptorFactory.HUE_RED, 0, BitmapDescriptorFactory.HUE_RED, false, 0L, 0.0d, 0.0d, 0L, 0L, 0, 0, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, -1, 511, null);
        }
        androidx.lifecycle.m0 m0Var = this.newTicketStore;
        androidx.lifecycle.l0 l0Var = m0Var != null ? new androidx.lifecycle.l0(m0Var, ta.f41217a.d(shakeReport)) : null;
        z4 z4Var = l0Var != null ? (z4) l0Var.b(z4.class) : null;
        this.viewModel = z4Var;
        if (z4Var != null && (m = z4Var.m()) != null) {
            m.observe(getViewLifecycleOwner(), new M2(12, new E0(1, this, y4.class, "updateUi", "updateUi(Lcom/shakebugs/shake/internal/ui/base/components/ShakeUi;)V", 0, 25)));
        }
        z4 z4Var2 = this.viewModel;
        if (z4Var2 != null && (d7 = z4Var2.d()) != null) {
            InterfaceC1349x viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.c(viewLifecycleOwner, "viewLifecycleOwner");
            d7.observe(viewLifecycleOwner, new M2(17, new E0(1, this, y4.class, "showAttachmentsDialog", "showAttachmentsDialog(Z)V", 0, 26)));
        }
        z4 z4Var3 = this.viewModel;
        if (z4Var3 != null && (j10 = z4Var3.j()) != null) {
            InterfaceC1349x viewLifecycleOwner2 = getViewLifecycleOwner();
            Intrinsics.c(viewLifecycleOwner2, "viewLifecycleOwner");
            j10.observe(viewLifecycleOwner2, new M2(4, new E0(1, this, y4.class, "showVideoAttachment", "showVideoAttachment(Lcom/shakebugs/shake/internal/domain/models/Attachment;)V", 0, 27)));
        }
        z4 z4Var4 = this.viewModel;
        if (z4Var4 != null && (e10 = z4Var4.e()) != null) {
            InterfaceC1349x viewLifecycleOwner3 = getViewLifecycleOwner();
            Intrinsics.c(viewLifecycleOwner3, "viewLifecycleOwner");
            e10.observe(viewLifecycleOwner3, new M2(5, new E0(1, this, y4.class, "showImageAttachment", "showImageAttachment(Lcom/shakebugs/shake/internal/domain/models/Attachment;)V", 0, 28)));
        }
        z4 z4Var5 = this.viewModel;
        if (z4Var5 != null && (h6 = z4Var5.h()) != null) {
            InterfaceC1349x viewLifecycleOwner4 = getViewLifecycleOwner();
            Intrinsics.c(viewLifecycleOwner4, "viewLifecycleOwner");
            h6.observe(viewLifecycleOwner4, new M2(6, new E0(1, this, y4.class, "showOtherAttachment", "showOtherAttachment(Lcom/shakebugs/shake/internal/domain/models/Attachment;)V", 0, 29)));
        }
        z4 z4Var6 = this.viewModel;
        if (z4Var6 != null && (i10 = z4Var6.i()) != null) {
            i10.observe(getViewLifecycleOwner(), new M2(7, new O2(1, this, y4.class, "showPickerItemsDialog", "showPickerItemsDialog(Lcom/shakebugs/shake/internal/ui/newticket/components/picker/PickerComponent;)V", 0, 0)));
        }
        z4 z4Var7 = this.viewModel;
        if (z4Var7 != null && (f6 = z4Var7.f()) != null) {
            InterfaceC1349x viewLifecycleOwner5 = getViewLifecycleOwner();
            Intrinsics.c(viewLifecycleOwner5, "viewLifecycleOwner");
            f6.observe(viewLifecycleOwner5, new M2(8, new O2(1, this, y4.class, "navigateInspect", "navigateInspect(Z)V", 0, 1)));
        }
        z4 z4Var8 = this.viewModel;
        if (z4Var8 != null && (g8 = z4Var8.g()) != null) {
            InterfaceC1349x viewLifecycleOwner6 = getViewLifecycleOwner();
            Intrinsics.c(viewLifecycleOwner6, "viewLifecycleOwner");
            g8.observe(viewLifecycleOwner6, new M2(9, new O2(1, this, y4.class, "openShakeWebsite", "openShakeWebsite(Z)V", 0, 2)));
        }
        z4 z4Var9 = this.viewModel;
        if (z4Var9 != null && (o3 = z4Var9.o()) != null) {
            InterfaceC1349x viewLifecycleOwner7 = getViewLifecycleOwner();
            Intrinsics.c(viewLifecycleOwner7, "viewLifecycleOwner");
            o3.observe(viewLifecycleOwner7, new M2(10, new O2(1, this, y4.class, "showFileSizeLimitDialog", "showFileSizeLimitDialog(J)V", 0, 3)));
        }
        z4 z4Var10 = this.viewModel;
        if (z4Var10 != null && (p10 = z4Var10.p()) != null) {
            InterfaceC1349x viewLifecycleOwner8 = getViewLifecycleOwner();
            Intrinsics.c(viewLifecycleOwner8, "viewLifecycleOwner");
            p10.observe(viewLifecycleOwner8, new M2(11, new E0(1, this, y4.class, "showFilesNumLimitDialog", "showFilesNumLimitDialog(Z)V", 0, 20)));
        }
        z4 z4Var11 = this.viewModel;
        if (z4Var11 != null && (n = z4Var11.n()) != null) {
            InterfaceC1349x viewLifecycleOwner9 = getViewLifecycleOwner();
            Intrinsics.c(viewLifecycleOwner9, "viewLifecycleOwner");
            n.observe(viewLifecycleOwner9, new M2(13, new E0(1, this, y4.class, "showDrawingInfoDialog", "showDrawingInfoDialog(Z)V", 0, 21)));
        }
        z4 z4Var12 = this.viewModel;
        if (z4Var12 != null && (q5 = z4Var12.q()) != null) {
            InterfaceC1349x viewLifecycleOwner10 = getViewLifecycleOwner();
            Intrinsics.c(viewLifecycleOwner10, "viewLifecycleOwner");
            q5.observe(viewLifecycleOwner10, new M2(14, new E0(1, this, y4.class, "showUnreadBadge", "showUnreadBadge(Z)V", 0, 22)));
        }
        z4 z4Var13 = this.viewModel;
        if (z4Var13 != null && (c2 = z4Var13.c()) != null) {
            InterfaceC1349x viewLifecycleOwner11 = getViewLifecycleOwner();
            Intrinsics.c(viewLifecycleOwner11, "viewLifecycleOwner");
            c2.observe(viewLifecycleOwner11, new M2(15, new E0(1, this, y4.class, "finishReport", "finishReport(Z)V", 0, 23)));
        }
        z4 z4Var14 = this.viewModel;
        if (z4Var14 != null && (k10 = z4Var14.k()) != null) {
            k10.observe(getViewLifecycleOwner(), new M2(16, new E0(1, this, y4.class, "setSendButtonEnabled", "setSendButtonEnabled(Z)V", 0, 24)));
        }
        z4 z4Var15 = this.viewModel;
        if (z4Var15 != null) {
            z4Var15.a(str);
        }
        z4 z4Var16 = this.viewModel;
        if (z4Var16 != null) {
            z4Var16.b(str2);
        }
        z4 z4Var17 = this.viewModel;
        if (z4Var17 != null) {
            z4Var17.w();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(Function1 tmp0, Object obj) {
        Intrinsics.d(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(Function1 tmp0, Object obj) {
        Intrinsics.d(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(Function1 tmp0, Object obj) {
        Intrinsics.d(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(Function1 tmp0, Object obj) {
        Intrinsics.d(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void i() {
        View view = getView();
        RecyclerView recyclerView = view != null ? (RecyclerView) view.findViewById(R.id.shake_sdk_recycler_ui) : null;
        if (recyclerView != null) {
            getContext();
            recyclerView.setLayoutManager(new LinearLayoutManager());
        }
        if (recyclerView != null) {
            recyclerView.setAdapter(this.uiAdapter);
        }
        y9 y9Var = this.toolbarListener;
        if (y9Var == null || recyclerView == null) {
            return;
        }
        recyclerView.h(y9Var);
    }

    private final void j() {
        View view = getView();
        AppCompatButton appCompatButton = view != null ? (AppCompatButton) view.findViewById(R.id.shake_sdk_submit_button) : null;
        if (appCompatButton != null) {
            appCompatButton.setOnClickListener(new N2(this, 0));
        }
        View view2 = getView();
        AppCompatButton appCompatButton2 = view2 != null ? (AppCompatButton) view2.findViewById(R.id.shake_sdk_background_submit_button) : null;
        Context context = getContext();
        int color = context != null ? context.getColor(R.color.shake_sdk_primary_color) : 0;
        if (appCompatButton2 != null) {
            appCompatButton2.setBackgroundColor(color);
        }
    }

    private final void k() {
        Menu menu;
        MenuItem findItem;
        Context context = getContext();
        DefaultConstructorMarker defaultConstructorMarker = null;
        Drawable drawable = context != null ? context.getDrawable(R.drawable.shake_sdk_ic_back) : null;
        View view = getView();
        FrameLayout frameLayout = view != null ? (FrameLayout) view.findViewById(R.id.shake_sdk_toolbar_root) : null;
        MaterialToolbar materialToolbar = frameLayout != null ? (MaterialToolbar) frameLayout.findViewById(R.id.shake_sdk_toolbar) : null;
        if (materialToolbar != null) {
            materialToolbar.setNavigationIcon(drawable);
        }
        if (materialToolbar != null) {
            materialToolbar.setNavigationOnClickListener(new N2(this, 1));
        }
        if (materialToolbar != null && (menu = materialToolbar.getMenu()) != null && (findItem = menu.findItem(R.id.shake_sdk_action_close)) != null) {
            findItem.setOnMenuItemClickListener(new U.u(5, this));
        }
        TextView textView = frameLayout != null ? (TextView) frameLayout.findViewById(R.id.shake_sdk_toolbar_title) : null;
        if (textView != null) {
            Context context2 = getContext();
            textView.setText(context2 != null ? context2.getString(R.string.shake_sdk_new_ticket_title) : null);
        }
        this.toolbarListener = new y9(textView, 0, 2, defaultConstructorMarker);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(Function1 tmp0, Object obj) {
        Intrinsics.d(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(boolean value) {
        ArrayList arrayList = new ArrayList();
        String string = requireContext().getString(R.string.shake_sdk_dialog_add_attachment_grab_screenshot);
        Intrinsics.c(string, "requireContext().getStri…tachment_grab_screenshot)");
        arrayList.add(new w3(0, string, requireContext().getDrawable(R.drawable.shake_sdk_ic_add_attachment_grab_screenshot)));
        String string2 = requireContext().getString(R.string.shake_sdk_dialog_add_attachment_record_screen);
        Intrinsics.c(string2, "requireContext().getStri…attachment_record_screen)");
        arrayList.add(new w3(1, string2, requireContext().getDrawable(R.drawable.shake_sdk_ic_add_attachment_record_screen)));
        String string3 = requireContext().getString(R.string.shake_sdk_dialog_add_attachment_browse_locations);
        Intrinsics.c(string3, "requireContext().getStri…achment_browse_locations)");
        arrayList.add(new w3(2, string3, requireContext().getDrawable(R.drawable.shake_sdk_ic_add_attachment_browse_locations)));
        u3 u3Var = new u3(Integer.valueOf(R.string.shake_sdk_dialog_add_attachment_title), null, arrayList);
        u3Var.a(new D(14, this));
        u3Var.a(getContext()).c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(boolean value) {
        Context context = getContext();
        String string = context != null ? context.getString(R.string.shake_sdk_dialog_drawing_info_title) : null;
        Context context2 = getContext();
        String string2 = context2 != null ? context2.getString(R.string.shake_sdk_dialog_drawing_info_message) : null;
        Context context3 = getContext();
        new j4(string, string2, context3 != null ? context3.getString(R.string.shake_sdk_dialog_drawing_info_button) : null, null, null, null, false, 120, null).a(getContext()).c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(boolean value) {
        Context context = getContext();
        String string = context != null ? context.getString(R.string.shake_sdk_dialog_attachments_num_limit_title) : null;
        Context context2 = getContext();
        String string2 = context2 != null ? context2.getString(R.string.shake_sdk_dialog_attachments_num_limit_message, "10") : null;
        Context context3 = getContext();
        new j4(string, string2, context3 != null ? context3.getString(R.string.shake_sdk_dialog_attachments_limit_button) : null, null, null, null, false, 120, null).a(getContext()).c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        k4 b7 = b();
        if (b7 != null) {
            b7.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(Function1 tmp0, Object obj) {
        Intrinsics.d(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(boolean enabled) {
        View view = getView();
        MaterialButton materialButton = view != null ? (MaterialButton) view.findViewById(R.id.shake_sdk_submit_button) : null;
        if (materialButton != null) {
            if (enabled) {
                materialButton.setAlpha(1.0f);
                materialButton.setEnabled(true);
            } else {
                materialButton.setAlpha(0.3f);
                materialButton.setEnabled(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h(boolean value) {
        View view = getView();
        FrameLayout frameLayout = view != null ? (FrameLayout) view.findViewById(R.id.shake_sdk_toolbar_root) : null;
        ImageView imageView = frameLayout != null ? (ImageView) frameLayout.findViewById(R.id.shake_sdk_toolbar_badge) : null;
        if (value) {
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(0);
        } else {
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(Function1 tmp0, Object obj) {
        Intrinsics.d(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(Attachment attachment) {
        a(attachment.getEditingFile(), attachment.getMimeType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(y4 this$0, View view) {
        Intrinsics.d(this$0, "this$0");
        this$0.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(boolean value) {
        androidx.fragment.app.N activity = getActivity();
        String string = activity != null ? activity.getString(R.string.shake_sdk_logo_link) : null;
        if (string != null) {
            oa oaVar = oa.f40946a;
            androidx.fragment.app.N requireActivity = requireActivity();
            Intrinsics.c(requireActivity, "requireActivity()");
            oaVar.a(requireActivity, string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(y4 this$0, Uri uri) {
        z4 z4Var;
        Intrinsics.d(this$0, "this$0");
        if (uri == null || (z4Var = this$0.viewModel) == null) {
            return;
        }
        z4Var.a(uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(boolean value) {
        k4 b7 = b();
        if (b7 != null) {
            b7.h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(Function1 tmp0, Object obj) {
        Intrinsics.d(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        this.getContent.a("*/*");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean a(y4 this$0, MenuItem it) {
        Intrinsics.d(this$0, "this$0");
        Intrinsics.d(it, "it");
        this$0.a();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(y4 this$0, View view) {
        Intrinsics.d(this$0, "this$0");
        z4 z4Var = this$0.viewModel;
        if (z4Var != null) {
            z4Var.v();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(j8 shakeUi) {
        this.uiAdapter.submitList(shakeUi.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        k4 b7 = b();
        if (b7 != null) {
            b7.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.shakebugs.shake.internal.x5 r7) {
        /*
            r6 = this;
            java.util.List r0 = r7.d()
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = kotlin.collections.CollectionsKt.C(r0)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L11:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L65
            java.lang.Object r2 = r0.next()
            com.shakebugs.shake.internal.y5 r2 = (com.shakebugs.shake.internal.y5) r2
            java.lang.String r3 = r2.g()
            r4 = 0
            if (r3 != 0) goto L3e
            java.lang.Integer r3 = r2.f()
            if (r3 == 0) goto L39
            int r3 = r3.intValue()
            android.content.Context r5 = r6.getContext()
            if (r5 == 0) goto L39
            java.lang.String r3 = r5.getString(r3)
            goto L3a
        L39:
            r3 = r4
        L3a:
            if (r3 != 0) goto L3e
            java.lang.String r3 = ""
        L3e:
            android.graphics.drawable.Drawable r5 = r2.b()
            if (r5 != 0) goto L57
            java.lang.Integer r5 = r2.a()
            if (r5 == 0) goto L58
            int r4 = r5.intValue()
            android.content.Context r5 = r6.requireContext()
            android.graphics.drawable.Drawable r4 = r5.getDrawable(r4)
            goto L58
        L57:
            r4 = r5
        L58:
            com.shakebugs.shake.internal.w3 r5 = new com.shakebugs.shake.internal.w3
            int r2 = r2.c()
            r5.<init>(r2, r3, r4)
            r1.add(r5)
            goto L11
        L65:
            java.lang.String r0 = r7.h()
            java.lang.Integer r2 = r7.i()
            com.shakebugs.shake.internal.u3 r3 = new com.shakebugs.shake.internal.u3
            r3.<init>(r2, r0, r1)
            A.g r0 = new A.g
            r1 = 22
            r0.<init>(r1, r6, r7)
            r3.a(r0)
            android.content.Context r7 = r6.getContext()
            com.shakebugs.shake.internal.t r7 = r3.a(r7)
            r7.c()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.y4.a(com.shakebugs.shake.internal.x5):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(long attachmentSize) {
        Context context = getContext();
        String string = context != null ? context.getString(R.string.shake_sdk_dialog_attachments_size_limit_title) : null;
        Context context2 = getContext();
        String string2 = context2 != null ? context2.getString(R.string.shake_sdk_dialog_attachments_size_limit_message, "10", String.valueOf(attachmentSize / 1048576)) : null;
        Context context3 = getContext();
        new j4(string, string2, context3 != null ? context3.getString(R.string.shake_sdk_dialog_attachments_limit_button) : null, null, null, null, false, 120, null).a(getContext()).c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Attachment attachment) {
        k4 b7 = b();
        if (b7 != null) {
            b7.a(attachment);
        }
    }

    private final void a(String path, String mimeType) {
        try {
            Context context = getContext();
            if (context != null) {
                Uri a2 = w7.a(context, new File(path));
                Intrinsics.c(a2, "getUriForFile(it, File(path))");
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setDataAndType(a2, mimeType);
                intent.addFlags(1);
                startActivity(intent);
            }
        } catch (Exception e10) {
            d4.a("Failed to open file", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean value) {
        k4 b7 = b();
        if (b7 != null) {
            b7.f();
        }
    }
}
