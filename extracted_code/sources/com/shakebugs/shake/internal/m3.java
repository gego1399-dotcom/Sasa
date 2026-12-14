package com.shakebugs.shake.internal;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes4.dex */
public class m3 {

    /* renamed from: a, reason: collision with root package name */
    private final Context f40836a;

    /* renamed from: b, reason: collision with root package name */
    private final l3 f40837b;

    public m3(Context context, l3 l3Var) {
        this.f40836a = context;
        this.f40837b = l3Var;
        a();
    }

    public void b() {
        File[] listFiles = k3.a(this.f40836a).listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                new n3(file).execute(new Void[0]);
            }
        }
    }

    private void a() {
        Thread.setDefaultUncaughtExceptionHandler(new F1(this, Thread.getDefaultUncaughtExceptionHandler()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(Throwable th2) {
        if (th2 == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList(Arrays.asList("intercept", "dispatchTouchEvent", "uncaughtException"));
        StackTraceElement[] stackTrace = th2.getStackTrace();
        int i10 = 0;
        while (i10 < stackTrace.length) {
            StackTraceElement stackTraceElement = stackTrace[i10];
            if (stackTraceElement.getClassName().startsWith("com.shakebugs.shake")) {
                return !arrayList.contains(stackTraceElement.getMethodName()) || i10 == 0;
            }
            i10++;
        }
        return a(th2.getCause());
    }
}
