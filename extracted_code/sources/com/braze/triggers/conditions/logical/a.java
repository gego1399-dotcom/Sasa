package com.braze.triggers.conditions.logical;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class a extends b {
    public a(ArrayList arrayList) {
        super(arrayList);
    }

    @Override // com.braze.triggers.conditions.c
    public final boolean a(com.braze.triggers.events.b bVar) {
        Iterator it = this.f25392a.iterator();
        boolean z5 = false;
        while (it.hasNext()) {
            if (!((com.braze.triggers.conditions.c) it.next()).a(bVar)) {
                return false;
            }
            z5 = true;
        }
        return z5;
    }
}
