package com.shakebugs.shake.internal;

import android.animation.ValueAnimator;
import android.widget.TextView;
import androidx.recyclerview.widget.AbstractC1388s0;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class y9 extends AbstractC1388s0 {

    /* renamed from: e, reason: collision with root package name */
    public static final a f41461e = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final TextView f41462a;

    /* renamed from: b, reason: collision with root package name */
    private final int f41463b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f41464c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f41465d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ y9(TextView textView, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(textView, (i11 & 2) != 0 ? 130 : i10);
    }

    private final void a() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(BitmapDescriptorFactory.HUE_RED, 1.0f);
        ofFloat.setDuration(250L);
        ofFloat.addUpdateListener(new P2(this, 1));
        ofFloat.start();
    }

    private final void b() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, BitmapDescriptorFactory.HUE_RED);
        ofFloat.setDuration(250L);
        ofFloat.addUpdateListener(new P2(this, 0));
        ofFloat.start();
    }

    @Override // androidx.recyclerview.widget.AbstractC1388s0
    public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
        Intrinsics.d(recyclerView, "recyclerView");
        int computeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset() - this.f41463b;
        if (computeVerticalScrollOffset > 0 && !this.f41464c) {
            this.f41464c = true;
            this.f41465d = false;
            a();
        }
        if (computeVerticalScrollOffset > 0 || this.f41465d) {
            return;
        }
        this.f41464c = false;
        this.f41465d = true;
        b();
    }

    public y9(TextView textView, int i10) {
        this.f41462a = textView;
        this.f41463b = i10;
        this.f41465d = true;
        if (textView == null) {
            return;
        }
        textView.setAlpha(BitmapDescriptorFactory.HUE_RED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(y9 this$0, ValueAnimator it) {
        Intrinsics.d(this$0, "this$0");
        Intrinsics.d(it, "it");
        TextView textView = this$0.f41462a;
        if (textView == null) {
            return;
        }
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.b(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        textView.setAlpha(((Float) animatedValue).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(y9 this$0, ValueAnimator it) {
        Intrinsics.d(this$0, "this$0");
        Intrinsics.d(it, "it");
        TextView textView = this$0.f41462a;
        if (textView == null) {
            return;
        }
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.b(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        textView.setAlpha(((Float) animatedValue).floatValue());
    }
}
