package Wc;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public final class o extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17916a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextView f17917b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f17918c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f17919d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f17920e;

    public o(q qVar, int i10, TextView textView, int i11, TextView textView2) {
        this.f17920e = qVar;
        this.f17916a = i10;
        this.f17917b = textView;
        this.f17918c = i11;
        this.f17919d = textView2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        AppCompatTextView appCompatTextView;
        int i10 = this.f17916a;
        q qVar = this.f17920e;
        qVar.n = i10;
        qVar.f17935l = null;
        TextView textView = this.f17917b;
        if (textView != null) {
            textView.setVisibility(4);
            if (this.f17918c == 1 && (appCompatTextView = qVar.f17939r) != null) {
                appCompatTextView.setText((CharSequence) null);
            }
        }
        TextView textView2 = this.f17919d;
        if (textView2 != null) {
            textView2.setTranslationY(BitmapDescriptorFactory.HUE_RED);
            textView2.setAlpha(1.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        TextView textView = this.f17919d;
        if (textView != null) {
            textView.setVisibility(0);
            textView.setAlpha(BitmapDescriptorFactory.HUE_RED);
        }
    }
}
