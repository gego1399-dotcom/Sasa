package Na;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.webkit.WebView;

/* loaded from: classes3.dex */
public final class X extends WebView {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10634a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ X(Context context, int i10) {
        super(context);
        this.f10634a = i10;
    }

    @Override // android.webkit.WebView
    public void destroy() {
        switch (this.f10634a) {
            case 2:
                stopLoading();
                clearHistory();
                onPause();
                removeAllViews();
                super.destroy();
                break;
            default:
                super.destroy();
                break;
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.f10634a) {
            case 1:
                super.onTouchEvent(motionEvent);
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public void onWindowFocusChanged(boolean z5) {
        switch (this.f10634a) {
            case 0:
                try {
                    super.onWindowFocusChanged(z5);
                    break;
                } catch (NullPointerException unused) {
                    return;
                }
            default:
                super.onWindowFocusChanged(z5);
                break;
        }
    }

    @Override // android.view.View
    public boolean performClick() {
        switch (this.f10634a) {
            case 1:
                super.performClick();
                return false;
            default:
                return super.performClick();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ X(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10634a = 1;
    }
}
