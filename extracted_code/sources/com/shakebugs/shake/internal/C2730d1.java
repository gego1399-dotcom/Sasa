package com.shakebugs.shake.internal;

import android.content.Context;
import com.shakebugs.shake.internal.domain.models.crash.CrashData;
import com.shakebugs.shake.internal.domain.models.crash.CrashException;
import com.shakebugs.shake.internal.domain.models.crash.CrashFrame;
import com.shakebugs.shake.internal.domain.models.crash.CrashThread;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: com.shakebugs.shake.internal.d1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public class C2730d1 {

    /* renamed from: a, reason: collision with root package name */
    private final Context f40390a;

    public C2730d1(Context context) {
        this.f40390a = context;
    }

    public CrashData a(Throwable th2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(a(Thread.currentThread(), th2));
        arrayList.addAll(a(Thread.getAllStackTraces()));
        return new CrashData(arrayList);
    }

    private List a(Map map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            List<CrashFrame> a2 = a((StackTraceElement[]) entry.getValue());
            CrashException crashException = new CrashException();
            crashException.setIndex(0);
            crashException.setBlamed(false);
            crashException.setMessage("");
            crashException.setType("");
            crashException.setFrames(a2);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(crashException);
            CrashThread crashThread = new CrashThread();
            crashThread.setName(((Thread) entry.getKey()).getName());
            crashThread.setBlamed(false);
            crashThread.setExceptions(arrayList2);
            arrayList.add(crashThread);
        }
        return arrayList;
    }

    private CrashThread a(Thread thread, Throwable th2) {
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        do {
            List<CrashFrame> a2 = a(th2.getStackTrace());
            CrashException crashException = new CrashException();
            crashException.setIndex(i10);
            crashException.setBlamed(false);
            crashException.setMessage(th2.getMessage());
            crashException.setType(th2.getClass().getName());
            crashException.setFrames(a2);
            arrayList.add(crashException);
            i10++;
            th2 = th2.getCause();
        } while (th2 != null);
        CrashThread crashThread = new CrashThread();
        crashThread.setName(thread.getName());
        crashThread.setBlamed(true);
        crashThread.setExceptions(arrayList);
        return crashThread;
    }

    private List a(StackTraceElement[] stackTraceElementArr) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < stackTraceElementArr.length; i10++) {
            StackTraceElement stackTraceElement = stackTraceElementArr[i10];
            CrashFrame crashFrame = new CrashFrame();
            crashFrame.setIndex(i10);
            crashFrame.setApplication(a(stackTraceElement.getClassName()));
            crashFrame.setBlamed(false);
            crashFrame.setFile(stackTraceElement.getFileName());
            crashFrame.setMethod(stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName());
            crashFrame.setLine(String.valueOf(stackTraceElement.getLineNumber()));
            arrayList.add(crashFrame);
        }
        return arrayList;
    }

    private boolean a(String str) {
        String packageName = this.f40390a.getPackageName();
        Package r12 = this.f40390a.getClass().getPackage();
        if (r12 != null) {
            return str.startsWith(r12.getName()) || str.startsWith(packageName);
        }
        return false;
    }
}
