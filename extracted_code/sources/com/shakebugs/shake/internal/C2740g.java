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
import com.shakebugs.shake.R;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import t2.AbstractC4845c;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00042\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u001a\u0010\u0010\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/shakebugs/shake/internal/g;", "Lcom/shakebugs/shake/internal/u;", "", "g", "f", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, "a", "Lcom/shakebugs/shake/internal/j8;", "shakeUi", "Ljava/io/File;", "logFile", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "Lcom/shakebugs/shake/internal/y9;", "c", "Lcom/shakebugs/shake/internal/y9;", "toolbarListener", "Lcom/shakebugs/shake/internal/f;", "d", "Lcom/shakebugs/shake/internal/f;", "uiAdapter", "Lcom/shakebugs/shake/internal/h;", "e", "Lcom/shakebugs/shake/internal/h;", "viewModel", "<init>", "()V", "shake_productionRelease"}, k = 1, mv = {1, 8, 0})
/* renamed from: com.shakebugs.shake.internal.g, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2740g extends AbstractC2795u {

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    private y9 toolbarListener;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    private C2736f uiAdapter;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    private C2744h viewModel;

    /* JADX WARN: Multi-variable type inference failed */
    public C2740g() {
        super(R.layout.shake_sdk_activity_history_detail_fragment, null, 2, 0 == true ? 1 : 0);
        this.uiAdapter = new C2736f();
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
        String str;
        Menu menu;
        MenuItem findItem;
        Menu menu2;
        MenuItem findItem2;
        Menu menu3;
        View view = getView();
        DefaultConstructorMarker defaultConstructorMarker = null;
        FrameLayout frameLayout = view != null ? (FrameLayout) view.findViewById(R.id.shake_sdk_toolbar_root) : null;
        MaterialToolbar materialToolbar = frameLayout != null ? (MaterialToolbar) frameLayout.findViewById(R.id.shake_sdk_toolbar) : null;
        if (materialToolbar != null && (menu3 = materialToolbar.getMenu()) != null) {
            menu3.clear();
        }
        if (materialToolbar != null) {
            materialToolbar.inflateMenu(R.menu.shake_sdk_menu_activity_history_detail);
        }
        if (materialToolbar != null) {
            Context context = getContext();
            materialToolbar.setNavigationIcon(context != null ? context.getDrawable(R.drawable.shake_sdk_ic_back) : null);
        }
        if (materialToolbar != null) {
            materialToolbar.setNavigationOnClickListener(new Na.Q(11, this));
        }
        if (materialToolbar != null && (menu2 = materialToolbar.getMenu()) != null && (findItem2 = menu2.findItem(R.id.shake_sdk_action_share)) != null) {
            final int i10 = 0;
            findItem2.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener(this) { // from class: com.shakebugs.shake.internal.Q

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C2740g f40197b;

                {
                    this.f40197b = this;
                }

                @Override // android.view.MenuItem.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    boolean a2;
                    boolean b7;
                    switch (i10) {
                        case 0:
                            a2 = C2740g.a(this.f40197b, menuItem);
                            return a2;
                        default:
                            b7 = C2740g.b(this.f40197b, menuItem);
                            return b7;
                    }
                }
            });
        }
        if (materialToolbar != null && (menu = materialToolbar.getMenu()) != null && (findItem = menu.findItem(R.id.shake_sdk_action_close)) != null) {
            final int i11 = 1;
            findItem.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener(this) { // from class: com.shakebugs.shake.internal.Q

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C2740g f40197b;

                {
                    this.f40197b = this;
                }

                @Override // android.view.MenuItem.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    boolean a2;
                    boolean b7;
                    switch (i11) {
                        case 0:
                            a2 = C2740g.a(this.f40197b, menuItem);
                            return a2;
                        default:
                            b7 = C2740g.b(this.f40197b, menuItem);
                            return b7;
                    }
                }
            });
        }
        TextView textView = frameLayout != null ? (TextView) frameLayout.findViewById(R.id.shake_sdk_toolbar_title) : null;
        int i12 = 0;
        if (textView != null) {
            Context context2 = getContext();
            if (context2 != null) {
                Bundle arguments = getArguments();
                str = context2.getString(arguments != null ? arguments.getInt("detailFragmentTitle") : 0);
            } else {
                str = null;
            }
            textView.setText(str);
        }
        this.toolbarListener = new y9(textView, i12, 2, defaultConstructorMarker);
    }

    @Override // com.shakebugs.shake.internal.AbstractC2795u, androidx.fragment.app.I
    public void onViewCreated(View view, Bundle savedInstanceState) {
        q8 d7;
        q8 b7;
        Intrinsics.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        g();
        f();
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("detailFragment") : null;
        Intrinsics.b(serializable, "null cannot be cast to non-null type java.util.ArrayList<com.shakebugs.shake.internal.ui.activityHistoryDetail.DetailListItem>{ kotlin.collections.TypeAliasesKt.ArrayList<com.shakebugs.shake.internal.ui.activityHistoryDetail.DetailListItem> }");
        ArrayList arrayList = (ArrayList) serializable;
        Bundle arguments2 = getArguments();
        Integer valueOf = arguments2 != null ? Integer.valueOf(arguments2.getInt("detailFragmentTitle")) : null;
        Intrinsics.b(valueOf, "null cannot be cast to non-null type kotlin.Int");
        C2716a factory = ta.f41217a.a(valueOf.intValue(), arrayList);
        Intrinsics.d(factory, "factory");
        androidx.lifecycle.m0 store = getViewModelStore();
        AbstractC4845c defaultCreationExtras = getDefaultViewModelCreationExtras();
        Intrinsics.d(store, "store");
        Intrinsics.d(defaultCreationExtras, "defaultCreationExtras");
        Em.X x10 = new Em.X(store, factory, defaultCreationExtras);
        InterfaceC0848d D10 = A2.k.D(C2744h.class);
        String u = D10.u();
        if (u == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        C2744h c2744h = (C2744h) x10.h(D10, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(u));
        this.viewModel = c2744h;
        androidx.lifecycle.J c2 = c2744h.c();
        if (c2 != null) {
            c2.observe(getViewLifecycleOwner(), new I(4, new C0230c(1, this, C2740g.class, "updateUI", "updateUI(Lcom/shakebugs/shake/internal/ui/base/components/ShakeUi;)V", 0, 20)));
        }
        C2744h c2744h2 = this.viewModel;
        if (c2744h2 != null && (b7 = c2744h2.b()) != null) {
            InterfaceC1349x viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.c(viewLifecycleOwner, "viewLifecycleOwner");
            b7.observe(viewLifecycleOwner, new I(5, new C0230c(1, this, C2740g.class, "shareFile", "shareFile(Ljava/io/File;)V", 0, 21)));
        }
        C2744h c2744h3 = this.viewModel;
        if (c2744h3 == null || (d7 = c2744h3.d()) == null) {
            return;
        }
        InterfaceC1349x viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.c(viewLifecycleOwner2, "viewLifecycleOwner");
        d7.observe(viewLifecycleOwner2, new I(6, new C0230c(1, this, C2740g.class, "showUnreadBadge", "showUnreadBadge(Z)V", 0, 22)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b(C2740g this$0, MenuItem it) {
        Intrinsics.d(this$0, "this$0");
        Intrinsics.d(it, "it");
        this$0.a();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(Function1 tmp0, Object obj) {
        Intrinsics.d(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(C2740g this$0, View view) {
        Intrinsics.d(this$0, "this$0");
        this$0.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean a(C2740g this$0, MenuItem it) {
        Intrinsics.d(this$0, "this$0");
        Intrinsics.d(it, "it");
        C2744h c2744h = this$0.viewModel;
        if (c2744h == null) {
            return true;
        }
        c2744h.f();
        return true;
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(j8 shakeUi) {
        this.uiAdapter.submitList(shakeUi.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(File logFile) {
        Context context = getContext();
        if (context != null) {
            k8.f40766a.a(context, logFile);
        }
    }
}
