package i6;

import com.braze.BrazeUser;
import com.braze.events.IValueCallback;
import com.braze.ui.UserJavascriptInterfaceBase;
import com.checkout.components.wallet.GooglePayMediator;
import com.google.android.gms.tasks.Task;
import kotlin.jvm.functions.Function1;
import tc.InterfaceC4870f;

/* renamed from: i6.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3703e implements IValueCallback, InterfaceC4870f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1 f46972a;

    public /* synthetic */ C3703e(Function1 function1) {
        this.f46972a = function1;
    }

    @Override // tc.InterfaceC4870f
    public void onComplete(Task task) {
        GooglePayMediator.a(this.f46972a, task);
    }

    @Override // com.braze.events.IValueCallback
    public void onSuccess(Object obj) {
        UserJavascriptInterfaceBase.Companion.runOnUser$lambda$0(this.f46972a, (BrazeUser) obj);
    }
}
