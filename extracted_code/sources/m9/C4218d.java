package m9;

import D.I;
import G8.w;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* renamed from: m9.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4218d {

    /* renamed from: d, reason: collision with root package name */
    public static final Qj.g f51710d = new Qj.g(1, 12, 1);

    /* renamed from: e, reason: collision with root package name */
    public static final Qj.g f51711e = new Qj.g(0, 99, 1);

    /* renamed from: a, reason: collision with root package name */
    public final C4215a f51712a = (C4215a) new I(0, C4215a.f51701c, k9.m.class, "today", "today()Lcom/checkout/components/merchantstoredcards/model/ExpiryReference;", 0, 17).invoke();

    /* renamed from: b, reason: collision with root package name */
    public final List f51713b = CollectionsKt.emptyList();

    /* renamed from: c, reason: collision with root package name */
    public final List f51714c = CollectionsKt.emptyList();

    public C4218d(w wVar) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0074, code lost:
    
        if (r3.contains(r4) == false) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final m9.C4217c a(com.checkout.components.interfaces.model.paymentsession.StoredCardInstrument r7) {
        /*
            r6 = this;
            java.lang.String r0 = "instrument"
            kotlin.jvm.internal.Intrinsics.d(r7, r0)
            m9.c r0 = new m9.c
            java.lang.Integer r1 = r7.getExpiryMonth()
            r2 = 0
            if (r1 == 0) goto L48
            int r3 = r1.intValue()
            Qj.g r4 = m9.C4218d.f51710d
            int r5 = r4.f12957a
            int r4 = r4.f12958b
            if (r3 > r4) goto L1d
            if (r5 > r3) goto L1d
            goto L1e
        L1d:
            r1 = r2
        L1e:
            if (r1 == 0) goto L48
            int r1 = r1.intValue()
            java.lang.Integer r3 = r7.getExpiryYear()
            if (r3 == 0) goto L48
            int r3 = r3.intValue()
            Qj.g r4 = m9.C4218d.f51711e
            int r5 = r4.f12957a
            int r4 = r4.f12958b
            if (r3 > r4) goto L3a
            if (r5 > r3) goto L3a
            int r3 = r3 + 2000
        L3a:
            m9.a r4 = r6.f51712a
            int r5 = r4.f51702a
            if (r3 < r5) goto L46
            if (r3 != r5) goto L48
            int r3 = r4.f51703b
            if (r1 >= r3) goto L48
        L46:
            r1 = 1
            goto L49
        L48:
            r1 = 0
        L49:
            java.util.List r3 = r6.f51713b
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto L52
            goto L77
        L52:
            java.lang.String r4 = r7.getScheme()
            if (r4 == 0) goto L77
            boolean r5 = kotlin.text.StringsKt.G1(r4)
            if (r5 != 0) goto L5f
            goto L60
        L5f:
            r4 = r2
        L60:
            if (r4 != 0) goto L63
            goto L77
        L63:
            com.checkout.components.ui.model.CardScheme r4 = za.i.q0(r4)
            if (r4 != 0) goto L6b
            com.checkout.components.ui.model.CardScheme r4 = com.checkout.components.ui.model.CardScheme.UNKNOWN
        L6b:
            m9.p r5 = new m9.p
            r5.<init>(r4)
            boolean r3 = r3.contains(r4)
            if (r3 != 0) goto L77
            goto L78
        L77:
            r5 = r2
        L78:
            if (r5 == 0) goto L7c
            r2 = r5
            goto Lb0
        L7c:
            java.util.List r3 = r6.f51714c
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto L85
            goto Lb0
        L85:
            java.lang.String r7 = r7.getCardType()
            if (r7 == 0) goto Lb0
            boolean r4 = kotlin.text.StringsKt.G1(r7)
            if (r4 != 0) goto L92
            goto L93
        L92:
            r7 = r2
        L93:
            if (r7 != 0) goto L96
            goto Lb0
        L96:
            com.checkout.components.interfaces.model.CardTypeName$Companion r4 = com.checkout.components.interfaces.model.CardTypeName.INSTANCE
            com.checkout.components.interfaces.model.CardTypeName r7 = r4.fromString(r7)
            if (r7 != 0) goto La5
            m9.o r7 = new m9.o
            r7.<init>(r2)
            r2 = r7
            goto Lb0
        La5:
            boolean r3 = r3.contains(r7)
            if (r3 != 0) goto Lb0
            m9.o r2 = new m9.o
            r2.<init>(r7)
        Lb0:
            r0.<init>(r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: m9.C4218d.a(com.checkout.components.interfaces.model.paymentsession.StoredCardInstrument):m9.c");
    }
}
