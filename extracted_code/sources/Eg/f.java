package eg;

import android.app.PendingIntent;
import android.content.IntentSender;
import androidx.activity.result.IntentSenderRequest;
import com.google.android.gms.tasks.OnSuccessListener;
import com.huawei.hms.flutter.map.constants.Param;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class f implements OnSuccessListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f44089a;

    public f(g gVar) {
        this.f44089a = gVar;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        PendingIntent pendingIntent = (PendingIntent) obj;
        g gVar = this.f44089a;
        try {
            Intrinsics.d(pendingIntent, "pendingIntent");
            IntentSender intentSender = pendingIntent.getIntentSender();
            Intrinsics.c(intentSender, "getIntentSender(...)");
            new IntentSenderRequest(intentSender, null, 0, 0);
            gVar.f44090a.startIntentSenderForResult(intentSender, 11012, null, 0, 0, 0);
        } catch (Exception e10) {
            e10.printStackTrace();
            gVar.f44091b.error(Param.ERROR, e10.getMessage(), e10);
        }
    }
}
