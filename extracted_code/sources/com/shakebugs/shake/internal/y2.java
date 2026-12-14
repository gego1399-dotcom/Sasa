package com.shakebugs.shake.internal;

import Rj.InterfaceC0848d;
import android.content.Context;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.InterfaceC1349x;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.material.appbar.MaterialToolbar;
import com.shakebugs.shake.R;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import t2.AbstractC4845c;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00042\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\r\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002J\u001a\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0014R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lcom/shakebugs/shake/internal/y2;", "Lcom/shakebugs/shake/internal/u;", "", "g", "f", "Lcom/shakebugs/shake/internal/j8;", "shakeUi", "a", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, "b", "", "ticketId", "c", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "Lcom/shakebugs/shake/internal/z2;", "Lcom/shakebugs/shake/internal/z2;", "viewModel", "Lcom/shakebugs/shake/internal/y9;", "d", "Lcom/shakebugs/shake/internal/y9;", "toolbarListener", "Lcom/shakebugs/shake/internal/x2;", "e", "Lcom/shakebugs/shake/internal/x2;", "uiAdapter", "<init>", "()V", "shake_productionRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class y2 extends AbstractC2795u {

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    private z2 viewModel;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    private y9 toolbarListener;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final x2 uiAdapter;

    /* JADX WARN: Multi-variable type inference failed */
    public y2() {
        super(R.layout.shake_sdk_home_fragment, null, 2, 0 == true ? 1 : 0);
        this.uiAdapter = new x2();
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
            materialToolbar.setNavigationOnClickListener(new Na.Q(16, this));
        }
        if (materialToolbar != null && (menu = materialToolbar.getMenu()) != null && (findItem = menu.findItem(R.id.shake_sdk_action_close)) != null) {
            findItem.setOnMenuItemClickListener(new U.u(4, this));
        }
        TextView textView = frameLayout != null ? (TextView) frameLayout.findViewById(R.id.shake_sdk_toolbar_title) : null;
        if (textView != null) {
            Context context = getContext();
            textView.setText(context != null ? context.getString(R.string.shake_sdk_home_title) : null);
        }
        this.toolbarListener = new y9(textView, 0, 2, defaultConstructorMarker);
    }

    @Override // com.shakebugs.shake.internal.AbstractC2795u, androidx.fragment.app.I
    public void onViewCreated(View view, Bundle savedInstanceState) {
        q8 f6;
        q8 c2;
        q8 g8;
        q8 d7;
        Intrinsics.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        g();
        f();
        androidx.fragment.app.N requireActivity = requireActivity();
        Intrinsics.c(requireActivity, "requireActivity()");
        a3 factory = ta.f41217a.a();
        Intrinsics.d(factory, "factory");
        androidx.lifecycle.m0 store = requireActivity.getViewModelStore();
        AbstractC4845c defaultCreationExtras = requireActivity.getDefaultViewModelCreationExtras();
        Intrinsics.d(store, "store");
        Intrinsics.d(defaultCreationExtras, "defaultCreationExtras");
        Em.X x10 = new Em.X(store, factory, defaultCreationExtras);
        InterfaceC0848d D10 = A2.k.D(z2.class);
        String u = D10.u();
        if (u == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        z2 z2Var = (z2) x10.h(D10, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(u));
        this.viewModel = z2Var;
        androidx.lifecycle.J e10 = z2Var.e();
        if (e10 != null) {
            e10.observe(getViewLifecycleOwner(), new I(29, new E0(1, this, y2.class, "updateUi", "updateUi(Lcom/shakebugs/shake/internal/ui/base/components/ShakeUi;)V", 0, 15)));
        }
        z2 z2Var2 = this.viewModel;
        if (z2Var2 != null && (d7 = z2Var2.d()) != null) {
            InterfaceC1349x viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.c(viewLifecycleOwner, "viewLifecycleOwner");
            d7.observe(viewLifecycleOwner, new M2(0, new E0(1, this, y2.class, "navigateToNewTicket", "navigateToNewTicket(Z)V", 0, 16)));
        }
        z2 z2Var3 = this.viewModel;
        if (z2Var3 != null && (g8 = z2Var3.g()) != null) {
            InterfaceC1349x viewLifecycleOwner2 = getViewLifecycleOwner();
            Intrinsics.c(viewLifecycleOwner2, "viewLifecycleOwner");
            g8.observe(viewLifecycleOwner2, new M2(1, new E0(1, this, y2.class, "navigateToChatScreen", "navigateToChatScreen(Ljava/lang/String;)V", 0, 17)));
        }
        z2 z2Var4 = this.viewModel;
        if (z2Var4 != null && (c2 = z2Var4.c()) != null) {
            InterfaceC1349x viewLifecycleOwner3 = getViewLifecycleOwner();
            Intrinsics.c(viewLifecycleOwner3, "viewLifecycleOwner");
            c2.observe(viewLifecycleOwner3, new M2(2, new E0(1, this, y2.class, "navigateToNewChatScreen", "navigateToNewChatScreen(Z)V", 0, 18)));
        }
        z2 z2Var5 = this.viewModel;
        if (z2Var5 == null || (f6 = z2Var5.f()) == null) {
            return;
        }
        InterfaceC1349x viewLifecycleOwner4 = getViewLifecycleOwner();
        Intrinsics.c(viewLifecycleOwner4, "viewLifecycleOwner");
        f6.observe(viewLifecycleOwner4, new M2(3, new E0(1, this, y2.class, "openShakeWebsite", "openShakeWebsite(Z)V", 0, 19)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(Function1 tmp0, Object obj) {
        Intrinsics.d(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(Function1 tmp0, Object obj) {
        Intrinsics.d(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(boolean value) {
        k4 b7 = b();
        if (b7 != null) {
            b7.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(boolean value) {
        androidx.fragment.app.N activity = getActivity();
        if (activity != null) {
            String string = activity.getString(R.string.shake_sdk_logo_link);
            Intrinsics.c(string, "activity.getString(R.string.shake_sdk_logo_link)");
            oa.f40946a.a(activity, string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(Function1 tmp0, Object obj) {
        Intrinsics.d(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(y2 this$0, View view) {
        Intrinsics.d(this$0, "this$0");
        this$0.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean a(y2 this$0, MenuItem it) {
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
    public final void a(String ticketId) {
        k4 b7 = b();
        if (b7 != null) {
            b7.a(ticketId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean value) {
        k4 b7 = b();
        if (b7 != null) {
            b7.d();
        }
    }
}
