package com.incognia.internal;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class Svj extends Lambda implements Function0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d94 f36424b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Svj(d94 d94Var) {
        super(0);
        this.f36424b = d94Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ArrayList W5 = this.f36424b.W();
        Iterator it = this.f36424b.f37077E.iterator();
        while (it.hasNext()) {
            ((pYm) it.next()).b(W5);
        }
        Iterator it2 = this.f36424b.Qs.iterator();
        while (it2.hasNext()) {
            ((pYm) it2.next()).b(W5);
        }
        this.f36424b.f37077E.clear();
        if (this.f36424b.Qs.isEmpty()) {
            d94 d94Var = this.f36424b;
            if (d94Var.f37085n9) {
                d94Var.f37083b.unregisterReceiver(d94Var.f37082Y);
                d94Var.f37085n9 = false;
            }
        }
        return Unit.INSTANCE;
    }
}
