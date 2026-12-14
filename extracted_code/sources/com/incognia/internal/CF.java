package com.incognia.internal;

import android.app.ActivityManager;
import android.app.Application;
import android.os.Process;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class CF {
    public static Integer W() {
        try {
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            return Integer.valueOf(runningAppProcessInfo.importance);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String f9() {
        if (CnH.b(CnH.f35271b, 33, 0, 2)) {
            return Process.myProcessName();
        }
        int i10 = CnH.IB;
        if (28 <= i10 && i10 <= 32) {
            return Application.getProcessName();
        }
        return null;
    }

    public final String b() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(String.format((String) wGk.bvt.getValue(), Arrays.copyOf(new Object[]{Integer.valueOf(Process.myPid())}, 1))));
            try {
                String str = (String) al.m.g2(al.m.o2(al.m.b2(new al.r(3, bufferedReader)), new F6(this)));
                bufferedReader.close();
                return str;
            } finally {
            }
        } catch (Exception unused) {
            return null;
        }
    }
}
