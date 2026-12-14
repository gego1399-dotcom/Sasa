package com.incognia.internal;

import A.B;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* loaded from: classes.dex */
public final class pVN extends Lambda implements Function1 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ Vpc f37861W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f37862b;

    /* renamed from: f9, reason: collision with root package name */
    public final /* synthetic */ LinkedHashMap f37863f9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pVN(ArrayList arrayList, Vpc vpc, LinkedHashMap linkedHashMap) {
        super(1);
        this.f37862b = arrayList;
        this.f37861W = vpc;
        this.f37863f9 = linkedHashMap;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        this.f37862b.add(str);
        int E12 = StringsKt.E1(str, ":", 0, false, 6);
        if (E12 != -1) {
            Vpc vpc = this.f37861W;
            String obj2 = StringsKt.g2(str.substring(0, E12)).toString();
            vpc.getClass();
            if (kotlin.text.p.m1(obj2, "[", false) && kotlin.text.p.d1(obj2, "]", false)) {
                obj2 = B.i(1, 1, obj2);
            }
            Vpc vpc2 = this.f37861W;
            String obj3 = StringsKt.g2(str.substring(E12 + 1)).toString();
            vpc2.getClass();
            if (kotlin.text.p.m1(obj3, "[", false) && kotlin.text.p.d1(obj3, "]", false)) {
                obj3 = B.i(1, 1, obj3);
            }
            this.f37863f9.put(obj2, obj3);
        }
        return Unit.INSTANCE;
    }
}
