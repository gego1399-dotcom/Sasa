package Gi;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class b extends Cj.h implements Function2 {

    /* renamed from: k, reason: collision with root package name */
    public Iterator f5741k;

    /* renamed from: l, reason: collision with root package name */
    public int[] f5742l;
    public int m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public int f5743o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f5744p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ c f5745q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, Continuation continuation) {
        super(2, continuation);
        this.f5745q = cVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        b bVar = new b(this.f5745q, continuation);
        bVar.f5744p = obj;
        return bVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((b) create((al.l) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0047  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x004c -> B:6:0x0070). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0066 -> B:5:0x006b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x003a -> B:7:0x0044). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r10.f5743o
            Gi.c r2 = r10.f5745q
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L26
            if (r1 != r4) goto L1e
            int r1 = r10.n
            int r5 = r10.m
            int[] r6 = r10.f5742l
            java.util.Iterator r7 = r10.f5741k
            java.lang.Object r8 = r10.f5744p
            al.l r8 = (al.l) r8
            kotlin.ResultKt.a(r11)
            goto L6b
        L1e:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L26:
            kotlin.ResultKt.a(r11)
            java.lang.Object r11 = r10.f5744p
            al.l r11 = (al.l) r11
            java.util.ArrayList r1 = r2.f5746a
            java.util.Iterator r1 = r1.iterator()
            r5 = r3
        L34:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L78
            java.lang.Object r6 = r1.next()
            int[] r6 = (int[]) r6
            r7 = r6
            r6 = r5
            r5 = r1
            r1 = r3
        L44:
            int r8 = r7.length
            if (r1 >= r8) goto L75
            int r8 = r2.a(r6)
            r9 = -1
            if (r8 == r9) goto L70
            java.lang.Integer r8 = new java.lang.Integer
            r8.<init>(r6)
            r10.f5744p = r11
            r10.f5741k = r5
            r10.f5742l = r7
            r10.m = r6
            r10.n = r1
            r10.f5743o = r4
            java.lang.Object r8 = r11.d(r8, r10)
            if (r8 != r0) goto L66
            return r0
        L66:
            r8 = r7
            r7 = r5
            r5 = r6
            r6 = r8
            r8 = r11
        L6b:
            r11 = r6
            r6 = r5
            r5 = r7
            r7 = r11
            r11 = r8
        L70:
            int r1 = r1 + 6
            int r6 = r6 + 6
            goto L44
        L75:
            r1 = r5
            r5 = r6
            goto L34
        L78:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: Gi.b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
