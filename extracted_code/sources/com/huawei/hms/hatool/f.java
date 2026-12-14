package com.huawei.hms.hatool;

import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class f implements g {

    /* renamed from: a, reason: collision with root package name */
    private byte[] f34225a;

    /* renamed from: b, reason: collision with root package name */
    private String f34226b;

    /* renamed from: c, reason: collision with root package name */
    private String f34227c;

    /* renamed from: d, reason: collision with root package name */
    private String f34228d;

    /* renamed from: e, reason: collision with root package name */
    private String f34229e;

    /* renamed from: f, reason: collision with root package name */
    private List<b1> f34230f;

    public f(byte[] bArr, String str, String str2, String str3, String str4, List<b1> list) {
        this.f34225a = (byte[]) bArr.clone();
        this.f34226b = str;
        this.f34227c = str2;
        this.f34229e = str3;
        this.f34228d = str4;
        this.f34230f = list;
    }

    private n0 a(Map<String, String> map) {
        return w.a(this.f34226b, this.f34225a, map);
    }

    private void b() {
        b0.c().a(new d1(this.f34230f, this.f34227c, this.f34228d, this.f34229e));
    }

    @Override // java.lang.Runnable
    public void run() {
        v.c("hmsSdk", "send data running");
        int b7 = a(a()).b();
        if (b7 != 200) {
            b();
            return;
        }
        v.b("hmsSdk", "events PostRequest sendevent TYPE : %s, TAG : %s, resultCode: %d ,reqID:" + this.f34228d, this.f34229e, this.f34227c, Integer.valueOf(b7));
    }

    private Map<String, String> a() {
        return k.b(this.f34227c, this.f34229e, this.f34228d);
    }
}
