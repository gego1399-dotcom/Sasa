package com.checkout.address.model;

import A0.C0076u;
import P9.m;
import V9.c;
import V9.e;
import V9.f;
import V9.g;
import W9.p;
import Y9.a;
import Z9.d;
import aa.C1137c;
import aa.C1138d;
import android.content.Context;
import com.checkout.address.model.AddressFieldItem;
import com.checkout.components.interfaces.model.AddressField;
import com.checkout.components.interfaces.model.contact.Address;
import com.checkout.components.interfaces.model.contact.ContactData;
import com.checkout.components.interfaces.model.contact.Country;
import com.checkout.components.interfaces.model.contact.Name;
import com.checkout.components.interfaces.model.contact.Phone;
import com.checkout.components.interfaces.uicustomisation.designtoken.DefaultColors;
import com.checkout.components.ui.utils.extensions.Utils;
import d1.M;
import da.C2877a;
import da.C2878b;
import da.C2880d;
import ea.AbstractC3191b;
import j7.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t0.C4834o;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\bÁ\u0002\u0018\u00002\u00020\u0001J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0012\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0018\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010%\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010+\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u00101\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u00104\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b2\u0010.\u001a\u0004\b3\u00100¨\u00065"}, d2 = {"Lcom/checkout/address/model/Fixtures;", "", "Landroid/content/Context;", "context", "Lj7/b;", "styleUtils", "(Landroid/content/Context;)Lj7/b;", "Lcom/checkout/components/interfaces/model/contact/ContactData;", "a", "Lcom/checkout/components/interfaces/model/contact/ContactData;", "getCONTACT_DATA", "()Lcom/checkout/components/interfaces/model/contact/ContactData;", "CONTACT_DATA", "LV9/g;", "b", "LV9/g;", "getINPUT_FIELD_STYLE_MAPPER", "()LV9/g;", "INPUT_FIELD_STYLE_MAPPER", "LV9/f;", "c", "LV9/f;", "getINPUT_FIELD_STATE_MAPPER", "()LV9/f;", "INPUT_FIELD_STATE_MAPPER", "", "Lcom/checkout/address/model/AddressFieldItem;", "d", "Ljava/util/List;", "getADDRESS_FIELD_ITEM_LIST", "()Ljava/util/List;", "ADDRESS_FIELD_ITEM_LIST", "Laa/c;", "e", "Laa/c;", "getBUTTON_STYLE", "()Laa/c;", "BUTTON_STYLE", "LY9/c;", "f", "LY9/c;", "getBUTTON_STATE", "()LY9/c;", "BUTTON_STATE", "LW9/p;", "g", "LW9/p;", "getTEXT_LABEL_ITEM", "()LW9/p;", "TEXT_LABEL_ITEM", "h", "getERROR_LABEL_ITEM", "ERROR_LABEL_ITEM", "address_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class Fixtures {
    public static final int $stable;
    public static final Fixtures INSTANCE = new Fixtures();

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    private static final ContactData CONTACT_DATA = new ContactData(new Address(Country.JAPAN, "123 Main St", "Sakura apartments", "Shanghai", "Tokyo", "100-0001"), new Phone(Country.UNITED_KINGDOM, "123456789"), new Name("First", "Last"), "test@example.com");

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final g INPUT_FIELD_STYLE_MAPPER = new g(new m(2));

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final f INPUT_FIELD_STATE_MAPPER = new f(new c());

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final List ADDRESS_FIELD_ITEM_LIST;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final C1137c BUTTON_STYLE;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final Y9.c BUTTON_STATE;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final p TEXT_LABEL_ITEM;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static final p ERROR_LABEL_ITEM;

    static {
        AddressField.AddressLine1 addressLine1 = new AddressField.AddressLine1(false, 1, null);
        e eVar = AbstractC3191b.f44012b;
        d dVar = AbstractC3191b.f44011a;
        AddressFieldItem.Standard standard = new AddressFieldItem.Standard(addressLine1, eVar.a(dVar), new a());
        AddressFieldItem.Standard copy$default = AddressFieldItem.Standard.copy$default(standard, new AddressField.AddressLine2(false, 1, null), null, null, 6, null);
        AddressFieldItem.Phone phone = new AddressFieldItem.Phone(new AddressField.Phone(false, 1, null), eVar.a(dVar), new a(), eVar.a(dVar), new a());
        ADDRESS_FIELD_ITEM_LIST = CollectionsKt.listOf(phone, standard, copy$default, phone);
        long j10 = C0076u.f324f;
        long j11 = C0076u.f322d;
        C1138d c1138d = new C1138d(0, 127, null);
        O.f a2 = O.g.a(8);
        long j12 = C0076u.f325g;
        BUTTON_STYLE = new C1137c(j10, j12, j12, j11, C0076u.f321c, c1138d, a2, C4834o.f54997a);
        BUTTON_STATE = new Y9.c(new Y9.d(androidx.compose.runtime.d.j("test button"), 6), androidx.compose.runtime.d.j(Boolean.TRUE));
        TEXT_LABEL_ITEM = new p(new C1138d(0, 127, null), new Y9.d(androidx.compose.runtime.d.j("Test label"), 6));
        ERROR_LABEL_ITEM = new p(new C1138d(0, 95, new M(Utils.INSTANCE.m15toComposeColorvNxB06k(DefaultColors.ERROR), 0L, null, null, null, 0L, 0, 0L, 0, 16777214)), new Y9.d(androidx.compose.runtime.d.j("Error label"), 6));
        $stable = 8;
    }

    private Fixtures() {
    }

    public final List<AddressFieldItem> getADDRESS_FIELD_ITEM_LIST() {
        return ADDRESS_FIELD_ITEM_LIST;
    }

    public final Y9.c getBUTTON_STATE() {
        return BUTTON_STATE;
    }

    public final C1137c getBUTTON_STYLE() {
        return BUTTON_STYLE;
    }

    public final ContactData getCONTACT_DATA() {
        return CONTACT_DATA;
    }

    public final p getERROR_LABEL_ITEM() {
        return ERROR_LABEL_ITEM;
    }

    public final f getINPUT_FIELD_STATE_MAPPER() {
        return INPUT_FIELD_STATE_MAPPER;
    }

    public final g getINPUT_FIELD_STYLE_MAPPER() {
        return INPUT_FIELD_STYLE_MAPPER;
    }

    public final p getTEXT_LABEL_ITEM() {
        return TEXT_LABEL_ITEM;
    }

    public final b styleUtils(Context context) {
        Intrinsics.d(context, "context");
        return new b(new B9.m(context, null, 3), null, new C2878b(new C2877a(context, null), null, new C2880d(null)), new C2880d(null));
    }
}
