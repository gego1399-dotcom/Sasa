package kotlin.text;

import androidx.room.I;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class b implements Iterator, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public int f50924a = -1;

    /* renamed from: b, reason: collision with root package name */
    public int f50925b;

    /* renamed from: c, reason: collision with root package name */
    public int f50926c;

    /* renamed from: d, reason: collision with root package name */
    public Qj.g f50927d;

    /* renamed from: e, reason: collision with root package name */
    public int f50928e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f50929f;

    public b(c cVar) {
        this.f50929f = cVar;
        int U10 = I.U(0, 0, cVar.f50930a.length());
        this.f50925b = U10;
        this.f50926c = U10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0018, code lost:
    
        if (r6 < r3) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            r7 = this;
            int r0 = r7.f50926c
            r1 = 0
            if (r0 >= 0) goto Lb
            r7.f50924a = r1
            r0 = 0
            r7.f50927d = r0
            return
        Lb:
            kotlin.text.c r2 = r7.f50929f
            int r3 = r2.f50931b
            r4 = -1
            r5 = 1
            if (r3 <= 0) goto L1a
            int r6 = r7.f50928e
            int r6 = r6 + r5
            r7.f50928e = r6
            if (r6 >= r3) goto L22
        L1a:
            java.lang.CharSequence r3 = r2.f50930a
            int r3 = r3.length()
            if (r0 <= r3) goto L34
        L22:
            Qj.g r0 = new Qj.g
            int r1 = r7.f50925b
            java.lang.CharSequence r2 = r2.f50930a
            int r2 = kotlin.text.StringsKt.C1(r2)
            r0.<init>(r1, r2, r5)
            r7.f50927d = r0
            r7.f50926c = r4
            goto L79
        L34:
            kotlin.jvm.functions.Function2 r0 = r2.f50932c
            java.lang.CharSequence r3 = r2.f50930a
            int r6 = r7.f50926c
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object r0 = r0.invoke(r3, r6)
            kotlin.Pair r0 = (kotlin.Pair) r0
            if (r0 != 0) goto L58
            Qj.g r0 = new Qj.g
            int r1 = r7.f50925b
            java.lang.CharSequence r2 = r2.f50930a
            int r2 = kotlin.text.StringsKt.C1(r2)
            r0.<init>(r1, r2, r5)
            r7.f50927d = r0
            r7.f50926c = r4
            goto L79
        L58:
            java.lang.Object r2 = r0.f50799a
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.Object r0 = r0.f50800b
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r3 = r7.f50925b
            Qj.g r3 = androidx.room.I.U1(r3, r2)
            r7.f50927d = r3
            int r2 = r2 + r0
            r7.f50925b = r2
            if (r0 != 0) goto L76
            r1 = r5
        L76:
            int r2 = r2 + r1
            r7.f50926c = r2
        L79:
            r7.f50924a = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.text.b.a():void");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f50924a == -1) {
            a();
        }
        return this.f50924a == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f50924a == -1) {
            a();
        }
        if (this.f50924a == 0) {
            throw new NoSuchElementException();
        }
        Qj.g gVar = this.f50927d;
        Intrinsics.b(gVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.f50927d = null;
        this.f50924a = -1;
        return gVar;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
