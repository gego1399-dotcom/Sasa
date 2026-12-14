package com.google.android.gms.tasks;

import tc.C4881q;
import tc.InterfaceC4870f;

/* loaded from: classes3.dex */
public class NativeOnCompleteListener implements InterfaceC4870f {

    /* renamed from: a, reason: collision with root package name */
    public final long f30927a;

    public NativeOnCompleteListener(long j10) {
        this.f30927a = j10;
    }

    public static void createAndAddCallback(Task task, long j10) {
        task.c(new NativeOnCompleteListener(j10));
    }

    public native void nativeOnComplete(long j10, Object obj, boolean z5, boolean z6, String str);

    @Override // tc.InterfaceC4870f
    public void onComplete(Task task) {
        Object obj;
        String str;
        Exception i10;
        if (task.m()) {
            obj = task.j();
            str = null;
        } else if (((C4881q) task).f55170d || (i10 = task.i()) == null) {
            obj = null;
            str = null;
        } else {
            str = i10.getMessage();
            obj = null;
        }
        nativeOnComplete(this.f30927a, obj, task.m(), ((C4881q) task).f55170d, str);
    }
}
