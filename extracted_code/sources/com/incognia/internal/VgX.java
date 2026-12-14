package com.incognia.internal;

import com.incognia.EventAddress;
import com.incognia.EventProperties;
import com.incognia.Incognia;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class VgX extends Lambda implements Function0 {

    /* renamed from: J, reason: collision with root package name */
    public final /* synthetic */ String f36584J;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ String f36585W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f36586b;

    /* renamed from: f9, reason: collision with root package name */
    public final /* synthetic */ EventAddress f36587f9;
    public final /* synthetic */ EventProperties gmP;
    public final /* synthetic */ String sVU;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VgX(String str, String str2, EventAddress eventAddress, String str3, EventProperties eventProperties, String str4) {
        super(0);
        this.f36586b = str;
        this.f36585W = str2;
        this.f36587f9 = eventAddress;
        this.sVU = str3;
        this.gmP = eventProperties;
        this.f36584J = str4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Incognia.INSTANCE.runOnIncogniaThreadIfInitialized("sendOnboardingEvent", new X9(this.f36586b, this.f36585W, this.f36587f9, this.sVU, this.gmP, this.f36584J));
        return Unit.INSTANCE;
    }
}
