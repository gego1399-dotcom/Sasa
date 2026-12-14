package com.braze.storage;

import A.B;
import Rh.C;
import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.support.BrazeLogger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class b2 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f25142a;

    /* renamed from: b, reason: collision with root package name */
    public final String f25143b;

    /* renamed from: c, reason: collision with root package name */
    public final String f25144c;

    /* renamed from: d, reason: collision with root package name */
    public final c2 f25145d;

    public b2(Context context, String str, String str2) {
        Intrinsics.d(context, "context");
        this.f25142a = context;
        this.f25143b = str;
        this.f25144c = str2;
        this.f25145d = new c2(context, str, str2);
    }

    public final String a() {
        return String.valueOf(this.f25145d.readData(DataStoreKey.SDK_AUTH, ""));
    }

    public final void b(String str) {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new V5.b(str, 21), 6, (Object) null);
        c2 c2Var = this.f25145d;
        DataStoreKey dataStoreKey = DataStoreKey.SDK_AUTH;
        if (str == null) {
            str = "";
        }
        c2Var.writeData(dataStoreKey, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b2)) {
            return false;
        }
        b2 b2Var = (b2) obj;
        return Intrinsics.areEqual(this.f25142a, b2Var.f25142a) && Intrinsics.areEqual(this.f25143b, b2Var.f25143b) && Intrinsics.areEqual(this.f25144c, b2Var.f25144c);
    }

    public final int hashCode() {
        int hashCode = this.f25142a.hashCode() * 31;
        String str = this.f25143b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f25144c;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        Context context = this.f25142a;
        String str = this.f25143b;
        String str2 = this.f25144c;
        StringBuilder sb2 = new StringBuilder("SdkAuthenticationCache(context=");
        sb2.append(context);
        sb2.append(", userId=");
        sb2.append(str);
        sb2.append(", apiKey=");
        return B.q(sb2, str2, ")");
    }

    public static final String a(String str) {
        return C.p("Setting signature to: ", str);
    }
}
