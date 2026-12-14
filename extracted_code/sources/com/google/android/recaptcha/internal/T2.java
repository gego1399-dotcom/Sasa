package com.google.android.recaptcha.internal;

import B.C0136g;
import dl.InterfaceC3061p0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class T2 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f32020j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f32021k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ O2 f32022l;
    public final /* synthetic */ String m;
    public final /* synthetic */ C2584x4 n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C2501o1 f32023o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T2(O2 o22, String str, C2584x4 c2584x4, C2501o1 c2501o1, Continuation continuation) {
        super(2, continuation);
        this.f32022l = o22;
        this.m = str;
        this.n = c2584x4;
        this.f32023o = c2501o1;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        T2 t22 = new T2(this.f32022l, this.m, this.n, this.f32023o, continuation);
        t22.f32021k = obj;
        return t22;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((T2) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f32020j;
        O2 o22 = this.f32022l;
        ResultKt.a(obj);
        if (i10 == 0) {
            dl.G g8 = (dl.G) this.f32021k;
            ArrayList arrayList = new ArrayList();
            LinkedHashMap linkedHashMap = (LinkedHashMap) o22.f31886e;
            String str = this.m;
            linkedHashMap.put(str, arrayList);
            ArrayList arrayList2 = new ArrayList();
            List list = (List) o22.f31884c;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list) {
                if (((Y2) obj2).d()) {
                    arrayList3.add(obj2);
                }
            }
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList2.add(dl.J.x(g8, null, null, new C0136g(this.n, (Y2) it.next(), str, this.f32023o, arrayList, null, 7), 3));
            }
            InterfaceC3061p0[] interfaceC3061p0Arr = (InterfaceC3061p0[]) arrayList2.toArray(new InterfaceC3061p0[0]);
            InterfaceC3061p0[] interfaceC3061p0Arr2 = (InterfaceC3061p0[]) Arrays.copyOf(interfaceC3061p0Arr, interfaceC3061p0Arr.length);
            this.f32020j = 1;
            if (kc.d.D(interfaceC3061p0Arr2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Result.Companion companion = Result.INSTANCE;
        return Result.m65boximpl(Result.m66constructorimpl(o22.f(this.m)));
    }
}
