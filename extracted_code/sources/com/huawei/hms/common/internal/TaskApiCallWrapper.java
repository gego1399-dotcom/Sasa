package com.huawei.hms.common.internal;

import zf.d;

/* loaded from: classes4.dex */
public class TaskApiCallWrapper<TResult> extends BaseContentWrapper {

    /* renamed from: a, reason: collision with root package name */
    private final TaskApiCall<? extends AnyClient, TResult> f33862a;

    /* renamed from: b, reason: collision with root package name */
    private final d f33863b;

    public TaskApiCallWrapper(TaskApiCall<? extends AnyClient, TResult> taskApiCall, d dVar) {
        super(1);
        this.f33862a = taskApiCall;
        this.f33863b = dVar;
    }

    public TaskApiCall<? extends AnyClient, TResult> getTaskApiCall() {
        return this.f33862a;
    }

    public d getTaskCompletionSource() {
        return this.f33863b;
    }
}
