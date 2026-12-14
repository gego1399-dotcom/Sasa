package com.incognia.internal;

import android.content.Context;
import android.os.Process;
import android.os.UserHandle;
import android.os.UserManager;
import io.sentry.SentryBaseEvent;
import java.util.List;

/* loaded from: classes.dex */
public final class xi8 {

    /* renamed from: b, reason: collision with root package name */
    public final UserManager f38638b;

    public xi8(Context context) {
        this.f38638b = (UserManager) context.getSystemService(SentryBaseEvent.JsonKeys.USER);
    }

    public static Boolean b() {
        if (CnH.b(CnH.f35271b, 24, 0, 2)) {
            try {
                return Boolean.valueOf(UserManager.supportsMultipleUsers());
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static Boolean gmP() {
        if (CnH.b(CnH.f35271b, 31, 0, 2)) {
            try {
                return Boolean.valueOf(UserManager.isHeadlessSystemUserMode());
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public final Boolean DOu() {
        if (CnH.b(CnH.f35271b, 24, 0, 2)) {
            try {
                return Boolean.valueOf(this.f38638b.isUserUnlocked());
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public final Boolean J() {
        if (CnH.b(CnH.f35271b, 30, 0, 2)) {
            try {
                return Boolean.valueOf(this.f38638b.isManagedProfile());
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public final Boolean PqK() {
        if (CnH.b(CnH.f35271b, 33, 0, 2)) {
            try {
                return Boolean.valueOf(this.f38638b.isProfile());
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public final Boolean R() {
        if (CnH.b(CnH.f35271b, 31, 0, 2)) {
            try {
                return Boolean.valueOf(this.f38638b.isUserForeground());
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public final Boolean V() {
        if (CnH.b(CnH.f35271b, 24, 0, 2)) {
            try {
                return Boolean.valueOf(this.f38638b.isQuietModeEnabled(Process.myUserHandle()));
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public final Integer W() {
        if (CnH.b(CnH.f35271b, 21, 0, 2)) {
            try {
                List<UserHandle> userProfiles = this.f38638b.getUserProfiles();
                if (userProfiles != null) {
                    return Integer.valueOf(userProfiles.size());
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public final Boolean f9() {
        if (CnH.b(CnH.f35271b, 34, 0, 2)) {
            try {
                return Boolean.valueOf(this.f38638b.isAdminUser());
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public final Boolean olU() {
        if (CnH.b(CnH.f35271b, 23, 0, 2)) {
            try {
                return Boolean.valueOf(this.f38638b.isSystemUser());
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public final Boolean sVU() {
        if (CnH.b(CnH.f35271b, 25, 0, 2)) {
            try {
                return Boolean.valueOf(this.f38638b.isDemoUser());
            } catch (Throwable unused) {
            }
        }
        return null;
    }
}
