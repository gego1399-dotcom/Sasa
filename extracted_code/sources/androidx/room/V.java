package androidx.room;

import gl.InterfaceC3448j;
import kotlin.jvm.internal.Ref;

/* loaded from: classes.dex */
public final class V implements InterfaceC3448j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f22397a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3448j f22398b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String[] f22399c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int[] f22400d;

    public V(Ref.ObjectRef objectRef, InterfaceC3448j interfaceC3448j, String[] strArr, int[] iArr) {
        this.f22397a = objectRef;
        this.f22398b = interfaceC3448j;
        this.f22399c = strArr;
        this.f22400d = iArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
    
        if (r6.emit(r15, r0) == r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0094, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0092, code lost:
    
        if (r6.emit(r15, r0) == r1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    @Override // gl.InterfaceC3448j
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(int[] r14, kotlin.coroutines.Continuation r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof androidx.room.U
            if (r0 == 0) goto L13
            r0 = r15
            androidx.room.U r0 = (androidx.room.U) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            androidx.room.U r0 = new androidx.room.U
            r0.<init>(r13, r15)
        L18:
            java.lang.Object r15 = r0.f22395k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            kotlin.jvm.internal.Ref$ObjectRef r3 = r13.f22397a
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L39
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2b
            goto L33
        L2b:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L33:
            int[] r14 = r0.f22394j
            kotlin.ResultKt.a(r15)
            goto L95
        L39:
            kotlin.ResultKt.a(r15)
            java.lang.Object r15 = r3.f50892a
            java.lang.String[] r2 = r13.f22399c
            gl.j r6 = r13.f22398b
            if (r15 != 0) goto L53
            java.util.Set r15 = kotlin.collections.ArraysKt.o0(r2)
            r0.f22394j = r14
            r0.m = r5
            java.lang.Object r15 = r6.emit(r15, r0)
            if (r15 != r1) goto L95
            goto L94
        L53:
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            int r5 = r2.length
            r7 = 0
            r8 = r7
        L5b:
            if (r7 >= r5) goto L80
            r9 = r2[r7]
            int r10 = r8 + 1
            java.lang.Object r11 = r3.f50892a
            if (r11 == 0) goto L78
            int[] r11 = (int[]) r11
            int[] r12 = r13.f22400d
            r8 = r12[r8]
            r11 = r11[r8]
            r8 = r14[r8]
            if (r11 == r8) goto L74
            r15.add(r9)
        L74:
            int r7 = r7 + 1
            r8 = r10
            goto L5b
        L78:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "Required value was null."
            r14.<init>(r15)
            throw r14
        L80:
            boolean r2 = r15.isEmpty()
            if (r2 != 0) goto L95
            java.util.Set r15 = kotlin.collections.CollectionsKt.K0(r15)
            r0.f22394j = r14
            r0.m = r4
            java.lang.Object r15 = r6.emit(r15, r0)
            if (r15 != r1) goto L95
        L94:
            return r1
        L95:
            r3.f50892a = r14
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.V.emit(int[], kotlin.coroutines.Continuation):java.lang.Object");
    }
}
