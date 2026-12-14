package com.incognia.internal;

/* loaded from: classes.dex */
public final class A implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final TL f35121W;

    /* renamed from: b, reason: collision with root package name */
    public final String f35122b;

    public A(String str, TL tl) {
        this.f35122b = str;
        this.f35121W = tl;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f35122b;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.gmP = this.f35121W;
    }
}
