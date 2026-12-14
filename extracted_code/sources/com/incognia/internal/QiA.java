package com.incognia.internal;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class QiA {

    /* renamed from: b, reason: collision with root package name */
    public final Vl f36310b;

    public QiA(Vl vl2, Zmd zmd) {
        this.f36310b = vl2;
    }

    public final ArrayList b() {
        List<b2> b7 = Zmd.b();
        ArrayList arrayList = new ArrayList();
        for (b2 b2Var : b7) {
            List list = b2Var.f36927W;
            String[] strArr = list != null ? (String[]) list.toArray(new String[0]) : null;
            List list2 = b2Var.f36929f9;
            String[] strArr2 = list2 != null ? (String[]) list2.toArray(new String[0]) : null;
            List list3 = b2Var.sVU;
            String[] strArr3 = list3 != null ? (String[]) list3.toArray(new String[0]) : null;
            String b8 = this.f36310b.b(strArr, (String[]) null);
            String b10 = this.f36310b.b(strArr2, strArr3);
            hW4 hw4 = Intrinsics.areEqual(b8, b10) ? null : new hW4(b2Var.f36928b, b8, b10);
            if (hw4 != null) {
                arrayList.add(hw4);
            }
        }
        return arrayList;
    }
}
