package l9;

import B5.A;
import W9.p;
import Z9.c;
import com.checkout.components.interfaces.model.paymentsession.StoredCardInstrument;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.interfaces.uicustomisation.font.Font;
import com.checkout.components.interfaces.uicustomisation.font.FontWeight;
import com.checkout.components.paymentmethods.core.savedcard.model.SavedCardRowItem;
import com.checkout.components.paymentmethods.core.savedcard.model.SchemeImageStyle;
import com.checkout.components.ui.model.CardScheme;
import com.checkout.components.ui.utils.extensions.Utils;
import com.shakebugs.shake.internal.O2;
import com.talabat.R;
import k9.i;
import kotlin.jvm.internal.Intrinsics;
import m9.C4217c;
import m9.l;
import m9.q;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* renamed from: l9.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4146a implements L8.a {

    /* renamed from: a, reason: collision with root package name */
    public final l f51356a;

    /* renamed from: b, reason: collision with root package name */
    public final O2 f51357b;

    /* renamed from: c, reason: collision with root package name */
    public final i f51358c;

    /* renamed from: d, reason: collision with root package name */
    public final i f51359d;

    static {
        int i10 = DesignTokens.$stable;
    }

    public C4146a(l styles, O2 o22, i iVar, i iVar2) {
        Intrinsics.d(styles, "styles");
        this.f51356a = styles;
        this.f51357b = o22;
        this.f51358c = iVar;
        this.f51359d = iVar2;
    }

    @Override // L8.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final SavedCardRowItem a(StoredCardInstrument from) {
        CardScheme q02;
        Integer imageId;
        Integer imageId2;
        Intrinsics.d(from, "from");
        C4217c c4217c = (C4217c) this.f51357b.invoke(from);
        q qVar = c4217c.f51709b;
        String scheme = from.getScheme();
        c cVar = null;
        CardScheme q03 = scheme != null ? za.i.q0(scheme) : null;
        String instrumentReference = from.getInstrumentReference();
        String str = instrumentReference == null ? "" : instrumentReference;
        String bin = from.getBin();
        l lVar = this.f51356a;
        c cVar2 = (q03 == null || (imageId2 = q03.getImageId()) == null) ? lVar.f51738d : new c(Integer.valueOf(imageId2.intValue()), null, null, null, null, 254);
        String schemeLocal = from.getSchemeLocal();
        if (schemeLocal != null && (q02 = za.i.q0(schemeLocal)) != null) {
            if ((q02 != CardScheme.MADA && q02 != CardScheme.JAYWAN) || q02 == q03) {
                q02 = null;
            }
            if (q02 != null && (imageId = q02.getImageId()) != null) {
                cVar = new c(Integer.valueOf(imageId.intValue()), null, null, null, null, 254);
            }
        }
        SchemeImageStyle schemeImageStyle = new SchemeImageStyle(cVar2, cVar);
        boolean areEqual = Intrinsics.areEqual(from.isDefault(), Boolean.TRUE);
        boolean z5 = qVar == null;
        boolean z6 = c4217c.f51708a;
        p c2 = lVar.c();
        p b7 = lVar.b();
        String last4 = from.getLast4();
        DesignTokens designTokens = lVar.f51736b;
        String b8 = lVar.f51735a.b(R.string.cko_stored_card_number_mask, last4 != null ? last4 : "");
        Utils utils = Utils.INSTANCE;
        return new SavedCardRowItem(str, bin, schemeImageStyle, areEqual, z5, z6, c2, b7, lVar.a(b8, utils.primaryColor(designTokens), Font.copy$default(utils.subheadingFont(designTokens), null, null, FontWeight.SemiBold, 0, null, null, 59, null)), lVar.f51737c, lVar.d(qVar), new A(c4217c, this, from, 13), ((Boolean) this.f51358c.invoke(from)).booleanValue(), null, JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE, null);
    }
}
