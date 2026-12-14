package com.braze.triggers.utils;

import I3.d;
import com.braze.triggers.actions.g;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.PriorityQueue;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: b, reason: collision with root package name */
    public static final Comparator f25457b = new d(24);

    /* renamed from: a, reason: collision with root package name */
    public final PriorityQueue f25458a;

    public b(ArrayList fallbackActions) {
        Intrinsics.d(fallbackActions, "fallbackActions");
        PriorityQueue priorityQueue = new PriorityQueue(12, f25457b);
        this.f25458a = priorityQueue;
        priorityQueue.addAll(fallbackActions);
    }

    public static final int a(com.braze.triggers.actions.a actionA, com.braze.triggers.actions.a actionB) {
        Intrinsics.d(actionA, "actionA");
        Intrinsics.d(actionB, "actionB");
        g gVar = (g) actionA;
        int i10 = gVar.f25370b.f25396c;
        g gVar2 = (g) actionB;
        int i11 = gVar2.f25370b.f25396c;
        if (i10 > i11) {
            return -1;
        }
        if (i10 < i11) {
            return 1;
        }
        return gVar.f25369a.compareTo(gVar2.f25369a);
    }
}
