package b2;

import d2.C2847c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: b2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1443f extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public Iterator f22731j;

    /* renamed from: k, reason: collision with root package name */
    public C2847c f22732k;

    /* renamed from: l, reason: collision with root package name */
    public Object f22733l;
    public int m;
    public /* synthetic */ Object n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ List f22734o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ ArrayList f22735p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1443f(List list, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f22734o = list;
        this.f22735p = arrayList;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        C1443f c1443f = new C1443f(this.f22734o, this.f22735p, continuation);
        c1443f.n = obj;
        return c1443f;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C1443f) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x009a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0046  */
    /* JADX WARN: Type inference failed for: r11v7, types: [Kj.n, java.lang.Object] */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r10.m
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L31
            if (r1 == r3) goto L20
            if (r1 != r2) goto L18
            java.util.Iterator r1 = r10.f22731j
            java.lang.Object r4 = r10.n
            java.util.List r4 = (java.util.List) r4
            kotlin.ResultKt.a(r11)
            goto L40
        L18:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L20:
            java.lang.Object r1 = r10.f22733l
            d2.c r4 = r10.f22732k
            java.util.Iterator r5 = r10.f22731j
            java.lang.Object r6 = r10.n
            java.util.List r6 = (java.util.List) r6
            kotlin.ResultKt.a(r11)
            r9 = r6
            r6 = r4
            r4 = r9
            goto L62
        L31:
            kotlin.ResultKt.a(r11)
            java.lang.Object r11 = r10.n
            java.util.List r1 = r10.f22734o
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
            java.util.ArrayList r4 = r10.f22735p
        L40:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L9a
            java.lang.Object r5 = r1.next()
            d2.c r5 = (d2.C2847c) r5
            r10.n = r4
            r10.f22731j = r1
            r10.f22732k = r5
            r10.f22733l = r11
            r10.m = r3
            java.lang.Object r6 = r5.a(r11, r10)
            if (r6 != r0) goto L5d
            goto L95
        L5d:
            r9 = r1
            r1 = r11
            r11 = r6
            r6 = r5
            r5 = r9
        L62:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L98
            V7.N r11 = new V7.N
            r7 = 1
            r8 = 0
            r11.<init>(r6, r8, r7)
            r4.add(r11)
            r10.n = r4
            r10.f22731j = r5
            r10.f22732k = r8
            r10.f22733l = r8
            r10.m = r2
            java.lang.Object r11 = r6.f41732b
            d2.e r7 = new d2.e
            kotlin.Lazy r8 = r6.f41735e
            java.lang.Object r8 = r8.getValue()
            android.content.SharedPreferences r8 = (android.content.SharedPreferences) r8
            java.util.LinkedHashSet r6 = r6.f41736f
            r7.<init>(r8, r6)
            java.lang.Object r11 = r11.invoke(r7, r1, r10)
            if (r11 != r0) goto L96
        L95:
            return r0
        L96:
            r1 = r5
            goto L40
        L98:
            r11 = r1
            goto L96
        L9a:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.C1443f.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
