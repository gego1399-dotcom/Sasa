package m9;

import aa.C1138d;
import ca.C1599a;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.interfaces.uicustomisation.font.Font;
import com.checkout.components.interfaces.uicustomisation.font.FontWeight;
import com.checkout.components.ui.utils.extensions.Utils;
import com.talabat.R;

/* loaded from: classes3.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final B9.m f51735a;

    /* renamed from: b, reason: collision with root package name */
    public final DesignTokens f51736b;

    /* renamed from: c, reason: collision with root package name */
    public final Z9.c f51737c;

    /* renamed from: d, reason: collision with root package name */
    public final Z9.c f51738d;

    static {
        int i10 = DesignTokens.$stable;
    }

    public l(B9.m mVar, DesignTokens designTokens) {
        this.f51735a = mVar;
        this.f51736b = designTokens;
        Integer valueOf = Integer.valueOf(R.drawable.cko_ic_info);
        Utils utils = Utils.INSTANCE;
        this.f51737c = new Z9.c(valueOf, Long.valueOf(utils.secondaryColor(designTokens)), null, null, null, 252);
        this.f51738d = new Z9.c(Integer.valueOf(R.drawable.cko_ic_card), Long.valueOf(utils.primaryColor(designTokens)), null, 40, null, 244);
    }

    public final W9.p a(String str, long j10, Font font) {
        Z9.g h6 = C1599a.h(str, j10, font, null, null, null, 242);
        Y9.d b7 = V9.h.b(h6);
        Z9.h hVar = h6.f19220c;
        return new W9.p(new C1138d(hVar.f19228g, 87, Ol.d.N(hVar, false)), b7);
    }

    public final W9.p b() {
        String a2 = this.f51735a.a(R.string.cko_tag_default);
        Utils utils = Utils.INSTANCE;
        DesignTokens designTokens = this.f51736b;
        return a(a2, utils.primaryColor(designTokens), Font.copy$default(utils.footnoteFont(designTokens), null, null, FontWeight.Medium, 0, null, null, 59, null));
    }

    public final W9.p c() {
        String a2 = this.f51735a.a(R.string.cko_tag_expired);
        Utils utils = Utils.INSTANCE;
        DesignTokens designTokens = this.f51736b;
        return a(a2, utils.inverseColor(designTokens), Font.copy$default(utils.footnoteFont(designTokens), null, null, FontWeight.Medium, 0, null, null, 59, null));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final W9.p d(m9.q r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof m9.p
            r1 = 0
            r2 = 2131952119(0x7f1301f7, float:1.9540672E38)
            B9.m r3 = r4.f51735a
            if (r0 == 0) goto L57
            m9.p r5 = (m9.p) r5
            com.checkout.components.ui.model.CardScheme r5 = r5.f51747a
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.d(r5, r0)
            int[] r0 = fa.AbstractC3286a.f44642a
            int r5 = r5.ordinal()
            r5 = r0[r5]
            switch(r5) {
                case 1: goto L42;
                case 2: goto L3f;
                case 3: goto L3c;
                case 4: goto L39;
                case 5: goto L36;
                case 6: goto L33;
                case 7: goto L30;
                case 8: goto L2d;
                case 9: goto L2a;
                case 10: goto L27;
                case 11: goto L24;
                case 12: goto L44;
                default: goto L1e;
            }
        L1e:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        L24:
            java.lang.String r1 = "Visa"
            goto L44
        L27:
            java.lang.String r1 = "UnionPay"
            goto L44
        L2a:
            java.lang.String r1 = "Mastercard"
            goto L44
        L2d:
            java.lang.String r1 = "Maestro"
            goto L44
        L30:
            java.lang.String r1 = "Mada"
            goto L44
        L33:
            java.lang.String r1 = "JCB"
            goto L44
        L36:
            java.lang.String r1 = "Jaywan"
            goto L44
        L39:
            java.lang.String r1 = "Discover"
            goto L44
        L3c:
            java.lang.String r1 = "Diners Club"
            goto L44
        L3f:
            java.lang.String r1 = "Cartes Bancaires"
            goto L44
        L42:
            java.lang.String r1 = "American Express"
        L44:
            if (r1 == 0) goto L52
            r5 = 2131952023(0x7f130197, float:1.9540477E38)
            java.lang.String[] r0 = new java.lang.String[]{r1}
            java.lang.String r5 = r3.b(r5, r0)
            goto L8c
        L52:
            java.lang.String r5 = r3.a(r2)
            goto L8c
        L57:
            boolean r0 = r5 instanceof m9.o
            if (r0 == 0) goto L6b
            m9.o r5 = (m9.o) r5
            com.checkout.components.interfaces.model.CardTypeName r5 = r5.f51746a
            if (r5 == 0) goto L66
            java.lang.String r5 = Cm.l.m(r5, r3)
            goto L8c
        L66:
            java.lang.String r5 = r3.a(r2)
            goto L8c
        L6b:
            boolean r0 = r5 instanceof m9.n
            if (r0 == 0) goto L86
            m9.n r5 = (m9.n) r5
            java.lang.String r5 = r5.f51745a
            if (r5 == 0) goto L81
            boolean r0 = kotlin.text.StringsKt.G1(r5)
            if (r0 != 0) goto L7c
            r1 = r5
        L7c:
            if (r1 != 0) goto L7f
            goto L81
        L7f:
            r5 = r1
            goto L8c
        L81:
            java.lang.String r5 = r3.a(r2)
            goto L8c
        L86:
            if (r5 != 0) goto L9d
            java.lang.String r5 = r3.a(r2)
        L8c:
            com.checkout.components.ui.utils.extensions.Utils r0 = com.checkout.components.ui.utils.extensions.Utils.INSTANCE
            com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens r1 = r4.f51736b
            long r2 = r0.secondaryColor(r1)
            com.checkout.components.interfaces.uicustomisation.font.Font r0 = r0.footnoteFont(r1)
            W9.p r5 = r4.a(r5, r2, r0)
            return r5
        L9d:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: m9.l.d(m9.q):W9.p");
    }
}
