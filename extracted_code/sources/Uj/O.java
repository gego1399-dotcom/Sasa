package Uj;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class O extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f16265c = 1;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Q f16266d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ T f16267e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(Q q5, T t9) {
        super(0);
        this.f16266d = q5;
        this.f16267e = t9;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0023, code lost:
    
        if (((tk.EnumC4889a) r0.f10458c) == tk.EnumC4889a.MULTIFILE_CLASS_PART) goto L10;
     */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke() {
        /*
            r4 = this;
            int r0 = r4.f16265c
            switch(r0) {
                case 0: goto L44;
                default: goto L5;
            }
        L5:
            Uj.Q r0 = r4.f16266d
            Uj.t0 r0 = r0.f16271c
            Rj.x[] r1 = Uj.Q.f16270g
            r2 = 0
            r1 = r1[r2]
            java.lang.Object r0 = r0.invoke()
            fk.c r0 = (fk.c) r0
            r1 = 0
            if (r0 == 0) goto L26
            Ml.g r0 = r0.f44781b
            java.lang.Object r2 = r0.f10463h
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r0 = r0.f10458c
            tk.a r0 = (tk.EnumC4889a) r0
            tk.a r3 = tk.EnumC4889a.MULTIFILE_CLASS_PART
            if (r0 != r3) goto L26
            goto L27
        L26:
            r2 = r1
        L27:
            if (r2 == 0) goto L43
            int r0 = r2.length()
            if (r0 <= 0) goto L43
            Uj.T r0 = r4.f16267e
            java.lang.Class r0 = r0.f16276b
            java.lang.ClassLoader r0 = r0.getClassLoader()
            r1 = 47
            r3 = 46
            java.lang.String r1 = kotlin.text.p.j1(r2, r1, r3)
            java.lang.Class r1 = r0.loadClass(r1)
        L43:
            return r1
        L44:
            Uj.Q r0 = r4.f16266d
            Jk.o r0 = r0.c()
            r1 = 1
            Uj.T r2 = r4.f16267e
            java.util.Collection r0 = r2.n(r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Uj.O.invoke():java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(T t9, Q q5) {
        super(0);
        this.f16267e = t9;
        this.f16266d = q5;
    }
}
