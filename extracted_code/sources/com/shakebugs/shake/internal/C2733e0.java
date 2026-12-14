package com.shakebugs.shake.internal;

import A.C0038g;
import D.C0230c;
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
import com.shakebugs.shake.internal.domain.models.SystemEvent;
import com.shakebugs.shake.internal.domain.models.Ticket;
import com.shakebugs.shake.internal.shake.theme.ShakeThemeLoader;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t2.AbstractC4845c;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002J\b\u0010\u000b\u001a\u00020\u0004H\u0002J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\tH\u0002J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\b\u0010\u0010\u001a\u00020\u0004H\u0016J\b\u0010\u0011\u001a\u00020\u0004H\u0016J\u001a\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\""}, d2 = {"Lcom/shakebugs/shake/internal/e0;", "Lcom/shakebugs/shake/internal/u;", "Lcom/shakebugs/shake/internal/j8;", "shakeUi", "", "a", "i", "g", "h", "", "enabled", "f", AppMeasurementSdk.ConditionalUserProperty.VALUE, "b", "Lcom/shakebugs/shake/internal/domain/models/Ticket;", "ticket", SystemEvent.STATE_FOREGROUND, SystemEvent.STATE_BACKGROUND, "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "Lcom/shakebugs/shake/internal/i0;", "c", "Lcom/shakebugs/shake/internal/i0;", "viewModel", "Lcom/shakebugs/shake/internal/h0;", "d", "Lcom/shakebugs/shake/internal/h0;", "uiAdapter", "<init>", "()V", "e", "shake_productionRelease"}, k = 1, mv = {1, 8, 0})
/* renamed from: com.shakebugs.shake.internal.e0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2733e0 extends AbstractC2795u {

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    private C2749i0 viewModel;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    private C2745h0 uiAdapter;

    /* renamed from: com.shakebugs.shake.internal.e0$f */
    public static final class f extends AbstractC2793t1 {
        public f() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s6, int i10, int i11, int i12) {
            Intrinsics.d(s6, "s");
            C2749i0 c2749i0 = C2733e0.this.viewModel;
            if (c2749i0 != null) {
                c2749i0.a(s6.toString());
            }
        }
    }

    /* renamed from: com.shakebugs.shake.internal.e0$g */
    public static final class g extends AbstractC1365g0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView f40450a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2733e0 f40451b;

        public g(RecyclerView recyclerView, C2733e0 c2733e0) {
            this.f40450a = recyclerView;
            this.f40451b = c2733e0;
        }

        @Override // androidx.recyclerview.widget.AbstractC1365g0
        public void onItemRangeInserted(int i10, int i11) {
            RecyclerView recyclerView = this.f40450a;
            if (recyclerView != null) {
                recyclerView.f0(this.f40451b.uiAdapter.getItemCount() - 1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2733e0() {
        super(R.layout.shake_sdk_chat_screen_fragment, null, 2, 0 == true ? 1 : 0);
        this.uiAdapter = new C2745h0();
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
            editText.addTextChangedListener(new f());
        }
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
        this.uiAdapter.registerAdapterDataObserver(new g(recyclerView, this));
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
            AbstractC2800v1.a(imageButton, new C0038g(19, this, editText));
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
            materialToolbar.setNavigationOnClickListener(new Na.Q(10, this));
        }
        if (materialToolbar == null || (menu = materialToolbar.getMenu()) == null || (findItem = menu.findItem(R.id.shake_sdk_action_close)) == null) {
            return;
        }
        findItem.setOnMenuItemClickListener(new U.u(1, this));
    }

    @Override // androidx.fragment.app.I
    public void onPause() {
        super.onPause();
        C2749i0 c2749i0 = this.viewModel;
        if (c2749i0 != null) {
            c2749i0.o();
        }
    }

    @Override // androidx.fragment.app.I
    public void onResume() {
        super.onResume();
        C2749i0 c2749i0 = this.viewModel;
        if (c2749i0 != null) {
            c2749i0.n();
        }
    }

    @Override // com.shakebugs.shake.internal.AbstractC2795u, androidx.fragment.app.I
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String str;
        q8 g8;
        q8 e10;
        androidx.lifecycle.J h6;
        Intrinsics.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments == null || (str = arguments.getString("ticketId")) == null) {
            str = "";
        }
        C2753j0 factory = ta.f41217a.a(str);
        Intrinsics.d(factory, "factory");
        androidx.lifecycle.m0 store = getViewModelStore();
        AbstractC4845c defaultCreationExtras = getDefaultViewModelCreationExtras();
        Intrinsics.d(store, "store");
        Intrinsics.d(defaultCreationExtras, "defaultCreationExtras");
        Em.X x10 = new Em.X(store, factory, defaultCreationExtras);
        InterfaceC0848d D10 = A2.k.D(C2749i0.class);
        String u = D10.u();
        if (u == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        C2749i0 c2749i0 = (C2749i0) x10.h(D10, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(u));
        this.viewModel = c2749i0;
        androidx.lifecycle.J f6 = c2749i0.f();
        if (f6 != null) {
            f6.observe(getViewLifecycleOwner(), new I(0, new C0230c(1, this, C2733e0.class, "setupUi", "setupUi(Lcom/shakebugs/shake/internal/ui/base/components/ShakeUi;)V", 0, 16)));
        }
        C2749i0 c2749i02 = this.viewModel;
        if (c2749i02 != null && (h6 = c2749i02.h()) != null) {
            h6.observe(getViewLifecycleOwner(), new I(1, new C0230c(1, this, C2733e0.class, "setupTitle", "setupTitle(Lcom/shakebugs/shake/internal/domain/models/Ticket;)V", 0, 17)));
        }
        C2749i0 c2749i03 = this.viewModel;
        if (c2749i03 != null && (e10 = c2749i03.e()) != null) {
            InterfaceC1349x viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.c(viewLifecycleOwner, "viewLifecycleOwner");
            e10.observe(viewLifecycleOwner, new I(2, new C0230c(1, this, C2733e0.class, "enableSendButton", "enableSendButton(Z)V", 0, 18)));
        }
        C2749i0 c2749i04 = this.viewModel;
        if (c2749i04 != null && (g8 = c2749i04.g()) != null) {
            InterfaceC1349x viewLifecycleOwner2 = getViewLifecycleOwner();
            Intrinsics.c(viewLifecycleOwner2, "viewLifecycleOwner");
            g8.observe(viewLifecycleOwner2, new I(3, new C0230c(1, this, C2733e0.class, "showUnreadBadge", "showUnreadBadge(Z)V", 0, 19)));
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
    public static final void a(C2733e0 this$0, View view) {
        Intrinsics.d(this$0, "this$0");
        this$0.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean a(C2733e0 this$0, MenuItem it) {
        Intrinsics.d(this$0, "this$0");
        Intrinsics.d(it, "it");
        this$0.a();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean enabled) {
        View view = getView();
        ImageButton imageButton = view != null ? (ImageButton) view.findViewById(R.id.shake_sdk_send_message_button) : null;
        if (enabled) {
            if (imageButton != null) {
                imageButton.setAlpha(1.0f);
            }
            if (imageButton == null) {
                return;
            }
            imageButton.setEnabled(true);
            return;
        }
        if (imageButton != null) {
            imageButton.setAlpha(0.3f);
        }
        if (imageButton == null) {
            return;
        }
        imageButton.setEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Ticket ticket) {
        View view = getView();
        FrameLayout frameLayout = view != null ? (FrameLayout) view.findViewById(R.id.shake_sdk_toolbar_root) : null;
        TextView textView = frameLayout != null ? (TextView) frameLayout.findViewById(R.id.shake_sdk_toolbar_title) : null;
        if (textView == null) {
            return;
        }
        textView.setText(ticket.getTitle());
    }
}
