package com.huawei.hms.push.ups.entity;

/* loaded from: classes4.dex */
public class CodeResult {

    /* renamed from: a, reason: collision with root package name */
    private int f34937a;

    /* renamed from: b, reason: collision with root package name */
    private String f34938b;

    public CodeResult() {
    }

    public String getReason() {
        return this.f34938b;
    }

    public int getReturnCode() {
        return this.f34937a;
    }

    public void setReason(String str) {
        this.f34938b = str;
    }

    public void setReturnCode(int i10) {
        this.f34937a = i10;
    }

    public CodeResult(int i10) {
        this.f34937a = i10;
    }

    public CodeResult(int i10, String str) {
        this.f34937a = i10;
        this.f34938b = str;
    }
}
