package c7;

import A.B;
import P.Y;
import W9.h;
import Z9.d;
import aa.C1135a;
import aa.C1136b;
import ca.C1599a;
import com.checkout.address.model.AddressFieldItem;
import com.checkout.components.interfaces.model.AddressField;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.talabat.R;
import j0.f;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: c7.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1597a implements L8.a {

    /* renamed from: a, reason: collision with root package name */
    public final DesignTokens f23586a;

    /* renamed from: b, reason: collision with root package name */
    public final L8.a f23587b;

    /* renamed from: c, reason: collision with root package name */
    public final L8.a f23588c;

    /* renamed from: d, reason: collision with root package name */
    public final O8.a f23589d;

    public C1597a(DesignTokens designTokens, L8.a aVar, L8.a aVar2, O8.a aVar3) {
        this.f23586a = designTokens;
        this.f23587b = aVar;
        this.f23588c = aVar2;
        this.f23589d = aVar3;
    }

    public static d b(C1597a c1597a, String str, int i10, h hVar, int i11) {
        if ((i11 & 2) != 0) {
            i10 = 1;
        }
        int i12 = (i11 & 4) != 0 ? 6 : 7;
        if ((i11 & 8) != 0) {
            hVar = null;
        }
        return C1599a.c(C1599a.f23651a, str, c1597a.f23586a, hVar, new Y(i10, i12, 115), null, 16);
    }

    @Override // L8.a
    public final Object a(Object obj) {
        d d7;
        AddressField from = (AddressField) obj;
        Intrinsics.d(from, "from");
        C1599a c1599a = C1599a.f23651a;
        boolean z5 = from instanceof AddressField.AddressLine1;
        DesignTokens designTokens = this.f23586a;
        O8.a aVar = this.f23589d;
        if (z5) {
            d7 = b(this, f.h(aVar.a(R.string.cko_address_address_line1), c(from)), 0, null, 14);
        } else if (from instanceof AddressField.AddressLine2) {
            d7 = b(this, f.h(aVar.a(R.string.cko_address_address_line2), c(from)), 0, null, 14);
        } else if (from instanceof AddressField.City) {
            d7 = b(this, f.h(aVar.a(R.string.cko_address_city), c(from)), 0, null, 14);
        } else if (from instanceof AddressField.Email) {
            d7 = b(this, f.h(aVar.a(R.string.cko_form_email), c(from)), 6, null, 12);
        } else if (from instanceof AddressField.FirstName) {
            d7 = b(this, f.h(aVar.a(R.string.cko_form_first_name), c(from)), 0, null, 14);
        } else if (from instanceof AddressField.LastName) {
            d7 = b(this, f.h(aVar.a(R.string.cko_form_last_name), c(from)), 0, null, 14);
        } else if (from instanceof AddressField.Phone) {
            d7 = b(this, f.h(aVar.a(R.string.cko_form_phone_number), c(from)), 4, new h(10, 4, 16, 2, 0), 4);
        } else if (from instanceof AddressField.State) {
            String c2 = c(from);
            d7 = c1599a.d(new h(10, 16, 16, 2, 0), aVar.a(R.string.cko_address_state) + c2, designTokens);
        } else if (from instanceof AddressField.Zip) {
            d7 = b(this, f.h(aVar.a(R.string.cko_address_zip), c(from)), 1, null, 8);
        } else {
            if (!(from instanceof AddressField.Country)) {
                throw new NoWhenBranchMatchedException();
            }
            d7 = c1599a.d(new h(10, 16, 16, 2, 0), aVar.a(R.string.cko_address_country), designTokens);
        }
        L8.a aVar2 = this.f23587b;
        C1135a c1135a = (C1135a) aVar2.a(d7);
        L8.a aVar3 = this.f23588c;
        Y9.a aVar4 = (Y9.a) aVar3.a(d7);
        if (!(from instanceof AddressField.Phone)) {
            return from instanceof AddressField.Country ? new AddressFieldItem.Standard(from, C1135a.a(c1135a, C1136b.a(c1135a.f19861a, null, null, null, null, 32761)), aVar4) : new AddressFieldItem.Standard(from, c1135a, aVar4);
        }
        AddressField.Phone phone = (AddressField.Phone) from;
        d d8 = c1599a.d(new h(10, 16, 0, 10, 0), aVar.a(R.string.cko_address_country), designTokens);
        C1135a c1135a2 = (C1135a) aVar2.a(d8);
        return new AddressFieldItem.Phone(phone, c1135a, aVar4, C1135a.a(c1135a2, C1136b.a(c1135a2.f19861a, null, null, null, null, 32761)), (Y9.a) aVar3.a(d8));
    }

    public final String c(AddressField addressField) {
        return addressField.getIsOptional() ? B.m(" (", this.f23589d.a(R.string.cko_form_optional), ")") : "";
    }
}
