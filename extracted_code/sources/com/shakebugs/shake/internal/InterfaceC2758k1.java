package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.data.db.models.DbChatMessage;
import com.shakebugs.shake.internal.data.db.models.DbTicket;
import com.shakebugs.shake.internal.data.db.models.DbUser;
import com.shakebugs.shake.internal.domain.models.ActivityEvent;
import com.shakebugs.shake.internal.domain.models.LogEvent;
import com.shakebugs.shake.internal.domain.models.NetworkRequest;
import com.shakebugs.shake.internal.domain.models.NotificationEventResource;
import com.shakebugs.shake.internal.domain.models.SystemEvent;
import com.shakebugs.shake.internal.domain.models.TouchEvent;
import gl.InterfaceC3447i;
import java.util.List;

/* renamed from: com.shakebugs.shake.internal.k1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public interface InterfaceC2758k1 {
    InterfaceC3447i a();

    InterfaceC3447i a(String str);

    void a(DbChatMessage dbChatMessage);

    void a(DbUser dbUser);

    void a(ActivityEvent activityEvent);

    void a(LogEvent logEvent);

    void a(NetworkRequest networkRequest);

    void a(NotificationEventResource notificationEventResource);

    void a(SystemEvent systemEvent);

    void a(TouchEvent touchEvent);

    void a(String str, DbChatMessage dbChatMessage);

    void a(String str, String str2);

    void a(String str, boolean z5);

    void a(List list);

    InterfaceC3447i b();

    InterfaceC3447i b(String str);

    void b(List list);

    DbChatMessage c(String str);

    InterfaceC3447i c();

    void c(List list);

    InterfaceC3447i d();

    List d(String str);

    void d(List list);

    DbTicket e(String str);

    List e();

    DbUser f();

    void f(String str);

    List g();

    List h();

    List i();

    List j();

    void k();

    List l();

    List m();

    void n();

    void o();

    void p();

    List q();

    List r();

    List s();

    void t();
}
