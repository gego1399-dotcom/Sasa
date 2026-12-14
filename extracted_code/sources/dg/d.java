package Dg;

import com.shakebugs.shake.chat.UnreadChatMessagesListener;
import io.flutter.plugin.common.MethodChannel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class d implements UnreadChatMessagesListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f3556a;

    public d(e eVar) {
        this.f3556a = eVar;
    }

    @Override // com.shakebugs.shake.chat.UnreadChatMessagesListener
    public final void onUnreadMessagesCountChanged(int i10) {
        MethodChannel methodChannel = this.f3556a.f3559c;
        if (methodChannel != null) {
            methodChannel.a("onUnreadMessagesReceived", Integer.valueOf(i10), null);
        } else {
            Intrinsics.k("channel");
            throw null;
        }
    }
}
