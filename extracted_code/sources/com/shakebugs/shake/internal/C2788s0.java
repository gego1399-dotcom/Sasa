package com.shakebugs.shake.internal;

import androidx.recyclerview.widget.AbstractC1356c;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.s0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2788s0 extends AbstractC1356c {
    @Override // androidx.recyclerview.widget.AbstractC1356c
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean areContentsTheSame(AbstractC2777p0 oldItem, AbstractC2777p0 newItem) {
        Intrinsics.d(oldItem, "oldItem");
        Intrinsics.d(newItem, "newItem");
        if ((oldItem instanceof d9) && (newItem instanceof d9)) {
            return Intrinsics.areEqual(((d9) oldItem).d(), ((d9) newItem).d());
        }
        if ((oldItem instanceof C2735e2) && (newItem instanceof C2735e2)) {
            return Intrinsics.areEqual(((C2735e2) oldItem).d(), ((C2735e2) newItem).d());
        }
        if ((oldItem instanceof p5) && (newItem instanceof p5)) {
            return Intrinsics.areEqual(((p5) oldItem).d(), ((p5) newItem).d());
        }
        if ((oldItem instanceof x5) && (newItem instanceof x5)) {
            return ((x5) oldItem).g() == ((x5) newItem).g();
        }
        if ((oldItem instanceof pa) && (newItem instanceof pa)) {
            return ((pa) oldItem).e() == ((pa) newItem).e();
        }
        if ((oldItem instanceof C2807y) && (newItem instanceof C2807y)) {
            return ((C2807y) oldItem).e() == ((C2807y) newItem).e();
        }
        if (!(oldItem instanceof C2721b0) || !(newItem instanceof C2721b0)) {
            return ((oldItem instanceof g9) && (newItem instanceof g9) && ((g9) oldItem).f() != ((g9) newItem).f()) ? false : true;
        }
        C2721b0 c2721b0 = (C2721b0) oldItem;
        C2721b0 c2721b02 = (C2721b0) newItem;
        return c2721b0.h() == c2721b02.h() && c2721b0.g() == c2721b02.g();
    }

    @Override // androidx.recyclerview.widget.AbstractC1356c
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean areItemsTheSame(AbstractC2777p0 oldItem, AbstractC2777p0 newItem) {
        Intrinsics.d(oldItem, "oldItem");
        Intrinsics.d(newItem, "newItem");
        return oldItem.a() == newItem.a();
    }

    @Override // androidx.recyclerview.widget.AbstractC1356c
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Object getChangePayload(AbstractC2777p0 oldItem, AbstractC2777p0 newItem) {
        Intrinsics.d(oldItem, "oldItem");
        Intrinsics.d(newItem, "newItem");
        if ((oldItem instanceof C2735e2) && (newItem instanceof C2735e2)) {
            return ((C2735e2) newItem).d();
        }
        if ((oldItem instanceof C2721b0) && (newItem instanceof C2721b0)) {
            return newItem;
        }
        return null;
    }
}
