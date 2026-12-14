package V7;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.checkout.components.interfaces.api.PaymentMethodComponent;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class E extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public SnapshotStateList f16783j;

    /* renamed from: k, reason: collision with root package name */
    public Iterator f16784k;

    /* renamed from: l, reason: collision with root package name */
    public PaymentMethodComponent f16785l;
    public int m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ SnapshotStateList f16786o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ List f16787p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f16788q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ n8.k f16789r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(SnapshotStateList snapshotStateList, List list, boolean z5, n8.k kVar, Continuation continuation) {
        super(2, continuation);
        this.f16786o = snapshotStateList;
        this.f16787p = list;
        this.f16788q = z5;
        this.f16789r = kVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new E(this.f16786o, this.f16787p, this.f16788q, this.f16789r, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((E) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x004f -> B:5:0x0052). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            n8.k r0 = r10.f16789r
            p8.d r1 = r0.f52219a
            java.lang.Object r2 = Bj.h.getCOROUTINE_SUSPENDED()
            int r3 = r10.n
            r4 = 1
            androidx.compose.runtime.snapshots.SnapshotStateList r5 = r10.f16786o
            if (r3 == 0) goto L25
            if (r3 != r4) goto L1d
            int r3 = r10.m
            com.checkout.components.interfaces.api.PaymentMethodComponent r6 = r10.f16785l
            java.util.Iterator r7 = r10.f16784k
            androidx.compose.runtime.snapshots.SnapshotStateList r8 = r10.f16783j
            kotlin.ResultKt.a(r11)
            goto L52
        L1d:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L25:
            kotlin.ResultKt.a(r11)
            r5.clear()
            java.util.List r11 = r10.f16787p
            java.util.Iterator r11 = r11.iterator()
            r3 = 0
            r7 = r11
            r8 = r5
        L34:
            boolean r11 = r7.hasNext()
            if (r11 == 0) goto L67
            java.lang.Object r11 = r7.next()
            r6 = r11
            com.checkout.components.interfaces.api.PaymentMethodComponent r6 = (com.checkout.components.interfaces.api.PaymentMethodComponent) r6
            r10.f16783j = r8
            r10.f16784k = r7
            r10.f16785l = r6
            r10.m = r3
            r10.n = r4
            java.lang.Object r11 = r6.isAvailable(r10)
            if (r11 != r2) goto L52
            return r2
        L52:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L34
            com.checkout.components.interfaces.model.ComponentName r11 = r6.getName()
            kotlin.Pair r9 = new kotlin.Pair
            r9.<init>(r11, r6)
            r8.add(r9)
            goto L34
        L67:
            boolean r11 = r10.f16788q
            if (r11 != 0) goto La6
            java.lang.Object r11 = kotlin.collections.CollectionsKt.L(r5)
            kotlin.Pair r11 = (kotlin.Pair) r11
            if (r11 == 0) goto La6
            java.lang.Object r2 = r11.f50799a
            com.checkout.components.interfaces.model.ComponentName r2 = (com.checkout.components.interfaces.model.ComponentName) r2
            java.lang.Object r11 = r11.f50800b
            com.checkout.components.interfaces.api.PaymentMethodComponent r11 = (com.checkout.components.interfaces.api.PaymentMethodComponent) r11
            o2.d r3 = r1.f53878i
            p9.j r3 = r3.q()
            if (r3 == 0) goto L8e
            boolean r3 = r3 instanceof p9.C4573g
            if (r3 == 0) goto L88
            goto L8e
        L88:
            D.c r2 = r0.f52220b
            r2.invoke(r11)
            goto La6
        L8e:
            o2.d r11 = r1.f53878i
            p9.g r3 = new p9.g
            r3.<init>(r2)
            java.lang.Object r11 = r11.f53358b
            h0.b0 r11 = (h0.InterfaceC3475b0) r11
            h0.H0 r11 = (h0.H0) r11
            java.lang.Object r2 = r11.getValue()
            p9.j r2 = (p9.InterfaceC4576j) r2
            if (r2 != 0) goto La6
            r11.setValue(r3)
        La6:
            boolean r11 = r0.f52223e
            if (r11 == 0) goto Lab
            goto Lb8
        Lab:
            r0.f52223e = r4
            G8.o r11 = r1.f53875f
            kotlin.jvm.functions.Function1 r11 = r11.f5626a
            if (r11 == 0) goto Lb8
            n8.a r0 = r0.f52221c
            r11.invoke(r0)
        Lb8:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: V7.E.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
