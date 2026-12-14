package com.shakebugs.shake.internal;

import A.C0043l;
import Rj.InterfaceC0848d;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.InterfaceC1349x;
import androidx.recyclerview.widget.AbstractC1365g0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.card.MaterialCardView;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.shakebugs.shake.R;
import com.shakebugs.shake.internal.domain.models.ShakeReport;
import com.shakebugs.shake.internal.shake.theme.ShakeThemeLoader;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t2.AbstractC4845c;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \t2\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b \u0010!J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u001a\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/shakebugs/shake/internal/t4;", "Lcom/shakebugs/shake/internal/u;", "Lcom/shakebugs/shake/internal/j8;", "shakeUi", "", "a", "i", "g", "h", "f", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, "b", "", "ticketId", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "Lcom/shakebugs/shake/internal/u4;", "c", "Lcom/shakebugs/shake/internal/u4;", "viewModel", "Lcom/shakebugs/shake/internal/s4;", "d", "Lcom/shakebugs/shake/internal/s4;", "uiAdapter", "Lcom/shakebugs/shake/internal/z7;", "e", "Lcom/shakebugs/shake/internal/z7;", "invocationData", "<init>", "()V", "shake_productionRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class t4 extends AbstractC2795u {

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    private u4 viewModel;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    private s4 uiAdapter;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final z7 invocationData;

    public static final class f extends AbstractC1365g0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView f41133a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ t4 f41134b;

        public f(RecyclerView recyclerView, t4 t4Var) {
            this.f41133a = recyclerView;
            this.f41134b = t4Var;
        }

        @Override // androidx.recyclerview.widget.AbstractC1365g0
        public void onItemRangeInserted(int i10, int i11) {
            RecyclerView recyclerView = this.f41133a;
            if (recyclerView != null) {
                recyclerView.f0(this.f41134b.uiAdapter.getItemCount() - 1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t4() {
        super(R.layout.shake_sdk_chat_screen_fragment, null, 2, 0 == true ? 1 : 0);
        this.uiAdapter = new s4();
        this.invocationData = t7.L();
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

    private final void f() {
        View view = getView();
        MaterialCardView materialCardView = view != null ? (MaterialCardView) view.findViewById(R.id.shake_sdk_input_message_bg) : null;
        if (materialCardView != null) {
            ShakeThemeLoader c2 = c();
            materialCardView.setCardBackgroundColor(c2 != null ? c2.getSecondaryBackgroundColor() : 0);
        }
        float f6 = BitmapDescriptorFactory.HUE_RED;
        if (materialCardView != null) {
            ShakeThemeLoader c4 = c();
            materialCardView.setRadius(c4 != null ? c4.getBorderRadius() : 0.0f);
        }
        if (materialCardView != null) {
            ShakeThemeLoader c10 = c();
            if (c10 != null) {
                f6 = c10.getElevation();
            }
            materialCardView.setElevation(f6);
        }
        View view2 = getView();
        EditText editText = view2 != null ? (EditText) view2.findViewById(R.id.shake_sdk_send_message_input) : null;
        if (editText != null) {
            editText.setText("");
        }
    }

    private final void g() {
        getContext();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager();
        linearLayoutManager.setReverseLayout(false);
        linearLayoutManager.setStackFromEnd(true);
        View view = getView();
        RecyclerView recyclerView = view != null ? (RecyclerView) view.findViewById(R.id.shake_sdk_chat_screen_recyclerview) : null;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        if (recyclerView != null) {
            recyclerView.setAdapter(this.uiAdapter);
        }
        this.uiAdapter.registerAdapterDataObserver(new f(recyclerView, this));
    }

    private final void h() {
        View view = getView();
        ImageButton imageButton = view != null ? (ImageButton) view.findViewById(R.id.shake_sdk_send_message_button) : null;
        View view2 = getView();
        EditText editText = view2 != null ? (EditText) view2.findViewById(R.id.shake_sdk_send_message_input) : null;
        if (imageButton != null) {
            ShakeThemeLoader c2 = c();
            imageButton.setColorFilter(c2 != null ? c2.getAccentTextColor() : 0, PorterDuff.Mode.SRC_IN);
        }
        if (imageButton != null) {
            ShakeThemeLoader c4 = c();
            imageButton.setBackgroundTintList(ColorStateList.valueOf(c4 != null ? c4.getAccentColor() : 0));
        }
        if (imageButton != null) {
            AbstractC2800v1.a(imageButton, new C0043l(imageButton, editText, this, 4));
        }
    }

    private final void i() {
        Menu menu;
        MenuItem findItem;
        View view = getView();
        FrameLayout frameLayout = view != null ? (FrameLayout) view.findViewById(R.id.shake_sdk_toolbar_root) : null;
        MaterialToolbar materialToolbar = frameLayout != null ? (MaterialToolbar) frameLayout.findViewById(R.id.shake_sdk_toolbar) : null;
        if (materialToolbar != null) {
            Context context = getContext();
            materialToolbar.setNavigationIcon(context != null ? context.getDrawable(R.drawable.shake_sdk_ic_back) : null);
        }
        if (materialToolbar != null) {
            materialToolbar.setNavigationOnClickListener(new Na.Q(15, this));
        }
        if (materialToolbar != null && (menu = materialToolbar.getMenu()) != null && (findItem = menu.findItem(R.id.shake_sdk_action_close)) != null) {
            findItem.setOnMenuItemClickListener(new U.u(3, this));
        }
        TextView textView = frameLayout != null ? (TextView) frameLayout.findViewById(R.id.shake_sdk_toolbar_title) : null;
        if (textView == null) {
            return;
        }
        Context context2 = getContext();
        textView.setText(context2 != null ? context2.getText(R.string.shake_sdk_new_chat_title) : null);
    }

    @Override // com.shakebugs.shake.internal.AbstractC2795u, androidx.fragment.app.I
    public void onViewCreated(View view, Bundle savedInstanceState) {
        ShakeReport shakeReport;
        q8 c2;
        q8 f6;
        q8 e10;
        Intrinsics.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        z7 z7Var = this.invocationData;
        if (z7Var == null || (shakeReport = z7Var.c()) == null) {
            shakeReport = new ShakeReport(null, false, null, null, null, null, null, null, null, null, null, null, null, 0, BitmapDescriptorFactory.HUE_RED, 0, BitmapDescriptorFactory.HUE_RED, false, 0L, 0.0d, 0.0d, 0L, 0L, 0, 0, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, -1, 511, null);
        }
        z7 z7Var2 = this.invocationData;
        shakeReport.setLocalScreenshot(z7Var2 != null ? z7Var2.b() : null);
        z7 z7Var3 = this.invocationData;
        shakeReport.setLocalVideo(z7Var3 != null ? z7Var3.d() : null);
        v4 factory = ta.f41217a.c(shakeReport);
        Intrinsics.d(factory, "factory");
        androidx.lifecycle.m0 store = getViewModelStore();
        AbstractC4845c defaultCreationExtras = getDefaultViewModelCreationExtras();
        Intrinsics.d(store, "store");
        Intrinsics.d(defaultCreationExtras, "defaultCreationExtras");
        Em.X x10 = new Em.X(store, factory, defaultCreationExtras);
        InterfaceC0848d D10 = A2.k.D(u4.class);
        String u = D10.u();
        if (u == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        u4 u4Var = (u4) x10.h(D10, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(u));
        this.viewModel = u4Var;
        androidx.lifecycle.J d7 = u4Var.d();
        if (d7 != null) {
            d7.observe(getViewLifecycleOwner(), new I(25, new E0(1, this, t4.class, "setupUi", "setupUi(Lcom/shakebugs/shake/internal/ui/base/components/ShakeUi;)V", 0, 11)));
        }
        u4 u4Var2 = this.viewModel;
        if (u4Var2 != null && (e10 = u4Var2.e()) != null) {
            InterfaceC1349x viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.c(viewLifecycleOwner, "viewLifecycleOwner");
            e10.observe(viewLifecycleOwner, new I(26, new E0(1, this, t4.class, "showChatScreen", "showChatScreen(Ljava/lang/String;)V", 0, 12)));
        }
        u4 u4Var3 = this.viewModel;
        if (u4Var3 != null && (f6 = u4Var3.f()) != null) {
            InterfaceC1349x viewLifecycleOwner2 = getViewLifecycleOwner();
            Intrinsics.c(viewLifecycleOwner2, "viewLifecycleOwner");
            f6.observe(viewLifecycleOwner2, new I(27, new E0(1, this, t4.class, "showUnreadBadge", "showUnreadBadge(Z)V", 0, 13)));
        }
        u4 u4Var4 = this.viewModel;
        if (u4Var4 != null && (c2 = u4Var4.c()) != null) {
            InterfaceC1349x viewLifecycleOwner3 = getViewLifecycleOwner();
            Intrinsics.c(viewLifecycleOwner3, "viewLifecycleOwner");
            c2.observe(viewLifecycleOwner3, new I(28, new E0(1, this, t4.class, "exitScreen", "exitScreen(Z)V", 0, 14)));
        }
        i();
        g();
        h();
        f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(Function1 tmp0, Object obj) {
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
    public static final void a(Function1 tmp0, Object obj) {
        Intrinsics.d(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(j8 shakeUi) {
        this.uiAdapter.submitList(shakeUi.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(t4 this$0, View view) {
        Intrinsics.d(this$0, "this$0");
        this$0.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean a(t4 this$0, MenuItem it) {
        Intrinsics.d(this$0, "this$0");
        Intrinsics.d(it, "it");
        this$0.a();
        return true;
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
            b7.e();
        }
    }
}
