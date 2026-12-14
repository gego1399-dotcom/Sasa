package com.google.android.gms.common.api.internal;

import ci.y0;
import com.google.android.gms.common.api.ApiMetadata;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ApiExceptionUtil;
import com.google.android.gms.tasks.Task;
import tc.AbstractC4875k;
import tc.C4874j;
import tc.C4881q;

/* loaded from: classes.dex */
public class TaskUtil {
    public static void setResultOrApiException(Status status, C4874j c4874j) {
        setResultOrApiException(status, (Object) null, c4874j);
    }

    @Deprecated
    public static Task toVoidTaskThatFailsOnFalse(Task task) {
        y0 y0Var = new y0(7);
        C4881q c4881q = (C4881q) task;
        c4881q.getClass();
        return c4881q.g(AbstractC4875k.f55148a, y0Var);
    }

    public static <ResultT> boolean trySetResultOrApiException(Status status, ResultT resultt, C4874j c4874j) {
        return status.f() ? c4874j.f55147a.q(resultt) : c4874j.c(ApiExceptionUtil.fromStatus(status));
    }

    public static void setResultOrApiException(Status status, C4874j c4874j, ApiMetadata apiMetadata) {
        setResultOrApiException(status, c4874j);
    }

    public static <ResultT> void setResultOrApiException(Status status, ResultT resultt, C4874j c4874j) {
        if (status.f()) {
            c4874j.b(resultt);
        } else {
            c4874j.a(ApiExceptionUtil.fromStatus(status));
        }
    }

    public static <ResultT> boolean trySetResultOrApiException(Status status, ResultT resultt, C4874j c4874j, ApiMetadata apiMetadata) {
        return trySetResultOrApiException(status, resultt, c4874j);
    }

    public static <ResultT> void setResultOrApiException(Status status, ResultT resultt, C4874j c4874j, ApiMetadata apiMetadata) {
        setResultOrApiException(status, resultt, c4874j);
    }
}
