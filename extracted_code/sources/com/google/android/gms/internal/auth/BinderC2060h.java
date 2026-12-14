package com.google.android.gms.internal.auth;

import com.google.android.gms.auth.api.proxy.ProxyResponse;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskUtil;
import tc.C4874j;

/* renamed from: com.google.android.gms.internal.auth.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class BinderC2060h extends AbstractBinderC2052d {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f29404b;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f29405q;

    public /* synthetic */ BinderC2060h(int i10, Object obj) {
        this.f29404b = i10;
        this.f29405q = obj;
    }

    @Override // com.google.android.gms.internal.auth.AbstractBinderC2052d, com.google.android.gms.internal.auth.InterfaceC2056f
    public void Y(String str) {
        switch (this.f29404b) {
            case 1:
                TaskUtil.setResultOrApiException(str != null ? Status.RESULT_SUCCESS : new Status(3006, null, null, null), str, (C4874j) this.f29405q);
                break;
            default:
                super.Y(str);
                break;
        }
    }

    @Override // com.google.android.gms.internal.auth.AbstractBinderC2052d, com.google.android.gms.internal.auth.InterfaceC2056f
    public void e(ProxyResponse proxyResponse) {
        switch (this.f29404b) {
            case 0:
                TaskUtil.setResultOrApiException(new Status(proxyResponse.f28595a, null, null, null), proxyResponse, (C4874j) this.f29405q);
                break;
            case 1:
            default:
                super.e(proxyResponse);
                break;
            case 2:
                ((C2064j) this.f29405q).setResult((C2064j) new C2072n(proxyResponse));
                break;
        }
    }
}
