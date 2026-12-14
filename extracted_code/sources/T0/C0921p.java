package T0;

import android.view.MotionEvent;
import androidx.compose.ui.platform.AndroidComposeView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* renamed from: T0.p, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0921p extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f15433c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AndroidComposeView f15434d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MotionEvent f15435e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0921p(AndroidComposeView androidComposeView, MotionEvent motionEvent, int i10) {
        super(0);
        this.f15433c = i10;
        this.f15434d = androidComposeView;
        this.f15435e = motionEvent;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean dispatchGenericMotionEvent;
        boolean dispatchGenericMotionEvent2;
        switch (this.f15433c) {
            case 0:
                dispatchGenericMotionEvent = super/*android.view.View*/.dispatchGenericMotionEvent(this.f15435e);
                return Boolean.valueOf(dispatchGenericMotionEvent);
            default:
                dispatchGenericMotionEvent2 = super/*android.view.View*/.dispatchGenericMotionEvent(this.f15435e);
                return Boolean.valueOf(dispatchGenericMotionEvent2);
        }
    }
}
