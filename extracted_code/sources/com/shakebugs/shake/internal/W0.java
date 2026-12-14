package com.shakebugs.shake.internal;

import android.view.View;
import android.widget.ImageView;
import com.shakebugs.shake.internal.view.BlurImageView;
import com.shakebugs.shake.internal.view.InkView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class W0 extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f40251c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k9 f40252d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ W0(k9 k9Var, int i10) {
        super(1);
        this.f40251c = i10;
        this.f40252d = k9Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ImageView imageView;
        BlurImageView blurImageView;
        switch (this.f40251c) {
            case 0:
                View it = (View) obj;
                Intrinsics.d(it, "it");
                k9 k9Var = this.f40252d;
                k9Var.k();
                k9Var.d();
                break;
            case 1:
                View it2 = (View) obj;
                Intrinsics.d(it2, "it");
                this.f40252d.d();
                break;
            case 2:
                View it3 = (View) obj;
                Intrinsics.d(it3, "it");
                d4.a("'Draw' pressed");
                k9 k9Var2 = this.f40252d;
                InkView inkView = k9Var2.inkView;
                if (inkView != null) {
                    inkView.setDrawingEnabled(true);
                }
                k9Var2.a(k9Var2.draw);
                break;
            case 3:
                View it4 = (View) obj;
                Intrinsics.d(it4, "it");
                d4.a("'Blur' pressed");
                k9 k9Var3 = this.f40252d;
                InkView inkView2 = k9Var3.inkView;
                if (inkView2 != null) {
                    inkView2.setDrawingEnabled(false);
                }
                imageView = k9Var3.blur;
                k9Var3.a(imageView);
                break;
            case 4:
                View it5 = (View) obj;
                Intrinsics.d(it5, "it");
                d4.a("'Clear' pressed");
                k9 k9Var4 = this.f40252d;
                InkView inkView3 = k9Var4.inkView;
                if (inkView3 != null) {
                    inkView3.a();
                }
                blurImageView = k9Var4.blurView;
                if (blurImageView != null) {
                    blurImageView.a();
                }
                break;
            default:
                View it6 = (View) obj;
                Intrinsics.d(it6, "it");
                d4.a("'Palette' pressed");
                k9 k9Var5 = this.f40252d;
                ImageView imageView2 = k9Var5.palette;
                if (imageView2 != null) {
                    imageView2.setEnabled(false);
                }
                k9Var5.j();
                break;
        }
        return Unit.INSTANCE;
    }
}
