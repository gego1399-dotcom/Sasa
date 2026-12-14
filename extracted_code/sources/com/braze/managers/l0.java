package com.braze.managers;

import B5.C0182h;
import B5.K;
import B5.Y;
import Rh.C;
import android.content.Context;
import com.braze.support.BrazeLogger;
import com.braze.support.ReflectionUtils;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class l0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f24729a;

    /* renamed from: b, reason: collision with root package name */
    public final q0 f24730b;

    /* renamed from: c, reason: collision with root package name */
    public final Lazy f24731c;

    /* renamed from: d, reason: collision with root package name */
    public final Lazy f24732d;

    public l0(Context context, q0 registrationDataProvider) {
        Intrinsics.d(context, "context");
        Intrinsics.d(registrationDataProvider, "registrationDataProvider");
        this.f24729a = context;
        this.f24730b = registrationDataProvider;
        this.f24731c = LazyKt.lazy(new M5.s(1));
        this.f24732d = LazyKt.lazy(new M5.s(2));
    }

    public static final String b(String str) {
        return C.p("Automatically obtained Firebase Cloud Messaging push token: ", str);
    }

    public static final boolean c() {
        return ReflectionUtils.doesMethodExist("com.google.firebase.iid.FirebaseInstanceId", "getToken", String.class, String.class);
    }

    public static final boolean d() {
        return ReflectionUtils.doesMethodExist("com.google.firebase.messaging.FirebaseMessaging", "getToken", new Class[0]);
    }

    public static final String e() {
        return "Failed to register for Firebase Cloud Messaging";
    }

    public static final String f() {
        return "Firebase Cloud Messaging 'InstanceId' object could not be invoked. Not registering for Firebase Cloud Messaging.";
    }

    public static final String g() {
        return "Firebase Cloud Messaging 'FirebaseInstanceId.getInstance().getToken()' method could not obtained. Not registering for Firebase Cloud Messaging.";
    }

    public static final String h() {
        return "Could not invoke 'getToken()' Not registering for Firebase Cloud Messaging.";
    }

    public static final String i() {
        return "Failed to get push token via instance id";
    }

    public static final String j() {
        return "Firebase Cloud Messaging 'getInstance' method could not obtained. Not registering for Firebase Cloud Messaging.";
    }

    public static final String k() {
        return "Could not call 'getInstance' method. Not registering for Firebase Cloud Messaging.";
    }

    public final void a(String firebaseSenderId) {
        Intrinsics.d(firebaseSenderId, "firebaseSenderId");
        try {
            if (((Boolean) this.f24732d.getValue()).booleanValue()) {
                FirebaseMessaging.getInstance().getToken().c(new K(10, this));
            } else if (((Boolean) this.f24731c.getValue()).booleanValue()) {
                c(firebaseSenderId);
            }
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new M5.s(0), 4, (Object) null);
        }
    }

    public static final String d(String str) {
        return C.p("Registering for Firebase Cloud Messaging token using sender id: ", str);
    }

    public final void c(String str) {
        l0 l0Var;
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.Priority priority = BrazeLogger.Priority.f25328V;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, (Function0) new M5.m(str, 6), 6, (Object) null);
        try {
            Method methodQuietly = ReflectionUtils.getMethodQuietly("com.google.firebase.iid.FirebaseInstanceId", "getInstance", (Class<?>[]) new Class[0]);
            if (methodQuietly == null) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.h(23), 7, (Object) null);
                return;
            }
            Pair<Boolean, Object> invokeMethodQuietly = ReflectionUtils.invokeMethodQuietly(null, methodQuietly, new Object[0]);
            if (!invokeMethodQuietly.getFirst().booleanValue()) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.h(24), 7, (Object) null);
                return;
            }
            Object second = invokeMethodQuietly.getSecond();
            if (second == null) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.h(19), 7, (Object) null);
                return;
            }
            Method methodQuietly2 = ReflectionUtils.getMethodQuietly(second.getClass(), "getToken", (Class<?>[]) new Class[]{String.class, String.class});
            if (methodQuietly2 == null) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.h(20), 7, (Object) null);
                return;
            }
            Pair<Boolean, Object> invokeMethodQuietly2 = ReflectionUtils.invokeMethodQuietly(second, methodQuietly2, str, FirebaseMessaging.INSTANCE_ID_SCOPE);
            if (!invokeMethodQuietly2.getFirst().booleanValue()) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.h(21), 7, (Object) null);
                return;
            }
            Object second2 = invokeMethodQuietly2.getSecond();
            if (second2 instanceof String) {
                l0Var = this;
                try {
                    BrazeLogger.brazelog$default(brazeLogger, (Object) l0Var, priority, (Throwable) null, false, (Function0) new M5.m((String) second2, 5), 6, (Object) null);
                    ((z0) l0Var.f24730b).a((String) second2);
                } catch (Exception e10) {
                    e = e10;
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) l0Var, BrazeLogger.Priority.f25326E, (Throwable) e, false, (Function0) new M5.h(22), 4, (Object) null);
                }
            }
        } catch (Exception e11) {
            e = e11;
            l0Var = this;
        }
    }

    public static final void a(l0 l0Var, Task task) {
        Intrinsics.d(task, "task");
        if (!task.m()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) l0Var, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new Y(6, task), 6, (Object) null);
            return;
        }
        String str = (String) task.j();
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) l0Var, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new C0182h(str, 11), 6, (Object) null);
        ((z0) l0Var.f24730b).a(str);
    }

    public static final String b() {
        return "Firebase Cloud Messaging requires the Google Play Store to be installed.";
    }

    public static final String a(Task task) {
        return "Fetching registration token failed using FirebaseMessaging instance with default Firebase installation with exception " + task.i();
    }

    public final boolean a() {
        if (com.braze.support.o.b(this.f24729a)) {
            return ((Boolean) this.f24732d.getValue()).booleanValue() || ((Boolean) this.f24731c.getValue()).booleanValue();
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new H5.f(29), 6, (Object) null);
        return false;
    }

    public static final String a(Object obj) {
        return C.m(obj, "Automatically obtained Firebase Cloud Messaging token: ");
    }
}
