package com.checkout.address.ui.view;

import G.j;
import L8.a;
import W9.p;
import android.content.Context;
import android.content.Intent;
import androidx.compose.runtime.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.checkout.address.ui.edit.AddressEditActivity;
import com.checkout.components.interfaces.data.PrimitiveStateFlowRepository;
import com.checkout.components.interfaces.localisation.ComponentTranslationKey;
import com.checkout.components.interfaces.localisation.ContextExtensionsKt;
import com.checkout.components.interfaces.model.AddressComponentConfig;
import com.checkout.components.interfaces.model.ComponentName;
import com.checkout.components.interfaces.model.contact.ContactData;
import com.checkout.components.ui.utils.extensions.Utils;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3500o;
import h0.W;
import i7.C3704a;
import j7.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import l7.h;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import q1.t;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001ag\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00052\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0002j\u0002`\b2\u0006\u0010\u000b\u001a\u00020\n2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/checkout/components/interfaces/model/AddressComponentConfig;", "config", "LL8/a;", "LZ9/f;", "LY9/b;", "Lcom/checkout/components/ui/mapper/InputFieldStateMapper;", "stateMapper", "Laa/b;", "Lcom/checkout/components/ui/mapper/InputFieldViewStyleMapper;", "styleMapper", "Lj7/b;", "styleUtils", "Lcom/checkout/components/interfaces/data/PrimitiveStateFlowRepository;", "", "errorMessageRepository", "LW9/p;", "errorLabelItem", "", "AddressButtonView", "(Lcom/checkout/components/interfaces/model/AddressComponentConfig;LL8/a;LL8/a;Lj7/b;Lcom/checkout/components/interfaces/data/PrimitiveStateFlowRepository;LW9/p;Lh0/o;I)V", "address_standardRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AddressButtonViewKt {
    public static final void AddressButtonView(AddressComponentConfig config, a stateMapper, a styleMapper, b styleUtils, PrimitiveStateFlowRepository<String> errorMessageRepository, p errorLabelItem, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        InterfaceC3475b0 interfaceC3475b0;
        Intrinsics.d(config, "config");
        Intrinsics.d(stateMapper, "stateMapper");
        Intrinsics.d(styleMapper, "styleMapper");
        Intrinsics.d(styleUtils, "styleUtils");
        Intrinsics.d(errorMessageRepository, "errorMessageRepository");
        Intrinsics.d(errorLabelItem, "errorLabelItem");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(9662406);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s.f(config) : c3507s.h(config) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.h(stateMapper) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.h(styleMapper) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= (i10 & 4096) == 0 ? c3507s.f(styleUtils) : c3507s.h(styleUtils) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= (32768 & i10) == 0 ? c3507s.f(errorMessageRepository) : c3507s.h(errorMessageRepository) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((196608 & i10) == 0) {
            i11 |= (262144 & i10) == 0 ? c3507s.f(errorLabelItem) : c3507s.h(errorLabelItem) ? 131072 : 65536;
        }
        if (!c3507s.N(i11 & 1, (74899 & i11) != 74898)) {
            c3507s.Q();
            C3497m0 r5 = c3507s.r();
            if (r5 != null) {
                r5.f45846d = new C3704a(config, stateMapper, styleMapper, styleUtils, errorMessageRepository, errorLabelItem, i10, 0);
                return;
            }
            return;
        }
        ComponentName.Address name = config.getName();
        Context context = ContextExtensionsKt.toConfigContext((Context) c3507s.j(AndroidCompositionLocals_androidKt.f21099b), config.getLocale());
        t tVar = Utils.INSTANCE.isRtl(context) ? t.f54260b : t.f54259a;
        d.b(errorMessageRepository.getFlow(), c3507s, 0);
        Object K5 = c3507s.K();
        W w6 = C3498n.f45850a;
        if (K5 == w6) {
            name.getConfiguration();
            throw null;
        }
        InterfaceC3475b0 interfaceC3475b02 = (InterfaceC3475b0) K5;
        Object K9 = c3507s.K();
        if (K9 == w6) {
            K9 = d.j(null);
            c3507s.g0(K9);
        }
        InterfaceC3475b0 interfaceC3475b03 = (InterfaceC3475b0) K9;
        Object K10 = c3507s.K();
        if (K10 == w6) {
            K10 = new j();
            c3507s.g0(K10);
        }
        Object value = interfaceC3475b02.getValue();
        boolean d7 = ((i11 & 14) == 4 || ((i11 & 8) != 0 && c3507s.h(config))) | ((i11 & 7168) == 2048 || ((i11 & 4096) != 0 && c3507s.h(styleUtils))) | c3507s.d(tVar.ordinal()) | c3507s.h(styleMapper) | c3507s.h(stateMapper);
        Object K11 = c3507s.K();
        if (d7 || K11 == w6) {
            interfaceC3475b0 = interfaceC3475b02;
            h hVar = new h(interfaceC3475b0, config, styleUtils, tVar, styleMapper, stateMapper, interfaceC3475b03, null);
            c3507s.g0(hVar);
            K11 = hVar;
        } else {
            interfaceC3475b0 = interfaceC3475b02;
        }
        int i12 = ContactData.$stable;
        C3474b.f(c3507s, value, (Function2) K11);
        ContactData contactData = (ContactData) interfaceC3475b0.getValue();
        Intrinsics.d(context, "context");
        Intent intent = new Intent(context, (Class<?>) AddressEditActivity.class);
        ComponentName.Address name2 = config.getName();
        intent.putExtra("EXTRA_KEY_CONTACT_DATA", contactData);
        intent.putExtra("EXTRA_KEY_LOCALE", config.getLocale());
        Map<ComponentTranslationKey, String> translation = config.getTranslation();
        intent.putExtra("EXTRA_KEY_TRANSLATION", translation != null ? new HashMap(translation) : null);
        intent.putExtra("EXTRA_KEY_DESIGN_TOKENS", config.getAppearance());
        new ArrayList();
        name2.getConfiguration();
        throw null;
    }
}
