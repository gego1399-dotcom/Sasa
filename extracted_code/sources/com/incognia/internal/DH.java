package com.incognia.internal;

import com.incognia.EventAddress;
import com.incognia.EventProperties;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class DH extends Lambda implements Function0 {

    /* renamed from: J, reason: collision with root package name */
    public final /* synthetic */ String f35312J;
    public final /* synthetic */ String PqK;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ String f35313W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zC f35314b;

    /* renamed from: f9, reason: collision with root package name */
    public final /* synthetic */ EventAddress f35315f9;
    public final /* synthetic */ EventProperties gmP;
    public final /* synthetic */ String sVU;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DH(zC zCVar, String str, EventAddress eventAddress, String str2, EventProperties eventProperties, String str3, String str4) {
        super(0);
        this.f35314b = zCVar;
        this.f35313W = str;
        this.f35315f9 = eventAddress;
        this.sVU = str2;
        this.gmP = eventProperties;
        this.f35312J = str3;
        this.PqK = str4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        zC zCVar = this.f35314b;
        String str = this.f35313W;
        EventAddress eventAddress = this.f35315f9;
        k7Q b7 = zCVar.olU.b(str, this.sVU, this.gmP, this.f35312J, this.PqK);
        zCVar.f38719R.getClass();
        this.f35314b.gmP.f37193W.set(new OH(b7, l66.b(eventAddress)));
        return Unit.INSTANCE;
    }
}
