package com.braze.triggers.events;

import com.braze.models.k;
import com.braze.models.outgoing.BrazeProperties;

/* loaded from: classes3.dex */
public final class f extends j {

    /* renamed from: f, reason: collision with root package name */
    public final String f25414f;

    public f(String str, BrazeProperties brazeProperties, k kVar) {
        super(brazeProperties, kVar);
        this.f25414f = str;
    }

    @Override // com.braze.triggers.events.b
    public final String a() {
        return "purchase";
    }
}
