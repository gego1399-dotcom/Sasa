package com.braze.configuration;

import B5.C0182h;
import B5.Z;
import Rh.C;
import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.storage.o1;
import com.braze.support.BrazeLogger;
import com.braze.support.StringUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final o1 f24369a;

    public e(Context context) {
        Intrinsics.d(context, "context");
        this.f24369a = new o1(context);
    }

    public static final String c(String str) {
        return C.p("Offline user storage provider was given user ID longer than 997. Rejecting. User ID: ", str);
    }

    public final String a() {
        String readString = this.f24369a.readString(DataStoreKey.LAST_USER_ID, "");
        String str = readString != null ? readString : "";
        if (StringUtils.getByteSize(str) <= 997) {
            return str;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new C0182h(str, 7), 6, (Object) null);
        String truncateToByteLength = StringUtils.truncateToByteLength(str, 997);
        b(truncateToByteLength);
        return truncateToByteLength;
    }

    public final void b(String userId) {
        Intrinsics.d(userId, "userId");
        if (userId.length() == 0) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new E5.c(9), 6, (Object) null);
        } else if (StringUtils.getByteSize(userId) > 997) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new Z(userId, 14), 6, (Object) null);
        } else {
            this.f24369a.writeData(DataStoreKey.LAST_USER_ID, userId);
        }
    }

    public static final String a(String str) {
        return C.p("Stored user ID is longer than 997 bytes. Truncating. Original user ID: ", str);
    }

    public static final String b() {
        return "userId is empty in updateLastUserId. Rejecting.";
    }
}
