package com.shakebugs.shake.ui;

import android.app.Activity;
import android.os.Bundle;
import com.shakebugs.shake.internal.C2737f0;
import com.shakebugs.shake.internal.domain.models.SystemEvent;
import com.shakebugs.shake.internal.t7;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/shakebugs/shake/ui/ChatLauncherActivity;", "Landroid/app/Activity;", "Landroid/os/Bundle;", "savedInstanceState", "", SystemEvent.STATE_APP_LAUNCHED, "Lcom/shakebugs/shake/internal/f0;", "a", "Lcom/shakebugs/shake/internal/f0;", "tapChatNotificationUseCase", "<init>", "()V", "shake_productionRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class ChatLauncherActivity extends Activity {

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C2737f0 tapChatNotificationUseCase = t7.W();

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C2737f0.a aVar = new C2737f0.a(getIntent());
        C2737f0 c2737f0 = this.tapChatNotificationUseCase;
        if (c2737f0 != null) {
            c2737f0.a(aVar);
        }
    }
}
