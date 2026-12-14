package com.shakebugs.shake.internal;

import A.C0041j;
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
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import t2.AbstractC4845c;

@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J7\u0010\t\u001a\u00020\u00042&\u0010\u0012\u001a\"\u0012\u0004\u0012\u00020\r\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u00100\fj\u0002`\u0011H\u0002¢\u0006\u0004\b\t\u0010\u0013J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\t\u0010\u0016J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\t\u0010\u0019J!\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010.\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u00100¨\u00062"}, d2 = {"Lcom/shakebugs/shake/internal/i;", "Lcom/shakebugs/shake/internal/u;", "<init>", "()V", "", "g", "f", "Lcom/shakebugs/shake/internal/j8;", "shakeUi", "a", "(Lcom/shakebugs/shake/internal/j8;)V", "h", "Lkotlin/Pair;", "", "Ljava/util/ArrayList;", "Lcom/shakebugs/shake/internal/q1;", "Lkotlin/collections/ArrayList;", "Lcom/shakebugs/shake/internal/ui/activityHistoryDetail/DetailsScreenRequest;", "params", "(Lkotlin/Pair;)V", "Ljava/io/File;", "logFile", "(Ljava/io/File;)V", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, "(Z)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/shakebugs/shake/internal/y9;", "c", "Lcom/shakebugs/shake/internal/y9;", "toolbarListener", "Lcom/shakebugs/shake/internal/d;", "d", "Lcom/shakebugs/shake/internal/d;", "uiAdapter", "Lcom/shakebugs/shake/internal/j;", "e", "Lcom/shakebugs/shake/internal/j;", "activityHistoryViewModel", "Lcom/shakebugs/shake/internal/z4;", "Lcom/shakebugs/shake/internal/z4;", "newTicketViewModel", "Landroidx/lifecycle/m0;", "Landroidx/lifecycle/m0;", "newTicketStore", "shake_productionRelease"}, k = 1, mv = {1, 8, 0})
/* renamed from: com.shakebugs.shake.internal.i, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2748i extends AbstractC2795u {

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    private y9 toolbarListener;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    private C2728d uiAdapter;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    private C2752j activityHistoryViewModel;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    private z4 newTicketViewModel;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    private androidx.lifecycle.m0 newTicketStore;

    /* JADX WARN: Multi-variable type inference failed */
    public C2748i() {
        super(R.layout.shake_sdk_activity_history_fragment, null, 2, 0 == true ? 1 : 0);
        this.uiAdapter = new C2728d();
        this.newTicketStore = t7.s();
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
    public static final void d(Function1 tmp0, Object obj) {
        Intrinsics.d(tmp0, "$tmp0");
        tmp0.invoke(obj);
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

    @Override // com.shakebugs.shake.internal.AbstractC2795u, androidx.fragment.app.I
    public void onViewCreated(View view, Bundle savedInstanceState) {
        ShakeReport shakeReport;
        q8 k10;
        q8 g8;
        q8 c2;
        q8 f6;
        q8 d7;
        q8 e10;
        q8 i10;
        q8 b7;
        q8 h6;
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
        C2756k factory = ta.f41217a.a(shakeReport);
        Intrinsics.d(factory, "factory");
        androidx.lifecycle.m0 store = getViewModelStore();
        AbstractC4845c defaultCreationExtras = getDefaultViewModelCreationExtras();
        Intrinsics.d(store, "store");
        Intrinsics.d(defaultCreationExtras, "defaultCreationExtras");
        Em.X x10 = new Em.X(store, factory, defaultCreationExtras);
        InterfaceC0848d D10 = A2.k.D(C2752j.class);
        String u = D10.u();
        if (u == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        C2752j c2752j = (C2752j) x10.h(D10, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(u));
        this.activityHistoryViewModel = c2752j;
        androidx.lifecycle.J j10 = c2752j.j();
        if (j10 != null) {
            j10.observe(getViewLifecycleOwner(), new I(16, new C0230c(1, this, C2748i.class, "updateUI", "updateUI(Lcom/shakebugs/shake/internal/ui/base/components/ShakeUi;)V", 0, 29)));
        }
        C2752j c2752j2 = this.activityHistoryViewModel;
        if (c2752j2 != null && (h6 = c2752j2.h()) != null) {
            InterfaceC1349x viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.c(viewLifecycleOwner, "viewLifecycleOwner");
            h6.observe(viewLifecycleOwner, new I(17, new E0(1, this, C2748i.class, "navigateDetailScreen", "navigateDetailScreen(Lkotlin/Pair;)V", 0, 0)));
        }
        C2752j c2752j3 = this.activityHistoryViewModel;
        if (c2752j3 != null && (b7 = c2752j3.b()) != null) {
            InterfaceC1349x viewLifecycleOwner2 = getViewLifecycleOwner();
            Intrinsics.c(viewLifecycleOwner2, "viewLifecycleOwner");
            b7.observe(viewLifecycleOwner2, new I(18, new E0(1, this, C2748i.class, "navigateDetailScreen", "navigateDetailScreen(Lkotlin/Pair;)V", 0, 1)));
        }
        C2752j c2752j4 = this.activityHistoryViewModel;
        if (c2752j4 != null && (i10 = c2752j4.i()) != null) {
            InterfaceC1349x viewLifecycleOwner3 = getViewLifecycleOwner();
            Intrinsics.c(viewLifecycleOwner3, "viewLifecycleOwner");
            i10.observe(viewLifecycleOwner3, new I(19, new E0(1, this, C2748i.class, "navigateDetailScreen", "navigateDetailScreen(Lkotlin/Pair;)V", 0, 2)));
        }
        C2752j c2752j5 = this.activityHistoryViewModel;
        if (c2752j5 != null && (e10 = c2752j5.e()) != null) {
            InterfaceC1349x viewLifecycleOwner4 = getViewLifecycleOwner();
            Intrinsics.c(viewLifecycleOwner4, "viewLifecycleOwner");
            e10.observe(viewLifecycleOwner4, new I(20, new E0(1, this, C2748i.class, "navigateDetailScreen", "navigateDetailScreen(Lkotlin/Pair;)V", 0, 3)));
        }
        C2752j c2752j6 = this.activityHistoryViewModel;
        if (c2752j6 != null && (d7 = c2752j6.d()) != null) {
            InterfaceC1349x viewLifecycleOwner5 = getViewLifecycleOwner();
            Intrinsics.c(viewLifecycleOwner5, "viewLifecycleOwner");
            d7.observe(viewLifecycleOwner5, new I(21, new E0(1, this, C2748i.class, "navigateDetailScreen", "navigateDetailScreen(Lkotlin/Pair;)V", 0, 4)));
        }
        C2752j c2752j7 = this.activityHistoryViewModel;
        if (c2752j7 != null && (f6 = c2752j7.f()) != null) {
            InterfaceC1349x viewLifecycleOwner6 = getViewLifecycleOwner();
            Intrinsics.c(viewLifecycleOwner6, "viewLifecycleOwner");
            f6.observe(viewLifecycleOwner6, new I(12, new E0(1, this, C2748i.class, "navigateDetailScreen", "navigateDetailScreen(Lkotlin/Pair;)V", 0, 5)));
        }
        C2752j c2752j8 = this.activityHistoryViewModel;
        if (c2752j8 != null && (c2 = c2752j8.c()) != null) {
            InterfaceC1349x viewLifecycleOwner7 = getViewLifecycleOwner();
            Intrinsics.c(viewLifecycleOwner7, "viewLifecycleOwner");
            c2.observe(viewLifecycleOwner7, new I(13, new E0(1, this, C2748i.class, "navigateDetailScreen", "navigateDetailScreen(Lkotlin/Pair;)V", 0, 6)));
        }
        C2752j c2752j9 = this.activityHistoryViewModel;
        if (c2752j9 != null && (g8 = c2752j9.g()) != null) {
            InterfaceC1349x viewLifecycleOwner8 = getViewLifecycleOwner();
            Intrinsics.c(viewLifecycleOwner8, "viewLifecycleOwner");
            g8.observe(viewLifecycleOwner8, new I(14, new E0(1, this, C2748i.class, "shareFile", "shareFile(Ljava/io/File;)V", 0, 7)));
        }
        C2752j c2752j10 = this.activityHistoryViewModel;
        if (c2752j10 == null || (k10 = c2752j10.k()) == null) {
            return;
        }
        InterfaceC1349x viewLifecycleOwner9 = getViewLifecycleOwner();
        Intrinsics.c(viewLifecycleOwner9, "viewLifecycleOwner");
        k10.observe(viewLifecycleOwner9, new I(15, new C0230c(1, this, C2748i.class, "showUnreadBadge", "showUnreadBadge(Z)V", 0, 28)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b(C2748i this$0, MenuItem it) {
        Intrinsics.d(this$0, "this$0");
        Intrinsics.d(it, "it");
        C2752j c2752j = this$0.activityHistoryViewModel;
        if (c2752j == null) {
            return true;
        }
        c2752j.n();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(C2748i this$0, MenuItem it) {
        Intrinsics.d(this$0, "this$0");
        Intrinsics.d(it, "it");
        this$0.a();
        return true;
    }

    private final void f() {
        getContext();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager();
        View view = getView();
        RecyclerView recyclerView = view != null ? (RecyclerView) view.findViewById(R.id.shake_sdk_recycler_ui) : null;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
            recyclerView.setAdapter(this.uiAdapter);
            recyclerView.setNestedScrollingEnabled(false);
            recyclerView.setHasFixedSize(true);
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
        Menu menu2;
        MenuItem findItem2;
        Menu menu3;
        MenuItem findItem3;
        Menu menu4;
        View view = getView();
        DefaultConstructorMarker defaultConstructorMarker = null;
        FrameLayout frameLayout = view != null ? (FrameLayout) view.findViewById(R.id.shake_sdk_toolbar_root) : null;
        MaterialToolbar materialToolbar = frameLayout != null ? (MaterialToolbar) frameLayout.findViewById(R.id.shake_sdk_toolbar) : null;
        if (materialToolbar != null && (menu4 = materialToolbar.getMenu()) != null) {
            menu4.clear();
        }
        if (materialToolbar != null) {
            materialToolbar.inflateMenu(R.menu.shake_sdk_menu_activity_history);
        }
        if (materialToolbar != null) {
            Context context = getContext();
            materialToolbar.setNavigationIcon(context != null ? context.getDrawable(R.drawable.shake_sdk_ic_back) : null);
        }
        if (materialToolbar != null) {
            materialToolbar.setNavigationOnClickListener(new Na.Q(13, this));
        }
        if (materialToolbar != null && (menu3 = materialToolbar.getMenu()) != null && (findItem3 = menu3.findItem(R.id.shake_sdk_action_filter)) != null) {
            final int i10 = 0;
            findItem3.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener(this) { // from class: com.shakebugs.shake.internal.D0

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C2748i f40061b;

                {
                    this.f40061b = this;
                }

                @Override // android.view.MenuItem.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    boolean a2;
                    boolean b7;
                    boolean c2;
                    switch (i10) {
                        case 0:
                            a2 = C2748i.a(this.f40061b, menuItem);
                            return a2;
                        case 1:
                            b7 = C2748i.b(this.f40061b, menuItem);
                            return b7;
                        default:
                            c2 = C2748i.c(this.f40061b, menuItem);
                            return c2;
                    }
                }
            });
        }
        if (materialToolbar != null && (menu2 = materialToolbar.getMenu()) != null && (findItem2 = menu2.findItem(R.id.shake_sdk_action_share)) != null) {
            final int i11 = 1;
            findItem2.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener(this) { // from class: com.shakebugs.shake.internal.D0

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C2748i f40061b;

                {
                    this.f40061b = this;
                }

                @Override // android.view.MenuItem.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    boolean a2;
                    boolean b7;
                    boolean c2;
                    switch (i11) {
                        case 0:
                            a2 = C2748i.a(this.f40061b, menuItem);
                            return a2;
                        case 1:
                            b7 = C2748i.b(this.f40061b, menuItem);
                            return b7;
                        default:
                            c2 = C2748i.c(this.f40061b, menuItem);
                            return c2;
                    }
                }
            });
        }
        if (materialToolbar != null && (menu = materialToolbar.getMenu()) != null && (findItem = menu.findItem(R.id.shake_sdk_action_close)) != null) {
            final int i12 = 2;
            findItem.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener(this) { // from class: com.shakebugs.shake.internal.D0

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C2748i f40061b;

                {
                    this.f40061b = this;
                }

                @Override // android.view.MenuItem.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    boolean a2;
                    boolean b7;
                    boolean c2;
                    switch (i12) {
                        case 0:
                            a2 = C2748i.a(this.f40061b, menuItem);
                            return a2;
                        case 1:
                            b7 = C2748i.b(this.f40061b, menuItem);
                            return b7;
                        default:
                            c2 = C2748i.c(this.f40061b, menuItem);
                            return c2;
                    }
                }
            });
        }
        TextView textView = frameLayout != null ? (TextView) frameLayout.findViewById(R.id.shake_sdk_toolbar_title) : null;
        if (textView != null) {
            Context context2 = getContext();
            textView.setText(context2 != null ? context2.getString(R.string.shake_sdk_activity_history_screen_title) : null);
        }
        this.toolbarListener = new y9(textView, 0, 2, defaultConstructorMarker);
    }

    private final void h() {
        C2752j c2752j = this.activityHistoryViewModel;
        List m = c2752j != null ? c2752j.m() : null;
        if (m != null) {
            t9 t9Var = new t9(R.string.shake_sdk_activity_history_dialog_filter_title, m);
            t9Var.a(new C0041j(4, this));
            t9Var.a(getContext()).c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(Function1 tmp0, Object obj) {
        Intrinsics.d(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(C2748i this$0, View view) {
        Intrinsics.d(this$0, "this$0");
        this$0.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean a(C2748i this$0, MenuItem it) {
        Intrinsics.d(this$0, "this$0");
        Intrinsics.d(it, "it");
        this$0.h();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(j8 shakeUi) {
        this.uiAdapter.submitList(shakeUi.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Pair params) {
        k4 b7 = b();
        if (b7 != null) {
            b7.a(((Number) params.getFirst()).intValue(), (ArrayList) params.getSecond());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(File logFile) {
        Context context = getContext();
        if (context != null) {
            k8.f40766a.a(context, logFile);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean value) {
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
}
