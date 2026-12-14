package com.incognia.internal;

import java.util.List;

/* loaded from: classes4.dex */
public final class rJ implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final List f38004W;

    /* renamed from: b, reason: collision with root package name */
    public final String f38005b;

    public rJ(String str, List list) {
        this.f38005b = str;
        this.f38004W = list;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f38005b;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.f35483s = this.f38004W;
    }
}
