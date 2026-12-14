package com.incognia.internal;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class rYa extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r9 f38024b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rYa(r9 r9Var) {
        super(1);
        this.f38024b = r9Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        xkS xks = (xkS) obj;
        D5f d5f = this.f38024b.sVU;
        d5f.getClass();
        if (d5f instanceof L4) {
            String str = r9.IB;
            if (xks.b(str)) {
                xks.f38639W.getClass();
                oBS.b(str);
                Unit unit = Unit.INSTANCE;
            }
            String str2 = r9.Qs;
            if (xks.b(str2)) {
                xks.f38639W.getClass();
                oBS.b(str2);
                Unit unit2 = Unit.INSTANCE;
            }
        } else {
            String str3 = r9.IB;
            if (xks.b(str3)) {
                this.f38024b.f37998f9.b(new Nh(i2C.f37393W));
                List list = (List) this.f38024b.gmP.get(str3);
                if (list != null) {
                    list.add(xks.f38639W);
                }
            }
            String str4 = r9.Qs;
            if (xks.b(str4)) {
                this.f38024b.f37998f9.b(new Nh(LUA.f35848W));
                List list2 = (List) this.f38024b.gmP.get(str4);
                if (list2 != null) {
                    list2.add(xks.f38639W);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
