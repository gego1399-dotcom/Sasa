package com.incognia.internal;

import com.incognia.EventLocation;
import com.incognia.EventProperties;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class jlY extends Lambda implements Function0 {

    /* renamed from: J, reason: collision with root package name */
    public final /* synthetic */ EventProperties f37496J;
    public final /* synthetic */ String PqK;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ String f37497W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zC f37498b;

    /* renamed from: f9, reason: collision with root package name */
    public final /* synthetic */ EventLocation f37499f9;
    public final /* synthetic */ String gmP;
    public final /* synthetic */ String sVU;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jlY(zC zCVar, String str, EventLocation eventLocation, String str2, String str3, EventProperties eventProperties, String str4) {
        super(0);
        this.f37498b = zCVar;
        this.f37497W = str;
        this.f37499f9 = eventLocation;
        this.sVU = str2;
        this.gmP = str3;
        this.f37496J = eventProperties;
        this.PqK = str4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        zC zCVar = this.f37498b;
        String str = this.f37497W;
        EventLocation eventLocation = this.f37499f9;
        k7Q b7 = zCVar.olU.b(str, this.gmP, this.f37496J, this.sVU, this.PqK);
        zCVar.DOu.getClass();
        this.f37498b.f38723f9.f37241W.set(new FzF(b7, eventLocation == null ? null : new zm(eventLocation.getLatitude(), eventLocation.getLongitude(), eventLocation.getTimestamp())));
        return Unit.INSTANCE;
    }
}
