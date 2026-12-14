package A5;

import com.google.android.gms.tasks.Task;
import com.incognia.Callback;
import com.incognia.RequestTokenWithStatus;
import java.util.Locale;
import kotlin.Pair;
import kotlin.collections.y;
import kotlin.jvm.internal.Intrinsics;
import tc.InterfaceC4870f;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements InterfaceC4870f, Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ io.flutter.plugin.common.a f641a;

    public void a(int i10) {
        this.f641a.success(Integer.valueOf(i10));
    }

    @Override // tc.InterfaceC4870f
    public void onComplete(Task task) {
        boolean m = task.m();
        io.flutter.plugin.common.a aVar = this.f641a;
        if (m) {
            aVar.success(task.j());
        } else {
            Exception i10 = task.i();
            aVar.error("firebase_crashlytics", i10 != null ? i10.getMessage() : "An unknown error occurred", null);
        }
    }

    @Override // com.incognia.Callback
    public void onCompleted(Object obj) {
        RequestTokenWithStatus requestTokenWithStatus = (RequestTokenWithStatus) obj;
        io.flutter.plugin.common.a aVar = this.f641a;
        if (requestTokenWithStatus == null) {
            aVar.error("Error", "Failed to generate request token", null);
            return;
        }
        Pair pair = new Pair("token", requestTokenWithStatus.getToken());
        String lowerCase = requestTokenWithStatus.getStatus().name().toLowerCase(Locale.ROOT);
        Intrinsics.c(lowerCase, "toLowerCase(...)");
        aVar.success(y.q(pair, new Pair("status", lowerCase)));
    }
}
