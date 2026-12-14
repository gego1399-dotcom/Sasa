package com.incognia.internal;

import com.incognia.EventAddress;
import com.incognia.EventProperties;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class vf extends Lambda implements Function0 {

    /* renamed from: J, reason: collision with root package name */
    public final /* synthetic */ String f38353J;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ String f38354W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f38355b;

    /* renamed from: f9, reason: collision with root package name */
    public final /* synthetic */ EventAddress f38356f9;
    public final /* synthetic */ EventProperties gmP;
    public final /* synthetic */ String sVU;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vf(String str, String str2, EventAddress eventAddress, String str3, EventProperties eventProperties, String str4) {
        super(0);
        this.f38355b = str;
        this.f38354W = str2;
        this.f38356f9 = eventAddress;
        this.sVU = str3;
        this.gmP = eventProperties;
        this.f38353J = str4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        rfS.b(this.f38355b, "accountId");
        rfS.b(this.f38354W, "externalId");
        zC b7 = X8.b();
        String str = this.f38355b;
        String str2 = this.f38354W;
        EventAddress eventAddress = this.f38356f9;
        String str3 = this.sVU;
        EventProperties eventProperties = this.gmP;
        String str4 = this.f38353J;
        b7.getClass();
        b7.b(jU9.f37479W, new D1(b7, str2, eventAddress, str3, eventProperties, str4, str));
        return Unit.INSTANCE;
    }
}
