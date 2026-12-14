package com.shakebugs.shake.internal;

import E1.C0276p;
import E1.C0277q;
import E1.C0280u;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.shakebugs.shake.R;
import com.shakebugs.shake.chat.ChatNotification;
import com.shakebugs.shake.ui.ChatLauncherActivity;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class o8 extends v8 {

    /* renamed from: b, reason: collision with root package name */
    private final Context f40903b;

    /* renamed from: c, reason: collision with root package name */
    private final ia f40904c;

    /* renamed from: d, reason: collision with root package name */
    private final String f40905d;

    /* renamed from: e, reason: collision with root package name */
    private final String f40906e;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final ChatNotification f40907a;

        public a(ChatNotification chatNotification) {
            Intrinsics.d(chatNotification, "chatNotification");
            this.f40907a = chatNotification;
        }

        public final ChatNotification a() {
            return this.f40907a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.f40907a, ((a) obj).f40907a);
        }

        public int hashCode() {
            return this.f40907a.hashCode();
        }

        public String toString() {
            return "Params(chatNotification=" + this.f40907a + ')';
        }
    }

    public o8(Context context, ia userRepository) {
        Intrinsics.d(context, "context");
        Intrinsics.d(userRepository, "userRepository");
        this.f40903b = context;
        this.f40904c = userRepository;
        String string = context.getString(R.string.shake_sdk_chat_notifications_channel_id);
        Intrinsics.c(string, "context.getString(R.stri…notifications_channel_id)");
        this.f40905d = string;
        String string2 = context.getString(R.string.shake_sdk_chat_notifications_channel_name);
        Intrinsics.c(string2, "context.getString(R.stri…tifications_channel_name)");
        this.f40906e = string2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(ChatNotification chatNotification) {
        Notification a2 = a(chatNotification);
        Object systemService = this.f40903b.getSystemService(RemoteMessageConst.NOTIFICATION);
        Intrinsics.b(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).notify(this.f40903b.getString(R.string.shake_sdk_chat_notifications_channel_id), chatNotification.getId().hashCode(), a2);
    }

    public final void a(a aVar) {
        dl.J.x(a(), null, null, new N1(this, aVar, null), 3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b3, code lost:
    
        if (dl.J.C(r8, r4, r0) == r1) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.shakebugs.shake.internal.v8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(com.shakebugs.shake.internal.o8.a r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.shakebugs.shake.internal.L1
            if (r0 == 0) goto L13
            r0 = r8
            com.shakebugs.shake.internal.L1 r0 = (com.shakebugs.shake.internal.L1) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            com.shakebugs.shake.internal.L1 r0 = new com.shakebugs.shake.internal.L1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f40142l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.n
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            kotlin.ResultKt.a(r8)
            goto Lb6
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L36:
            com.shakebugs.shake.chat.ChatNotification r7 = r0.f40141k
            com.shakebugs.shake.internal.o8 r2 = r0.f40140j
            kotlin.ResultKt.a(r8)
            goto L5e
        L3e:
            kotlin.ResultKt.a(r8)
            java.lang.String r8 = "Showing chat notification."
            com.shakebugs.shake.internal.d4.a(r8)
            if (r7 == 0) goto L4d
            com.shakebugs.shake.chat.ChatNotification r7 = r7.a()
            goto L4e
        L4d:
            r7 = r5
        L4e:
            com.shakebugs.shake.internal.ia r8 = r6.f40904c
            r0.f40140j = r6
            r0.f40141k = r7
            r0.n = r4
            java.lang.Object r8 = r8.d(r0)
            if (r8 != r1) goto L5d
            goto Lb5
        L5d:
            r2 = r6
        L5e:
            com.shakebugs.shake.internal.domain.models.User r8 = (com.shakebugs.shake.internal.domain.models.User) r8
            if (r8 == 0) goto L67
            java.lang.String r8 = r8.getUserId()
            goto L68
        L67:
            r8 = r5
        L68:
            if (r8 == 0) goto Lb9
            int r4 = r8.length()
            if (r4 != 0) goto L71
            goto Lb9
        L71:
            if (r7 == 0) goto L78
            java.lang.String r4 = r7.getUserId()
            goto L79
        L78:
            r4 = r5
        L79:
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r8)
            if (r8 != 0) goto L87
            java.lang.String r7 = "User is not recipient. Skipping chat notification."
            com.shakebugs.shake.internal.d4.a(r7)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L87:
            java.lang.String r8 = com.shakebugs.shake.internal.AbstractC2792t0.d()
            java.lang.String r4 = r7.getId()
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r4)
            if (r8 == 0) goto L9d
            java.lang.String r7 = "Chat screen is opened. Skipping chat notification."
            com.shakebugs.shake.internal.d4.a(r7)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L9d:
            r2.b()
            kl.e r8 = dl.W.f42970a
            el.c r8 = il.o.f47249a
            com.shakebugs.shake.internal.M1 r4 = new com.shakebugs.shake.internal.M1
            r4.<init>(r2, r7, r5)
            r0.f40140j = r5
            r0.f40141k = r5
            r0.n = r3
            java.lang.Object r7 = dl.J.C(r8, r4, r0)
            if (r7 != r1) goto Lb6
        Lb5:
            return r1
        Lb6:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        Lb9:
            java.lang.String r7 = "User is not registered. Skipping chat notification."
            com.shakebugs.shake.internal.d4.a(r7)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.o8.a(com.shakebugs.shake.internal.o8$a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void b() {
        NotificationChannel notificationChannel = new NotificationChannel(this.f40905d, this.f40906e, 3);
        notificationChannel.setShowBadge(false);
        notificationChannel.setImportance(4);
        Object systemService = this.f40903b.getSystemService(RemoteMessageConst.NOTIFICATION);
        Intrinsics.b(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).createNotificationChannel(notificationChannel);
    }

    private final Notification a(ChatNotification chatNotification) {
        Intent intent = new Intent(this.f40903b, (Class<?>) ChatLauncherActivity.class);
        intent.setFlags(65536);
        intent.putExtra(ChatNotification.ID, chatNotification.getId());
        intent.putExtra(ChatNotification.USER, chatNotification.getUserId());
        intent.putExtra("message", chatNotification.getMessage());
        intent.putExtra(ChatNotification.TITLE, chatNotification.getTitle());
        intent.setAction(String.valueOf(Math.random()));
        int i10 = Build.VERSION.SDK_INT;
        PendingIntent activity = PendingIntent.getActivity(this.f40903b, chatNotification.getId().hashCode(), intent, 67108864);
        Intent intent2 = new Intent(this.f40903b, (Class<?>) NotificationReceiver.class);
        intent2.putExtra(ChatNotification.ID, chatNotification.getId());
        E1.c0 c0Var = new E1.c0(new Bundle(), new HashSet());
        C0276p c0276p = new C0276p(R.drawable.shake_sdk_ic_invoke_report_icon, this.f40903b.getString(R.string.shake_sdk_direct_reply_label), PendingIntent.getBroadcast(this.f40903b, 0, intent2, i10 >= 31 ? 167772160 : 134217728));
        c0276p.f3716f = new ArrayList();
        c0276p.f3716f.add(c0Var);
        C0277q a2 = c0276p.a();
        h4 h4Var = h4.f40587a;
        Integer a10 = h4Var.a(this.f40903b, "com.shakebugs.chat_notification_icon");
        int intValue = a10 != null ? a10.intValue() : R.drawable.shake_sdk_ic_notification_chat_message;
        Integer a11 = h4Var.a(this.f40903b, "com.shakebugs.chat_notification_title");
        String string = this.f40903b.getString(a11 != null ? a11.intValue() : R.string.shake_sdk_notification_sender_name);
        E1.a0 a0Var = new E1.a0();
        a0Var.f3669a = string;
        a0Var.f3670b = null;
        a0Var.f3671c = null;
        a0Var.f3672d = "operatorId";
        a0Var.f3673e = false;
        a0Var.f3674f = false;
        E1.H a12 = a(this.f40903b, chatNotification.getId());
        if (a12 == null) {
            a12 = new E1.H(a0Var);
            a12.f3634d = chatNotification.getTitle();
            a12.f3635e = Boolean.TRUE;
        }
        C0280u c0280u = new C0280u(this.f40903b, this.f40905d);
        c0280u.f3739g = activity;
        c0280u.f3731A.icon = intValue;
        c0280u.f3742j = 1;
        E1.G g8 = new E1.G(chatNotification.getMessage(), System.currentTimeMillis(), a0Var);
        ArrayList arrayList = a12.f3631a;
        arrayList.add(g8);
        if (arrayList.size() > 25) {
            arrayList.remove(0);
        }
        c0280u.q(a12);
        c0280u.f3734b.add(a2);
        Notification b7 = c0280u.b();
        Intrinsics.c(b7, "notificationBuilder.build()");
        return b7;
    }

    private final E1.H a(Context context, String str) {
        StatusBarNotification statusBarNotification;
        Notification notification;
        Object systemService = context.getSystemService(RemoteMessageConst.NOTIFICATION);
        Intrinsics.b(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        StatusBarNotification[] activeNotifications = ((NotificationManager) systemService).getActiveNotifications();
        Intrinsics.c(activeNotifications, "context.getSystemService…     .activeNotifications");
        int length = activeNotifications.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                statusBarNotification = null;
                break;
            }
            statusBarNotification = activeNotifications[i10];
            if (statusBarNotification.getId() == str.hashCode()) {
                break;
            }
            i10++;
        }
        if (statusBarNotification != null && (notification = statusBarNotification.getNotification()) != null) {
            E1.N extractStyleFromNotification = E1.N.extractStyleFromNotification(notification);
            if (extractStyleFromNotification instanceof E1.H) {
                return (E1.H) extractStyleFromNotification;
            }
        }
        return null;
    }
}
