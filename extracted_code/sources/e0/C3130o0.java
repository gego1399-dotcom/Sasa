package e0;

import android.window.OnBackInvokedCallback;
import kotlin.jvm.functions.Function0;

/* renamed from: e0.o0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3130o0 implements OnBackInvokedCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43712a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function0 f43713b;

    public /* synthetic */ C3130o0(int i10, Function0 function0) {
        this.f43712a = i10;
        this.f43713b = function0;
    }

    public final void onBackInvoked() {
        switch (this.f43712a) {
            case 0:
                this.f43713b.invoke();
                break;
            default:
                Function0 function0 = this.f43713b;
                if (function0 != null) {
                    function0.invoke();
                    break;
                }
                break;
        }
    }
}
