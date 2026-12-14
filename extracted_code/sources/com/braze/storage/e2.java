package com.braze.storage;

import B5.C0191q;
import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.support.BrazeLogger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class e2 {

    /* renamed from: a, reason: collision with root package name */
    public final d2 f25171a;

    public e2(Context context) {
        Intrinsics.d(context, "context");
        this.f25171a = new d2(context);
    }

    public final boolean a() {
        return Intrinsics.areEqual(this.f25171a.readBoolean(DataStoreKey.SDK_ENABLEMENT, Boolean.FALSE), Boolean.TRUE);
    }

    public final void b(boolean z5) {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25327I, (Throwable) null, false, (Function0) new C0191q(z5, 5), 6, (Object) null);
        this.f25171a.writeData(DataStoreKey.SDK_ENABLEMENT, Boolean.valueOf(z5));
    }

    public static final String a(boolean z5) {
        return "Setting Braze SDK disabled to: " + z5;
    }
}
