package com.huawei.hms.common.internal;

/* loaded from: classes4.dex */
public class ResolveClientBean {

    /* renamed from: a, reason: collision with root package name */
    private final int f33851a;

    /* renamed from: b, reason: collision with root package name */
    private final AnyClient f33852b;

    /* renamed from: c, reason: collision with root package name */
    private int f33853c;

    public ResolveClientBean(AnyClient anyClient, int i10) {
        this.f33852b = anyClient;
        this.f33851a = Objects.hashCode(anyClient);
        this.f33853c = i10;
    }

    public void clientReconnect() {
        this.f33852b.connect(this.f33853c, true);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ResolveClientBean)) {
            return false;
        }
        return this.f33852b.equals(((ResolveClientBean) obj).f33852b);
    }

    public AnyClient getClient() {
        return this.f33852b;
    }

    public int hashCode() {
        return this.f33851a;
    }
}
