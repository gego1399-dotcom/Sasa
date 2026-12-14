package com.incognia.internal;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Process;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class aoW {

    /* renamed from: W, reason: collision with root package name */
    public final q8 f36908W;

    /* renamed from: b, reason: collision with root package name */
    public final Context f36909b;

    public aoW(Context context, q8 q8Var) {
        this.f36909b = context;
        this.f36908W = q8Var;
    }

    public final boolean b() {
        return CnH.b(CnH.f35271b, 23, 0, 2) ? ((AppOpsManager) this.f36909b.getSystemService("appops")).checkOpNoThrow("android:mock_location", Process.myUid(), this.f36909b.getPackageName()) == 0 : !Intrinsics.areEqual(this.f36908W.W("mock_location"), "0");
    }
}
