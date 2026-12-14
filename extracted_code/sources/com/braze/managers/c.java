package com.braze.managers;

import B.I;
import Rh.C;
import android.content.Context;
import com.amazon.device.messaging.ADM;
import com.braze.support.BrazeLogger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: c, reason: collision with root package name */
    public static final b f24629c = new b();

    /* renamed from: a, reason: collision with root package name */
    public final Context f24630a;

    /* renamed from: b, reason: collision with root package name */
    public final q0 f24631b;

    public c(Context context, q0 admRegistrationDataProvider) {
        Intrinsics.d(context, "context");
        Intrinsics.d(admRegistrationDataProvider, "admRegistrationDataProvider");
        this.f24630a = context;
        this.f24631b = admRegistrationDataProvider;
    }

    public static final String b() {
        return "Registering with ADM server...";
    }

    public final void a() {
        if (((z0) this.f24631b).b() != null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25327I, (Throwable) null, false, (Function0) new I(13, this), 6, (Object) null);
            z0 z0Var = (z0) this.f24631b;
            z0Var.a(z0Var.b());
        } else {
            ADM adm = new ADM(this.f24630a);
            if (adm.isSupported()) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25327I, (Throwable) null, false, (Function0) new J5.c(22), 6, (Object) null);
                adm.startRegister();
            }
        }
    }

    public static final String a(c cVar) {
        return C.p("The device is already registered with the ADM server and is eligible to receive ADM messages.ADM registration id: ", ((z0) cVar.f24631b).b());
    }
}
