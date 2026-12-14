package com.huawei.hms.common.internal;

import android.os.Parcelable;
import com.huawei.hms.common.internal.AnyClient;
import com.huawei.hms.support.log.HMSLog;
import zf.AbstractC5421a;
import zf.d;

/* loaded from: classes4.dex */
public abstract class TaskApiCall<ClientT extends AnyClient, ResultT> {

    /* renamed from: a, reason: collision with root package name */
    private final String f33856a;

    /* renamed from: b, reason: collision with root package name */
    private final String f33857b;

    /* renamed from: c, reason: collision with root package name */
    private Parcelable f33858c;

    /* renamed from: d, reason: collision with root package name */
    private String f33859d;

    /* renamed from: e, reason: collision with root package name */
    private AbstractC5421a f33860e;

    /* renamed from: f, reason: collision with root package name */
    private int f33861f;

    @Deprecated
    public TaskApiCall(String str, String str2) {
        this.f33861f = 1;
        this.f33856a = str;
        this.f33857b = str2;
        this.f33858c = null;
        this.f33859d = null;
    }

    public abstract void doExecute(ClientT clientt, ResponseErrorCode responseErrorCode, String str, d dVar);

    public int getApiLevel() {
        return this.f33861f;
    }

    @Deprecated
    public int getMinApkVersion() {
        return 30000000;
    }

    public Parcelable getParcelable() {
        return this.f33858c;
    }

    public String getRequestJson() {
        return this.f33857b;
    }

    public AbstractC5421a getToken() {
        return null;
    }

    public String getTransactionId() {
        return this.f33859d;
    }

    public String getUri() {
        return this.f33856a;
    }

    public final void onResponse(ClientT clientt, ResponseErrorCode responseErrorCode, String str, d dVar) {
        HMSLog.i("TaskApiCall", "doExecute, uri:" + this.f33856a + ", errorCode:" + responseErrorCode.getErrorCode() + ", transactionId:" + this.f33859d);
        doExecute(clientt, responseErrorCode, str, dVar);
    }

    public void setApiLevel(int i10) {
        this.f33861f = i10;
    }

    public void setParcelable(Parcelable parcelable) {
        this.f33858c = parcelable;
    }

    public void setToken(AbstractC5421a abstractC5421a) {
    }

    public void setTransactionId(String str) {
        this.f33859d = str;
    }

    public TaskApiCall(String str, String str2, String str3) {
        this.f33861f = 1;
        this.f33856a = str;
        this.f33857b = str2;
        this.f33858c = null;
        this.f33859d = str3;
    }

    public TaskApiCall(String str, String str2, String str3, int i10) {
        this.f33856a = str;
        this.f33857b = str2;
        this.f33858c = null;
        this.f33859d = str3;
        this.f33861f = i10;
    }
}
