package com.incognia.internal;

import com.incognia.EventLocation;
import com.incognia.EventProperties;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class aR extends Lambda implements Function0 {

    /* renamed from: J, reason: collision with root package name */
    public final /* synthetic */ EventProperties f36891J;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ String f36892W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f36893b;

    /* renamed from: f9, reason: collision with root package name */
    public final /* synthetic */ EventLocation f36894f9;
    public final /* synthetic */ String gmP;
    public final /* synthetic */ String sVU;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aR(String str, String str2, EventLocation eventLocation, String str3, String str4, EventProperties eventProperties) {
        super(0);
        this.f36893b = str;
        this.f36892W = str2;
        this.f36894f9 = eventLocation;
        this.sVU = str3;
        this.gmP = str4;
        this.f36891J = eventProperties;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        rfS.b(this.f36893b, "accountId");
        rfS.b(this.f36892W, "externalId");
        zC b7 = X8.b();
        String str = this.f36893b;
        String str2 = this.f36892W;
        EventLocation eventLocation = this.f36894f9;
        String str3 = this.sVU;
        String str4 = this.gmP;
        EventProperties eventProperties = this.f36891J;
        b7.getClass();
        b7.b(eZh.f37168W, new jlY(b7, str2, eventLocation, str3, str4, eventProperties, str));
        return Unit.INSTANCE;
    }
}
