package androidx.room;

import android.os.IInterface;
import android.os.RemoteCallbackList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.room.q, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RemoteCallbackListC1412q extends RemoteCallbackList {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MultiInstanceInvalidationService f22500a;

    public RemoteCallbackListC1412q(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f22500a = multiInstanceInvalidationService;
    }

    @Override // android.os.RemoteCallbackList
    public final void onCallbackDied(IInterface iInterface, Object cookie) {
        InterfaceC1401f callback = (InterfaceC1401f) iInterface;
        Intrinsics.d(callback, "callback");
        Intrinsics.d(cookie, "cookie");
        this.f22500a.f22383b.remove((Integer) cookie);
    }
}
