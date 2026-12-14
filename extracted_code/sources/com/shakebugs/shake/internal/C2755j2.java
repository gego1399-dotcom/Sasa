package com.shakebugs.shake.internal;

import androidx.recyclerview.widget.AbstractC1356c;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.j2, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2755j2 extends AbstractC1356c {
    @Override // androidx.recyclerview.widget.AbstractC1356c
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean areContentsTheSame(C2747h2 oldItem, C2747h2 newItem) {
        Intrinsics.d(oldItem, "oldItem");
        Intrinsics.d(newItem, "newItem");
        if ((oldItem instanceof C2739f2) && (newItem instanceof C2739f2)) {
            return Intrinsics.areEqual(((C2739f2) oldItem).c(), ((C2739f2) newItem).c());
        }
        if ((oldItem instanceof C2771n2) && (newItem instanceof C2771n2)) {
            return Intrinsics.areEqual(((C2771n2) oldItem).c(), ((C2771n2) newItem).c());
        }
        if ((oldItem instanceof C2759k2) && (newItem instanceof C2759k2)) {
            return Intrinsics.areEqual(((C2759k2) oldItem).c(), ((C2759k2) newItem).c());
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC1356c
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean areItemsTheSame(C2747h2 oldItem, C2747h2 newItem) {
        Intrinsics.d(oldItem, "oldItem");
        Intrinsics.d(newItem, "newItem");
        return Intrinsics.areEqual(oldItem.a(), newItem.a());
    }

    @Override // androidx.recyclerview.widget.AbstractC1356c
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Object getChangePayload(C2747h2 oldItem, C2747h2 newItem) {
        Intrinsics.d(oldItem, "oldItem");
        Intrinsics.d(newItem, "newItem");
        if ((oldItem instanceof C2739f2) && (newItem instanceof C2739f2)) {
            return ((C2739f2) newItem).c();
        }
        if ((oldItem instanceof C2771n2) && (newItem instanceof C2771n2)) {
            return ((C2771n2) newItem).c();
        }
        if ((oldItem instanceof C2759k2) && (newItem instanceof C2759k2)) {
            return ((C2759k2) newItem).c();
        }
        return null;
    }
}
