package com.shakebugs.shake.internal;

import Rj.InterfaceC0848d;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorListenerAdapter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.lifecycle.InterfaceC1349x;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.shakebugs.shake.R;
import com.shakebugs.shake.internal.domain.models.Attachment;
import com.shakebugs.shake.internal.domain.models.ShakeReport;
import com.shakebugs.shake.internal.domain.models.SystemEvent;
import com.shakebugs.shake.internal.shake.theme.ShakeThemeLoader;
import com.shakebugs.shake.internal.view.BlurImageView;
import com.shakebugs.shake.internal.view.CanvasElement;
import com.shakebugs.shake.internal.view.InkView;
import com.shakebugs.shake.internal.view.PaletteView;
import com.shakebugs.shake.internal.view.ShakeLogoView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t2.AbstractC4845c;

@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00132\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u0019\u0010\u001a\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\u001a\u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b\u001a\u0010\"J\u0019\u0010\u001a\u001a\u00020\u00062\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b\u001a\u0010%J\u000f\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020&H\u0002¢\u0006\u0004\b)\u0010(J\u000f\u0010*\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010\u0003J\u000f\u0010+\u001a\u00020\u0006H\u0002¢\u0006\u0004\b+\u0010\u0003R\u0016\u0010/\u001a\u0004\u0018\u00010,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010:\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u00109R\u0018\u0010=\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010<R\u0018\u0010?\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010>R\u0018\u0010@\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010>R\u0018\u0010A\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010>R\u0018\u0010B\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010>R\u0018\u0010D\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010CR\u0018\u0010G\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010FR\u0018\u0010I\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010HR\u0018\u0010J\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010H¨\u0006K"}, d2 = {"Lcom/shakebugs/shake/internal/k9;", "Lcom/shakebugs/shake/internal/u;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", SystemEvent.STATE_APP_LAUNCHED, "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onDestroyView", "o", "p", "m", "q", "n", "l", "Lcom/shakebugs/shake/internal/domain/models/Attachment;", "attachment", "a", "(Lcom/shakebugs/shake/internal/domain/models/Attachment;)V", "k", "Landroid/graphics/Bitmap;", "f", "()Landroid/graphics/Bitmap;", "", "colorIndex", "(Ljava/lang/Integer;)V", "Landroid/widget/ImageView;", "toggledButton", "(Landroid/widget/ImageView;)V", "Landroid/animation/Animator;", "g", "()Landroid/animation/Animator;", "h", "i", "j", "Landroidx/lifecycle/m0;", "c", "Landroidx/lifecycle/m0;", "newTicketStore", "Lcom/shakebugs/shake/internal/l9;", "d", "Lcom/shakebugs/shake/internal/l9;", "viewModel", "Lcom/shakebugs/shake/internal/z4;", "e", "Lcom/shakebugs/shake/internal/z4;", "newTicketViewModel", "Lcom/shakebugs/shake/internal/view/InkView;", "Lcom/shakebugs/shake/internal/view/InkView;", "inkView", "Lcom/shakebugs/shake/internal/view/BlurImageView;", "Lcom/shakebugs/shake/internal/view/BlurImageView;", "blurView", "Landroid/widget/ImageView;", "reset", "draw", "blur", "palette", "Landroid/view/View;", "barButtons", "Lcom/shakebugs/shake/internal/view/PaletteView;", "Lcom/shakebugs/shake/internal/view/PaletteView;", "paletteView", "Landroid/animation/Animator;", "fadeInAnimator", "fadeOutAnimator", "shake_productionRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class k9 extends AbstractC2795u {

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final androidx.lifecycle.m0 newTicketStore;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    private l9 viewModel;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    private z4 newTicketViewModel;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    private InkView inkView;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    private BlurImageView blurView;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    private ImageView reset;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    private ImageView draw;

    /* renamed from: j, reason: collision with root package name and from kotlin metadata */
    private ImageView blur;

    /* renamed from: k, reason: collision with root package name and from kotlin metadata */
    private ImageView palette;

    /* renamed from: l, reason: collision with root package name and from kotlin metadata */
    private View barButtons;

    /* renamed from: m, reason: from kotlin metadata */
    private PaletteView paletteView;

    /* renamed from: n, reason: from kotlin metadata */
    private Animator fadeInAnimator;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    private Animator fadeOutAnimator;

    public static final class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.d(animation, "animation");
            super.onAnimationEnd(animation);
            View view = k9.this.barButtons;
            if (view != null) {
                view.setVisibility(8);
            }
            PaletteView paletteView = k9.this.paletteView;
            if (paletteView != null) {
                paletteView.f();
            }
            ImageView imageView = k9.this.palette;
            if (imageView == null) {
                return;
            }
            imageView.setEnabled(true);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.d(animation, "animation");
            super.onAnimationStart(animation);
            View view = k9.this.barButtons;
            if (view == null) {
                return;
            }
            view.setVisibility(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k9() {
        super(R.layout.shake_sdk_ticket_mark_fragment, null, 2, 0 == true ? 1 : 0);
        this.newTicketStore = t7.s();
    }

    private final void m() {
        View view = getView();
        BlurImageView blurImageView = view != null ? (BlurImageView) view.findViewById(R.id.shake_sdk_blur_view) : null;
        this.blurView = blurImageView;
        float f6 = BitmapDescriptorFactory.HUE_RED;
        if (blurImageView != null) {
            ShakeThemeLoader c2 = c();
            blurImageView.setBorderRadius(c2 != null ? c2.getBorderRadius() : 0.0f);
        }
        View view2 = getView();
        InkView inkView = view2 != null ? (InkView) view2.findViewById(R.id.shake_sdk_ink_view) : null;
        this.inkView = inkView;
        if (inkView != null) {
            inkView.setMinStrokeWidth(1.5f);
        }
        InkView inkView2 = this.inkView;
        if (inkView2 != null) {
            inkView2.setMaxStrokeWidth(6.0f);
        }
        InkView inkView3 = this.inkView;
        if (inkView3 != null) {
            ShakeThemeLoader c4 = c();
            if (c4 != null) {
                f6 = c4.getBorderRadius();
            }
            inkView3.setBorderRadius(f6);
        }
        InkView inkView4 = this.inkView;
        if (inkView4 != null) {
            inkView4.setOnTouchListener(new Wc.h(1, this));
        }
    }

    private final void n() {
        View view = getView();
        ShakeLogoView shakeLogoView = view != null ? (ShakeLogoView) view.findViewById(R.id.shake_sdk_logoview) : null;
        if (getResources().getConfiguration().orientation == 2) {
            if (shakeLogoView == null) {
                return;
            }
            shakeLogoView.setVisibility(8);
        } else {
            if (shakeLogoView == null) {
                return;
            }
            shakeLogoView.setVisibility(0);
        }
    }

    private final void o() {
        View view = getView();
        ImageButton imageButton = view != null ? (ImageButton) view.findViewById(R.id.shake_sdk_submit_button) : null;
        if (imageButton != null) {
            AbstractC2800v1.a(imageButton, new W0(this, 0));
        }
        View view2 = getView();
        ImageButton imageButton2 = view2 != null ? (ImageButton) view2.findViewById(R.id.shake_sdk_close_button) : null;
        if (imageButton2 != null) {
            AbstractC2800v1.a(imageButton2, new W0(this, 1));
        }
    }

    private final void p() {
        Resources resources;
        androidx.fragment.app.N activity = getActivity();
        int[] intArray = (activity == null || (resources = activity.getResources()) == null) ? null : resources.getIntArray(R.array.shake_sdk_palette);
        View view = getView();
        PaletteView paletteView = view != null ? (PaletteView) view.findViewById(R.id.shake_sdk_palette_view) : null;
        this.paletteView = paletteView;
        if (paletteView != null) {
            paletteView.setPaletteListener(new h());
        }
        PaletteView paletteView2 = this.paletteView;
        if (paletteView2 != null) {
            paletteView2.setPaletteColors(intArray);
        }
    }

    private final void q() {
        View view = getView();
        this.barButtons = view != null ? view.findViewById(R.id.shake_sdk_buttons_bar) : null;
        View view2 = getView();
        ImageView imageView = view2 != null ? (ImageView) view2.findViewById(R.id.shake_sdk_tools_draw) : null;
        this.draw = imageView;
        if (imageView != null) {
            AbstractC2800v1.a(imageView, new W0(this, 2));
        }
        View view3 = getView();
        ImageView imageView2 = view3 != null ? (ImageView) view3.findViewById(R.id.shake_sdk_tools_blur) : null;
        this.blur = imageView2;
        if (imageView2 != null) {
            AbstractC2800v1.a(imageView2, new W0(this, 3));
        }
        View view4 = getView();
        ImageView imageView3 = view4 != null ? (ImageView) view4.findViewById(R.id.shake_sdk_tools_clear) : null;
        this.reset = imageView3;
        if (imageView3 != null) {
            AbstractC2800v1.a(imageView3, new W0(this, 4));
        }
        View view5 = getView();
        ImageView imageView4 = view5 != null ? (ImageView) view5.findViewById(R.id.shake_sdk_tools_palette) : null;
        this.palette = imageView4;
        if (imageView4 != null) {
            AbstractC2800v1.a(imageView4, new W0(this, 5));
        }
    }

    @Override // androidx.fragment.app.I, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.d(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        n();
    }

    @Override // androidx.fragment.app.I
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        r3 r3Var = r3.f41022a;
        androidx.fragment.app.N requireActivity = requireActivity();
        Intrinsics.c(requireActivity, "requireActivity()");
        r3Var.a(requireActivity);
    }

    @Override // androidx.fragment.app.I
    public void onDestroyView() {
        PaletteView paletteView = this.paletteView;
        if (paletteView != null) {
            paletteView.setPaletteListener(null);
        }
        super.onDestroyView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.shakebugs.shake.internal.AbstractC2795u, androidx.fragment.app.I
    public void onViewCreated(View view, Bundle savedInstanceState) {
        androidx.lifecycle.J b7;
        ArrayList b8;
        Intrinsics.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        o();
        m();
        p();
        q();
        n();
        l();
        a(this.draw);
        Bundle arguments = getArguments();
        Attachment attachment = null;
        String string = arguments != null ? arguments.getString("attachmentId") : null;
        androidx.lifecycle.m0 m0Var = this.newTicketStore;
        androidx.lifecycle.l0 l0Var = m0Var != null ? new androidx.lifecycle.l0(m0Var, ta.f41217a.d(new ShakeReport(null, false, null, null, null, null, null, null, null, null, null, null, null, 0, BitmapDescriptorFactory.HUE_RED, 0, BitmapDescriptorFactory.HUE_RED, false, 0L, 0.0d, 0.0d, 0L, 0L, 0, 0, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, -1, 511, null))) : null;
        z4 z4Var = l0Var != null ? (z4) l0Var.b(z4.class) : null;
        this.newTicketViewModel = z4Var;
        if (z4Var != null && (b8 = z4Var.b()) != null) {
            Iterator it = b8.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((Attachment) next).getId(), string)) {
                    attachment = next;
                    break;
                }
            }
            attachment = attachment;
        }
        Attachment attachment2 = attachment;
        m9 factory = ta.f41217a.b();
        Intrinsics.d(factory, "factory");
        androidx.lifecycle.m0 store = getViewModelStore();
        AbstractC4845c defaultCreationExtras = getDefaultViewModelCreationExtras();
        Intrinsics.d(store, "store");
        Intrinsics.d(defaultCreationExtras, "defaultCreationExtras");
        Em.X x10 = new Em.X(store, factory, defaultCreationExtras);
        InterfaceC0848d D10 = A2.k.D(l9.class);
        String u = D10.u();
        if (u == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        l9 l9Var = (l9) x10.h(D10, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(u));
        this.viewModel = l9Var;
        androidx.lifecycle.J a2 = l9Var.a();
        if (a2 != null) {
            a2.observe(getViewLifecycleOwner(), new I(22, new E0(1, this, k9.class, "loadAttachment", "loadAttachment(Lcom/shakebugs/shake/internal/domain/models/Attachment;)V", 0, 9)));
        }
        l9 l9Var2 = this.viewModel;
        if (l9Var2 != null && (b7 = l9Var2.b()) != null) {
            b7.observe(getViewLifecycleOwner(), new I(23, new E0(1, this, k9.class, "loadPaletteColor", "loadPaletteColor(Ljava/lang/Integer;)V", 0, 10)));
        }
        l9 l9Var3 = this.viewModel;
        if (l9Var3 != null) {
            l9Var3.a(attachment2);
        }
    }

    public static final class h implements PaletteView.i {
        public h() {
        }

        @Override // com.shakebugs.shake.internal.view.PaletteView.i
        public void a(boolean z5) {
            if (z5) {
                return;
            }
            View view = k9.this.barButtons;
            if (view != null) {
                view.setVisibility(0);
            }
            k9.this.i();
        }

        @Override // com.shakebugs.shake.internal.view.PaletteView.i
        public void a(int i10, int i11) {
            InkView inkView = k9.this.inkView;
            if (inkView != null) {
                inkView.setColor(i11);
            }
            ImageView imageView = k9.this.draw;
            if (imageView != null) {
                imageView.callOnClick();
            }
            l9 l9Var = k9.this.viewModel;
            if (l9Var != null) {
                l9Var.a(i10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(Function1 tmp0, Object obj) {
        Intrinsics.d(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final Bitmap f() {
        View view = getView();
        ViewGroup viewGroup = view != null ? (ViewGroup) view.findViewById(R.id.shake_sdk_screenshot_container) : null;
        Bitmap createBitmap = Bitmap.createBitmap(viewGroup != null ? viewGroup.getWidth() : 0, viewGroup != null ? viewGroup.getHeight() : 0, Bitmap.Config.ARGB_8888);
        Intrinsics.c(createBitmap, "createBitmap(viewWidth, … Bitmap.Config.ARGB_8888)");
        if (viewGroup != null) {
            viewGroup.draw(new Canvas(createBitmap));
        }
        Rect a2 = ua.a((View) this.blurView, viewGroup);
        int i10 = a2.left;
        int i11 = a2.top;
        Bitmap createBitmap2 = Bitmap.createBitmap(createBitmap, i10, i11, a2.right - i10, a2.bottom - i11);
        Intrinsics.c(createBitmap2, "createBitmap(viewBitmap, x, y, width, height)");
        createBitmap.recycle();
        return createBitmap2;
    }

    private final Animator g() {
        Animator loadAnimator = AnimatorInflater.loadAnimator(getActivity(), R.animator.shake_sdk_fade_in);
        loadAnimator.setDuration(100L);
        loadAnimator.setTarget(this.barButtons);
        return loadAnimator;
    }

    private final Animator h() {
        Animator loadAnimator = AnimatorInflater.loadAnimator(getActivity(), R.animator.shake_sdk_fade_out);
        loadAnimator.setDuration(100L);
        loadAnimator.addListener(new b());
        loadAnimator.setTarget(this.barButtons);
        return loadAnimator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        Animator animator;
        Animator animator2 = this.fadeInAnimator;
        if (animator2 == null || animator2.isRunning() || (animator = this.fadeInAnimator) == null) {
            return;
        }
        animator.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        Animator animator;
        Animator animator2 = this.fadeOutAnimator;
        if (animator2 == null || animator2.isRunning() || (animator = this.fadeOutAnimator) == null) {
            return;
        }
        animator.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        InkView inkView = this.inkView;
        ArrayList<CanvasElement> drawings = inkView != null ? inkView.getDrawings() : null;
        if (drawings == null) {
            drawings = new ArrayList<>();
        }
        BlurImageView blurImageView = this.blurView;
        ArrayList<CanvasElement> blurs = blurImageView != null ? blurImageView.getBlurs() : null;
        if (blurs == null) {
            blurs = new ArrayList<>();
        }
        Bitmap f6 = f();
        l9 l9Var = this.viewModel;
        if (l9Var != null) {
            l9Var.a(drawings, blurs);
        }
        l9 l9Var2 = this.viewModel;
        if (l9Var2 != null) {
            l9Var2.a(f6);
        }
        z4 z4Var = this.newTicketViewModel;
        if (z4Var != null) {
            z4Var.a();
        }
    }

    private final void l() {
        this.fadeInAnimator = g();
        this.fadeOutAnimator = h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(Function1 tmp0, Object obj) {
        Intrinsics.d(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean a(k9 this$0, View view, MotionEvent motionEvent) {
        PaletteView paletteView;
        Intrinsics.d(this$0, "this$0");
        PaletteView paletteView2 = this$0.paletteView;
        if (paletteView2 == null || paletteView2.getVisibility() != 0 || (paletteView = this$0.paletteView) == null) {
            return false;
        }
        paletteView.c();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Attachment attachment) {
        InterfaceC1349x viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.c(viewLifecycleOwner, "viewLifecycleOwner");
        dl.J.x(androidx.lifecycle.g0.d(viewLifecycleOwner), null, null, new Qg.g(attachment, this, null, 13), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Integer colorIndex) {
        PaletteView paletteView = this.paletteView;
        if (paletteView == null) {
            return;
        }
        paletteView.setSelectedIndex(colorIndex != null ? colorIndex.intValue() : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(ImageView toggledButton) {
        Iterator it = CollectionsKt.H(CollectionsKt.z(this.draw, this.blur)).iterator();
        while (it.hasNext()) {
            ImageView imageView = (ImageView) it.next();
            if (imageView == toggledButton) {
                InkView inkView = this.inkView;
                imageView.setColorFilter(inkView != null ? inkView.getColor() : 0);
            } else {
                C2773o0 c2773o0 = C2773o0.f40882a;
                ShakeThemeLoader c2 = c();
                imageView.setColorFilter(C2773o0.a(c2773o0, c2 != null ? c2.getSecondaryTextColor() : 0, 0, 2, null), PorterDuff.Mode.SRC_IN);
            }
        }
    }
}
