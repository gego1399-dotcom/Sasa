package com.incognia.internal;

import dg.C2978i;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class oBS extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public static final oBS f37791b = new oBS();

    public oBS() {
        super(1);
    }

    public static final void W(String str) {
        ArrayList arrayList = BA2.sVU;
        CollectionsKt.k0(arrayList, new a6w(str));
        if (arrayList.isEmpty()) {
            ArrayList arrayList2 = BA2.gmP;
            int size = arrayList2.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList2.get(i10);
                i10++;
                try {
                    ((Function0) obj).invoke();
                } catch (Exception unused) {
                }
            }
            BA2.gmP.clear();
        }
    }

    public static void b(String str) {
        BA2.f35187b.b(new C2978i(9, str));
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((String) obj);
        return Unit.INSTANCE;
    }
}
