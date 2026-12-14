package com.huawei.hms.push.ups.entity;

/* loaded from: classes4.dex */
public class TokenResult extends CodeResult {

    /* renamed from: c, reason: collision with root package name */
    private String f34939c;

    public TokenResult() {
    }

    public String getToken() {
        return this.f34939c;
    }

    public void setToken(String str) {
        this.f34939c = str;
    }

    public TokenResult(int i10) {
        super(i10);
    }

    public TokenResult(int i10, String str) {
        super(i10, str);
    }

    public TokenResult(String str) {
        this.f34939c = str;
    }
}
