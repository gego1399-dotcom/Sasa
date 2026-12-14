package com.shakebugs.shake.internal;

import D.C0230c;
import Rj.InterfaceC0848d;
import android.content.Context;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.InterfaceC1349x;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.material.appbar.MaterialToolbar;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.shakebugs.shake.R;
import com.shakebugs.shake.internal.domain.models.ShakeReport;
import com.shakebugs.shake.internal.domain.models.SystemEvent;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import t2.AbstractC4845c;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\nJ'\u0010\t\u001a\u00020\u00042\u0016\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u0011H\u0002¢\u0006\u0004\b\t\u0010\u0013J'\u0010\r\u001a\u00020\u00042\u0016\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u0011H\u0002¢\u0006\u0004\b\r\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010,¨\u0006."}, d2 = {"Lcom/shakebugs/shake/internal/h3;", "Lcom/shakebugs/shake/internal/u;", "<init>", "()V", "", "g", "f", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, "b", "(Z)V", "Lcom/shakebugs/shake/internal/j8;", "shakeUi", "a", "(Lcom/shakebugs/shake/internal/j8;)V", "Ljava/util/ArrayList;", "Lcom/shakebugs/shake/internal/q1;", "Lkotlin/collections/ArrayList;", "items", "(Ljava/util/ArrayList;)V", "Landroid/os/Bundle;", "savedInstanceState", SystemEvent.STATE_APP_LAUNCHED, "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/shakebugs/shake/internal/y9;", "c", "Lcom/shakebugs/shake/internal/y9;", "toolbarListener", "Lcom/shakebugs/shake/internal/g3;", "d", "Lcom/shakebugs/shake/internal/g3;", "uiAdapter", "Lcom/shakebugs/shake/internal/i3;", "e", "Lcom/shakebugs/shake/internal/i3;", "inspectScreenViewModel", "Lcom/shakebugs/shake/internal/z4;", "Lcom/shakebugs/shake/internal/z4;", "newTicketViewModel", "Landroidx/lifecycle/m0;", "Landroidx/lifecycle/m0;", "newTicketStore", "shake_productionRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class h3 extends AbstractC2795u {

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    private y9 toolbarListener;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    private g3 uiAdapter;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    private i3 inspectScreenViewModel;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    private z4 newTicketViewModel;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    private androidx.lifecycle.m0 newTicketStore;

    /* JADX WARN: Multi-variable type inference failed */
    public h3() {
        super(R.layout.shake_sdk_inspect_fragment, null, 2, 0 == true ? 1 : 0);
        this.uiAdapter = new g3();
        this.newTicketStore = t7.s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(Function1 tmp0, Object obj) {
        Intrinsics.d(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(Function1 tmp0, Object obj) {
        Intrinsics.d(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(Function1 tmp0, Object obj) {
        Intrinsics.d(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void f() {
        getContext();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager();
        View view = getView();
        RecyclerView recyclerView = view != null ? (RecyclerView) view.findViewById(R.id.shake_sdk_recycler_ui) : null;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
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

    private final void g() {
        Menu menu;
        MenuItem findItem;
        View view = getView();
        DefaultConstructorMarker defaultConstructorMarker = null;
        FrameLayout frameLayout = view != null ? (FrameLayout) view.findViewById(R.id.shake_sdk_toolbar_root) : null;
        MaterialToolbar materialToolbar = frameLayout != null ? (MaterialToolbar) frameLayout.findViewById(R.id.shake_sdk_toolbar) : null;
        if (materialToolbar != null) {
            Context context = getContext();
            materialToolbar.setNavigationIcon(context != null ? context.getDrawable(R.drawable.shake_sdk_ic_back) : null);
        }
        if (materialToolbar != null) {
            materialToolbar.setNavigationOnClickListener(new Na.Q(12, this));
        }
        if (materialToolbar != null && (menu = materialToolbar.getMenu()) != null && (findItem = menu.findItem(R.id.shake_sdk_action_close)) != null) {
            findItem.setOnMenuItemClickListener(new U.u(2, this));
        }
        TextView textView = frameLayout != null ? (TextView) frameLayout.findViewById(R.id.shake_sdk_toolbar_title) : null;
        if (textView != null) {
            Context context2 = getContext();
            textView.setText(context2 != null ? context2.getString(R.string.shake_sdk_inspect_ticket_title) : null);
        }
        this.toolbarListener = new y9(textView, 0, 2, defaultConstructorMarker);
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
        q8 h6;
        q8 e10;
        q8 f6;
        q8 d7;
        Intrinsics.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        g();
        f();
        androidx.lifecycle.m0 m0Var = this.newTicketStore;
        androidx.lifecycle.l0 l0Var = m0Var != null ? new androidx.lifecycle.l0(m0Var, ta.f41217a.d(new ShakeReport(null, false, null, null, null, null, null, null, null, null, null, null, null, 0, BitmapDescriptorFactory.HUE_RED, 0, BitmapDescriptorFactory.HUE_RED, false, 0L, 0.0d, 0.0d, 0L, 0L, 0, 0, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, -1, 511, null))) : null;
        z4 z4Var = l0Var != null ? (z4) l0Var.b(z4.class) : null;
        this.newTicketViewModel = z4Var;
        if (z4Var == null || (shakeReport = z4Var.l()) == null) {
            shakeReport = new ShakeReport(null, false, null, null, null, null, null, null, null, null, null, null, null, 0, BitmapDescriptorFactory.HUE_RED, 0, BitmapDescriptorFactory.HUE_RED, false, 0L, 0.0d, 0.0d, 0L, 0L, 0, 0, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, -1, 511, null);
        }
        j3 factory = ta.f41217a.b(shakeReport);
        Intrinsics.d(factory, "factory");
        androidx.lifecycle.m0 store = getViewModelStore();
        AbstractC4845c defaultCreationExtras = getDefaultViewModelCreationExtras();
        Intrinsics.d(store, "store");
        Intrinsics.d(defaultCreationExtras, "defaultCreationExtras");
        Em.X x10 = new Em.X(store, factory, defaultCreationExtras);
        InterfaceC0848d D10 = A2.k.D(i3.class);
        String u = D10.u();
        if (u == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        i3 i3Var = (i3) x10.h(D10, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(u));
        this.inspectScreenViewModel = i3Var;
        androidx.lifecycle.J g8 = i3Var.g();
        if (g8 != null) {
            g8.observe(getViewLifecycleOwner(), new I(7, new C0230c(1, this, h3.class, "updateUI", "updateUI(Lcom/shakebugs/shake/internal/ui/base/components/ShakeUi;)V", 0, 23)));
        }
        i3 i3Var2 = this.inspectScreenViewModel;
        if (i3Var2 != null && (d7 = i3Var2.d()) != null) {
            InterfaceC1349x viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.c(viewLifecycleOwner, "viewLifecycleOwner");
            d7.observe(viewLifecycleOwner, new I(8, new C0230c(1, this, h3.class, "navigateToActivityHistory", "navigateToActivityHistory(Z)V", 0, 24)));
        }
        i3 i3Var3 = this.inspectScreenViewModel;
        if (i3Var3 != null && (f6 = i3Var3.f()) != null) {
            InterfaceC1349x viewLifecycleOwner2 = getViewLifecycleOwner();
            Intrinsics.c(viewLifecycleOwner2, "viewLifecycleOwner");
            f6.observe(viewLifecycleOwner2, new I(9, new C0230c(1, this, h3.class, "navigateToMetadata", "navigateToMetadata(Ljava/util/ArrayList;)V", 0, 25)));
        }
        i3 i3Var4 = this.inspectScreenViewModel;
        if (i3Var4 != null && (e10 = i3Var4.e()) != null) {
            InterfaceC1349x viewLifecycleOwner3 = getViewLifecycleOwner();
            Intrinsics.c(viewLifecycleOwner3, "viewLifecycleOwner");
            e10.observe(viewLifecycleOwner3, new I(10, new C0230c(1, this, h3.class, "navigateToCrash", "navigateToCrash(Ljava/util/ArrayList;)V", 0, 26)));
        }
        i3 i3Var5 = this.inspectScreenViewModel;
        if (i3Var5 == null || (h6 = i3Var5.h()) == null) {
            return;
        }
        InterfaceC1349x viewLifecycleOwner4 = getViewLifecycleOwner();
        Intrinsics.c(viewLifecycleOwner4, "viewLifecycleOwner");
        h6.observe(viewLifecycleOwner4, new I(11, new C0230c(1, this, h3.class, "showUnreadBadge", "showUnreadBadge(Z)V", 0, 27)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(Function1 tmp0, Object obj) {
        Intrinsics.d(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(Function1 tmp0, Object obj) {
        Intrinsics.d(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(boolean value) {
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
    public static final void a(h3 this$0, View view) {
        Intrinsics.d(this$0, "this$0");
        this$0.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean a(h3 this$0, MenuItem it) {
        Intrinsics.d(this$0, "this$0");
        Intrinsics.d(it, "it");
        this$0.a();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(j8 shakeUi) {
        this.uiAdapter.submitList(shakeUi.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean value) {
        k4 b7 = b();
        if (b7 != null) {
            b7.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(ArrayList items) {
        k4 b7 = b();
        if (b7 != null) {
            b7.a(R.string.shake_sdk_inspect_ticket_metadata_button, items);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(ArrayList items) {
        k4 b7 = b();
        if (b7 != null) {
            b7.a(R.string.shake_sdk_activity_history_detail_crash, items);
        }
    }
}
