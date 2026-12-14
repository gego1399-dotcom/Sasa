package com.braze.managers;

import android.content.Context;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.enums.DataStoreKey;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class z0 implements q0 {

    /* renamed from: a, reason: collision with root package name */
    public final BrazeConfigurationProvider f24808a;

    /* renamed from: b, reason: collision with root package name */
    public final a1 f24809b;

    public z0(Context context, BrazeConfigurationProvider configurationProvider) {
        Intrinsics.d(context, "context");
        Intrinsics.d(configurationProvider, "configurationProvider");
        this.f24808a = configurationProvider;
        this.f24809b = new a1(context);
    }

    public static final String a(Integer num, int i10) {
        return "Stored push registration ID version code " + num + " does not match live version code " + i10 + ". Not returning saved registration ID.";
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0039, code lost:
    
        if (r0 != r2.intValue()) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x005a A[Catch: all -> 0x0013, TryCatch #0 {all -> 0x0013, blocks: (B:3:0x0001, B:5:0x000a, B:8:0x0050, B:10:0x005a, B:12:0x006f, B:16:0x0084, B:19:0x0016, B:21:0x0020, B:24:0x003b, B:27:0x0035), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized java.lang.String b() {
        /*
            r9 = this;
            monitor-enter(r9)
            com.braze.configuration.BrazeConfigurationProvider r0 = r9.f24808a     // Catch: java.lang.Throwable -> L13
            boolean r0 = r0.isFirebaseCloudMessagingRegistrationEnabled()     // Catch: java.lang.Throwable -> L13
            r8 = 0
            if (r0 != 0) goto L16
            com.braze.configuration.BrazeConfigurationProvider r0 = r9.f24808a     // Catch: java.lang.Throwable -> L13
            boolean r0 = r0.isAdmMessagingRegistrationEnabled()     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto L50
            goto L16
        L13:
            r0 = move-exception
            goto L8e
        L16:
            com.braze.managers.a1 r0 = r9.f24809b     // Catch: java.lang.Throwable -> L13
            com.braze.enums.DataStoreKey r2 = com.braze.enums.DataStoreKey.PUSH_REGISTRATION_VERSION_CODE     // Catch: java.lang.Throwable -> L13
            boolean r0 = r0.contains(r2)     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto L50
            com.braze.configuration.BrazeConfigurationProvider r0 = r9.f24808a     // Catch: java.lang.Throwable -> L13
            int r0 = r0.getVersionCode()     // Catch: java.lang.Throwable -> L13
            com.braze.managers.a1 r3 = r9.f24809b     // Catch: java.lang.Throwable -> L13
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L13
            java.lang.Integer r2 = r3.readInt(r2, r4)     // Catch: java.lang.Throwable -> L13
            if (r2 != 0) goto L35
            goto L3b
        L35:
            int r3 = r2.intValue()     // Catch: java.lang.Throwable -> L13
            if (r0 == r3) goto L50
        L3b:
            com.braze.support.BrazeLogger r3 = com.braze.support.BrazeLogger.INSTANCE     // Catch: java.lang.Throwable -> L13
            com.braze.support.BrazeLogger$Priority r4 = com.braze.support.BrazeLogger.Priority.f25328V     // Catch: java.lang.Throwable -> L13
            M5.D r5 = new M5.D     // Catch: java.lang.Throwable -> L13
            r5.<init>()     // Catch: java.lang.Throwable -> L13
            r6 = 6
            r7 = 0
            r0 = r3
            r3 = 0
            r2 = r4
            r4 = 0
            r1 = r9
            com.braze.support.BrazeLogger.brazelog$default(r0, r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L13
            monitor-exit(r9)
            return r8
        L50:
            com.braze.managers.a1 r0 = r9.f24809b     // Catch: java.lang.Throwable -> L13
            com.braze.enums.DataStoreKey r2 = com.braze.enums.DataStoreKey.PUSH_REGISTRATION_PERSISTENT_DEVICE_ID     // Catch: java.lang.Throwable -> L13
            boolean r0 = r0.contains(r2)     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto L84
            com.braze.managers.a1 r0 = r9.f24809b     // Catch: java.lang.Throwable -> L13
            java.lang.String r3 = ""
            java.lang.String r0 = r0.readString(r2, r3)     // Catch: java.lang.Throwable -> L13
            r2 = 722989291(0x2b17f0eb, float:5.398032E-13)
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch: java.lang.Throwable -> L13
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)     // Catch: java.lang.Throwable -> L13
            if (r0 != 0) goto L84
            com.braze.support.BrazeLogger r0 = com.braze.support.BrazeLogger.INSTANCE     // Catch: java.lang.Throwable -> L13
            com.braze.support.BrazeLogger$Priority r2 = com.braze.support.BrazeLogger.Priority.f25327I     // Catch: java.lang.Throwable -> L13
            M5.s r5 = new M5.s     // Catch: java.lang.Throwable -> L13
            r3 = 13
            r5.<init>(r3)     // Catch: java.lang.Throwable -> L13
            r6 = 6
            r7 = 0
            r3 = 0
            r4 = 0
            r1 = r9
            com.braze.support.BrazeLogger.brazelog$default(r0, r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L13
            monitor-exit(r9)
            return r8
        L84:
            com.braze.managers.a1 r0 = r9.f24809b     // Catch: java.lang.Throwable -> L13
            com.braze.enums.DataStoreKey r2 = com.braze.enums.DataStoreKey.PUSH_REGISTRATION_ID_KEY     // Catch: java.lang.Throwable -> L13
            java.lang.String r0 = r0.readString(r2, r8)     // Catch: java.lang.Throwable -> L13
            monitor-exit(r9)
            return r0
        L8e:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L13
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.braze.managers.z0.b():java.lang.String");
    }

    public static final String a() {
        return "Device identifier differs from saved device identifier. Returning null token.";
    }

    public final synchronized void a(String str) {
        if (str != null) {
            this.f24809b.writeData(DataStoreKey.PUSH_REGISTRATION_ID_KEY, str);
            this.f24809b.writeData(DataStoreKey.PUSH_REGISTRATION_VERSION_CODE, Integer.valueOf(this.f24808a.getVersionCode()));
            this.f24809b.writeData(DataStoreKey.PUSH_REGISTRATION_PERSISTENT_DEVICE_ID, String.valueOf(722989291));
        } else {
            throw new NullPointerException("Provided push token is null. Cannot set null push token.");
        }
    }
}
