package com.incognia.internal;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class GQ extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ lhI f35557b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GQ(lhI lhi) {
        super(1);
        this.f35557b = lhi;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((Boolean) obj).getClass();
        D5f d5f = this.f35557b.DOu;
        d5f.getClass();
        if (!(d5f instanceof L4)) {
            Iterator it = this.f35557b.gmP.iterator();
            if (it.hasNext()) {
                throw Rh.C.h(it);
            }
        }
        return Unit.INSTANCE;
    }
}
