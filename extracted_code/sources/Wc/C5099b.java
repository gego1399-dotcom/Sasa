package wc;

import Fb.c;
import Fb.i;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import androidx.activity.result.IntentSenderRequest;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.wallet.PaymentData;
import j.C3899a;
import kotlin.jvm.internal.Intrinsics;
import tc.C4881q;
import uc.AbstractC4918a;

/* renamed from: wc.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5099b extends j.b {

    /* renamed from: a, reason: collision with root package name */
    public Status f57011a;

    /* renamed from: b, reason: collision with root package name */
    public PendingIntent f57012b;

    @Override // j.b
    public final Intent createIntent(Context context, Object obj) {
        PendingIntent pendingIntent = this.f57012b;
        Intrinsics.d(pendingIntent, "pendingIntent");
        IntentSender intentSender = pendingIntent.getIntentSender();
        Intrinsics.c(intentSender, "getIntentSender(...)");
        return new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", new IntentSenderRequest(intentSender, null, 0, 0));
    }

    @Override // j.b
    public final C3899a getSynchronousResult(Context context, Object obj) {
        C5098a c5098a;
        C5098a c5098a2;
        Task task = (Task) obj;
        if (!task.l()) {
            throw new IllegalArgumentException("The task has to be executed before using this API to resolve its result.");
        }
        Exception i10 = task.i();
        if (i10 instanceof c) {
            this.f57011a = ((c) i10).f5104a;
            if (i10 instanceof i) {
                this.f57012b = ((i) i10).f5104a.f28745c;
            }
        }
        if (this.f57012b != null) {
            return null;
        }
        if (task.m()) {
            c5098a2 = new C5098a(task.j(), Status.RESULT_SUCCESS);
        } else {
            if (((C4881q) task).f55170d) {
                c5098a = new C5098a(null, new Status(16, "The task has been canceled.", null, null));
            } else {
                Status status = this.f57011a;
                if (status != null) {
                    c5098a2 = new C5098a(null, status);
                } else {
                    c5098a = new C5098a(null, Status.RESULT_INTERNAL_ERROR);
                }
            }
            c5098a2 = c5098a;
        }
        return new C3899a(c5098a2);
    }

    @Override // j.b
    public final Object parseResult(int i10, Intent intent) {
        if (i10 != 1) {
            if (i10 != -1) {
                return i10 != 0 ? new C5098a(null, Status.RESULT_INTERNAL_ERROR) : new C5098a(null, Status.RESULT_CANCELED);
            }
            PaymentData f6 = intent != null ? PaymentData.f(intent) : null;
            return f6 != null ? new C5098a(f6, Status.RESULT_SUCCESS) : new C5098a(null, Status.RESULT_INTERNAL_ERROR);
        }
        Status a2 = AbstractC4918a.a(intent);
        if (a2 == null) {
            a2 = Status.RESULT_INTERNAL_ERROR;
        }
        return new C5098a(null, a2);
    }
}
