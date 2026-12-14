package com.incognia.internal;

import dg.C2984o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.o;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class qK extends Lambda implements Function1 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ MP f37928W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Me f37929b;

    /* renamed from: f9, reason: collision with root package name */
    public final /* synthetic */ Lambda f37930f9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public qK(Me me2, MP mp, Function0 function0) {
        super(1);
        this.f37929b = me2;
        this.f37928W = mp;
        this.f37930f9 = (Lambda) function0;
    }

    public final void b(Object obj) {
        Me me2 = this.f37929b;
        me2.f35943f9.b(new C2984o(obj, me2, this.f37928W, this.f37930f9, 4));
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b(((Result) obj).getValue());
        return Unit.INSTANCE;
    }

    public static final void b(Object obj, Me me2, MP mp, Function0 function0) {
        List emptyList;
        if (Result.m69exceptionOrNullimpl(obj) == null) {
            List list = (List) obj;
            u0 u0Var = me2.f35938R;
            u0Var.getClass();
            if (!list.isEmpty()) {
                int i10 = 0;
                if (!((JSONObject) u0Var.f38230b.f36368b.get()).optBoolean(u0.f38228W, false)) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        String str = ((C3K) obj2).f35222b;
                        if (Intrinsics.areEqual(str, u0.sVU) || Intrinsics.areEqual(str, u0.gmP) || Intrinsics.areEqual(str, u0.f38226J) || Intrinsics.areEqual(str, u0.PqK)) {
                            arrayList.add(obj2);
                        }
                    }
                    list = CollectionsKt.w0(arrayList, new qTq());
                } else {
                    long optLong = ((JSONObject) u0Var.f38230b.f36368b.get()).optLong(u0.f38229f9, 50L);
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj3 : list) {
                        if (!kotlin.text.p.m1(((C3K) obj3).f35222b, u0.f38227V, false)) {
                            arrayList2.add(obj3);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj4 : list) {
                        C3K c3k = (C3K) obj4;
                        if (kotlin.text.p.m1(c3k.f35222b, u0.f38227V, false) && c3k.sVU != null) {
                            arrayList3.add(obj4);
                        }
                    }
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    int size = arrayList3.size();
                    while (i10 < size) {
                        Object obj5 = arrayList3.get(i10);
                        i10++;
                        if (((C3K) obj5).sVU.longValue() <= optLong) {
                            arrayList4.add(obj5);
                        } else {
                            arrayList5.add(obj5);
                        }
                    }
                    if (!arrayList4.isEmpty()) {
                        ArrayList arrayList6 = new ArrayList();
                        Iterator it = arrayList4.iterator();
                        while (it.hasNext()) {
                            Long l10 = ((C3K) it.next()).f35221W;
                            if (l10 != null) {
                                arrayList6.add(l10);
                            }
                        }
                        Long l11 = (Long) CollectionsKt.c0(arrayList6);
                        ArrayList arrayList7 = new ArrayList();
                        Iterator it2 = arrayList4.iterator();
                        while (it2.hasNext()) {
                            Long l12 = ((C3K) it2.next()).f35223f9;
                            if (l12 != null) {
                                arrayList7.add(l12);
                            }
                        }
                        Long l13 = (Long) CollectionsKt.a0(arrayList7);
                        Iterator it3 = arrayList4.iterator();
                        long j10 = 0;
                        while (it3.hasNext()) {
                            Long l14 = ((C3K) it3.next()).sVU;
                            j10 += l14 != null ? l14.longValue() : 0L;
                        }
                        emptyList = o.h(new C3K(u0.olU, l11, l13, Long.valueOf(j10)));
                    } else {
                        emptyList = CollectionsKt.emptyList();
                    }
                    list = CollectionsKt.w0(CollectionsKt.h0(CollectionsKt.h0(arrayList2, arrayList5), emptyList), new rL());
                }
            }
            me2.b(mp, list);
            function0.invoke();
            return;
        }
        String str2 = Me.f35928K;
        me2.b(mp, (List) null);
        function0.invoke();
    }
}
