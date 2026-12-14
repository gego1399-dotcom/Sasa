package com.google.android.gms.common.internal;

import Fb.k;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.tasks.Task;
import tc.C4874j;

/* loaded from: classes3.dex */
public class PendingResultUtil {

    public interface ResultConverter<R extends k, T> {
        T convert(R r5);
    }

    public static <R extends k, T extends Fb.j> Task toResponseTask(PendingResult<R> pendingResult, T t9) {
        return toTask(pendingResult, new d(t9));
    }

    public static <R extends k, T> Task toTask(PendingResult<R> pendingResult, ResultConverter<R, T> resultConverter) {
        C4874j c4874j = new C4874j();
        pendingResult.addStatusListener(new c(pendingResult, c4874j, resultConverter));
        return c4874j.f55147a;
    }

    public static <R extends k> Task toVoidTask(PendingResult<R> pendingResult) {
        return toTask(pendingResult, new e());
    }
}
