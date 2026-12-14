package com.shakebugs.shake.internal;

import android.app.NotificationManager;
import android.content.Context;
import android.service.notification.StatusBarNotification;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.shakebugs.shake.R;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.n0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2769n0 extends v8 {

    /* renamed from: b, reason: collision with root package name */
    private final Context f40854b;

    /* renamed from: com.shakebugs.shake.internal.n0$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final String f40855a;

        public a(String ticketId) {
            Intrinsics.d(ticketId, "ticketId");
            this.f40855a = ticketId;
        }

        public final String a() {
            return this.f40855a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.f40855a, ((a) obj).f40855a);
        }

        public int hashCode() {
            return this.f40855a.hashCode();
        }

        public String toString() {
            return Rh.C.s(new StringBuilder("Params(ticketId="), this.f40855a, ')');
        }
    }

    public C2769n0(Context context) {
        Intrinsics.d(context, "context");
        this.f40854b = context;
    }

    @Override // com.shakebugs.shake.internal.v8
    public Object a(a aVar, Continuation continuation) {
        String string = this.f40854b.getString(R.string.shake_sdk_chat_notifications_channel_id);
        Intrinsics.c(string, "context.getString(R.stri…notifications_channel_id)");
        Object systemService = this.f40854b.getSystemService(RemoteMessageConst.NOTIFICATION);
        Intrinsics.b(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        StatusBarNotification[] activeNotifications = notificationManager.getActiveNotifications();
        Intrinsics.c(activeNotifications, "notificationManager.activeNotifications");
        ArrayList arrayList = new ArrayList();
        for (StatusBarNotification statusBarNotification : activeNotifications) {
            int id2 = statusBarNotification.getId();
            String a2 = aVar != null ? aVar.a() : null;
            if (id2 == (a2 != null ? a2.hashCode() : 0)) {
                arrayList.add(statusBarNotification);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (Intrinsics.areEqual(((StatusBarNotification) next).getTag(), string)) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            notificationManager.cancel(string, ((StatusBarNotification) it2.next()).getId());
        }
        return Unit.INSTANCE;
    }
}
