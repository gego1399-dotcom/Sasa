package com.incognia.internal;

import com.incognia.EventAddress;
import com.incognia.EventProperties;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class X9 extends Lambda implements Function0 {

    /* renamed from: J, reason: collision with root package name */
    public final /* synthetic */ String f36689J;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ String f36690W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f36691b;

    /* renamed from: f9, reason: collision with root package name */
    public final /* synthetic */ EventAddress f36692f9;
    public final /* synthetic */ EventProperties gmP;
    public final /* synthetic */ String sVU;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X9(String str, String str2, EventAddress eventAddress, String str3, EventProperties eventProperties, String str4) {
        super(0);
        this.f36691b = str;
        this.f36690W = str2;
        this.f36692f9 = eventAddress;
        this.sVU = str3;
        this.gmP = eventProperties;
        this.f36689J = str4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        rfS.b(this.f36691b, "accountId");
        rfS.b(this.f36690W, "externalId");
        zC b7 = X8.b();
        String str = this.f36691b;
        String str2 = this.f36690W;
        EventAddress eventAddress = this.f36692f9;
        String str3 = this.sVU;
        EventProperties eventProperties = this.gmP;
        String str4 = this.f36689J;
        b7.getClass();
        b7.b(m3v.f37664W, new DH(b7, str2, eventAddress, str3, eventProperties, str4, str));
        return Unit.INSTANCE;
    }
}
