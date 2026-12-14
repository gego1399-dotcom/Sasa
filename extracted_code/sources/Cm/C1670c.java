package cm;

import Cj.h;
import al.l;
import dm.C3074a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: cm.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1670c extends h implements Function2 {

    /* renamed from: k, reason: collision with root package name */
    public int f24126k;

    /* renamed from: l, reason: collision with root package name */
    public int f24127l;
    public int m;
    public /* synthetic */ Object n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C3074a f24128o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1670c(C3074a c3074a, Continuation continuation) {
        super(2, continuation);
        this.f24128o = c3074a;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        C1670c c1670c = new C1670c(this.f24128o, continuation);
        c1670c.n = obj;
        return c1670c;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C1670c) create((l) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0077 -> B:5:0x007a). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r7.m
            dm.a r2 = r7.f24128o
            r3 = 1
            if (r1 == 0) goto L21
            if (r1 != r3) goto L19
            int r1 = r7.f24127l
            int r4 = r7.f24126k
            java.lang.Object r5 = r7.n
            al.l r5 = (al.l) r5
            kotlin.ResultKt.a(r8)
            goto L7a
        L19:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L21:
            kotlin.ResultKt.a(r8)
            java.lang.Object r8 = r7.n
            al.l r8 = (al.l) r8
            r1 = r2
            com.google.android.gms.internal.location.q r1 = (com.google.android.gms.internal.identity.C2111q) r1
            r1.getClass()
            java.lang.Object r1 = r1.f29522b
            org.w3c.dom.Node r1 = (org.w3c.dom.Node) r1
            org.w3c.dom.NodeList r1 = r1.getChildNodes()
            int r1 = r1.getLength()
            r4 = 0
            r5 = r8
        L3c:
            if (r4 >= r1) goto L7c
            r8 = r2
            com.google.android.gms.internal.location.q r8 = (com.google.android.gms.internal.identity.C2111q) r8
            r8.getClass()
            java.lang.Object r8 = r8.f29522b
            org.w3c.dom.Node r8 = (org.w3c.dom.Node) r8
            org.w3c.dom.NodeList r6 = r8.getChildNodes()
            r6.getLength()
            org.w3c.dom.NodeList r8 = r8.getChildNodes()
            org.w3c.dom.Node r8 = r8.item(r4)
            boolean r6 = r8 instanceof org.w3c.dom.Element
            if (r6 == 0) goto L63
            dm.a r6 = new dm.a
            org.w3c.dom.Element r8 = (org.w3c.dom.Element) r8
            r6.<init>(r8)
            goto L6b
        L63:
            com.google.android.gms.internal.location.q r6 = new com.google.android.gms.internal.location.q
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            r6.<init>(r8)
        L6b:
            r7.n = r5
            r7.f24126k = r4
            r7.f24127l = r1
            r7.m = r3
            java.lang.Object r8 = r5.d(r6, r7)
            if (r8 != r0) goto L7a
            return r0
        L7a:
            int r4 = r4 + r3
            goto L3c
        L7c:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: cm.C1670c.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
