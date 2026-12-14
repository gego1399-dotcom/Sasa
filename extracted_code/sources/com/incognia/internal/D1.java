package com.incognia.internal;

import com.incognia.EventAddress;
import com.incognia.EventProperties;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class D1 extends Lambda implements Function0 {

    /* renamed from: J, reason: collision with root package name */
    public final /* synthetic */ String f35299J;
    public final /* synthetic */ String PqK;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ String f35300W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zC f35301b;

    /* renamed from: f9, reason: collision with root package name */
    public final /* synthetic */ EventAddress f35302f9;
    public final /* synthetic */ EventProperties gmP;
    public final /* synthetic */ String sVU;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D1(zC zCVar, String str, EventAddress eventAddress, String str2, EventProperties eventProperties, String str3, String str4) {
        super(0);
        this.f35301b = zCVar;
        this.f35300W = str;
        this.f35302f9 = eventAddress;
        this.sVU = str2;
        this.gmP = eventProperties;
        this.f35299J = str3;
        this.PqK = str4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        zC zCVar = this.f35301b;
        String str = this.f35300W;
        EventAddress eventAddress = this.f35302f9;
        k7Q b7 = zCVar.olU.b(str, this.sVU, this.gmP, this.f35299J, this.PqK);
        zCVar.f38719R.getClass();
        this.f35301b.sVU.f37639W.set(new ao(b7, l66.b(eventAddress)));
        return Unit.INSTANCE;
    }
}
