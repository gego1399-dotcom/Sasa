package tg;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* renamed from: tg.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class HandlerC4884b extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f55190a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4885c f55191b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC4884b(C4885c c4885c, Looper looper, boolean z5) {
        super(looper);
        this.f55191b = c4885c;
        this.f55190a = z5;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        this.f55191b.f55202i.success(Boolean.valueOf(this.f55190a));
    }
}
