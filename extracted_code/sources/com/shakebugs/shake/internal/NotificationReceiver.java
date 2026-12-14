package com.shakebugs.shake.internal;

import E1.C0280u;
import android.app.NotificationManager;
import android.app.RemoteInput;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.shakebugs.shake.R;
import com.shakebugs.shake.chat.ChatNotification;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.Metadata;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/shakebugs/shake/internal/NotificationReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Lcom/shakebugs/shake/internal/n7;", "a", "Lcom/shakebugs/shake/internal/n7;", "sendChatMessageUseCase", "Ldl/G;", "b", "Ldl/G;", "coroutineScope", "shake_productionRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class NotificationReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final n7 sendChatMessageUseCase = t7.I();

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final dl.G coroutineScope;

    public NotificationReceiver() {
        C4061e c4061e = dl.W.f42970a;
        this.coroutineScope = dl.J.b(ExecutorC4060d.f50774b);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String stringExtra;
        Bundle resultsFromIntent;
        String string;
        C0280u c0280u;
        if (intent == null || (stringExtra = intent.getStringExtra(ChatNotification.ID)) == null || (resultsFromIntent = RemoteInput.getResultsFromIntent(intent)) == null || (string = resultsFromIntent.getString("key_text_reply")) == null) {
            return;
        }
        dl.J.x(this.coroutineScope, null, null, new A(stringExtra, string, this, null), 3);
        if (context != null) {
            c0280u = new C0280u(context, context.getString(R.string.shake_sdk_chat_notifications_channel_id));
            c0280u.f3731A.icon = R.drawable.shake_sdk_ic_notification_chat_message;
            c0280u.f3737e = C0280u.c(context.getString(R.string.shake_sdk_notification_reply_title));
            c0280u.f3753x = 3000L;
        } else {
            c0280u = null;
        }
        Object systemService = context != null ? context.getSystemService(RemoteMessageConst.NOTIFICATION) : null;
        NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
        if (notificationManager != null) {
            notificationManager.notify(context.getString(R.string.shake_sdk_chat_notifications_channel_id), stringExtra.hashCode(), c0280u != null ? c0280u.b() : null);
        }
    }
}
