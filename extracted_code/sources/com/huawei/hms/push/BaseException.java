package com.huawei.hms.push;

import com.huawei.hms.aaid.constant.ErrorEnum;

/* loaded from: classes4.dex */
public class BaseException extends Exception {

    /* renamed from: a, reason: collision with root package name */
    private final int f34828a;

    /* renamed from: b, reason: collision with root package name */
    private final ErrorEnum f34829b;

    public BaseException(int i10) {
        ErrorEnum fromCode = ErrorEnum.fromCode(i10);
        this.f34829b = fromCode;
        this.f34828a = fromCode.getExternalCode();
    }

    public int getErrorCode() {
        return this.f34828a;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f34829b.getMessage();
    }
}
