package T9;

import B.I;
import V9.h;
import W9.p;
import W9.q;
import Z9.f;
import Z9.g;
import aa.C1136b;
import aa.C1138d;
import android.text.TextUtils;
import ba.AbstractC1512e;
import com.checkout.components.interfaces.model.contact.Country;
import com.checkout.components.ui.model.CountryPickerType;
import com.checkout.components.ui.utils.extensions.Utils;
import gl.a0;
import gl.l0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class d extends AbstractC1512e {

    /* renamed from: D, reason: collision with root package name */
    public static final Lazy f15713D = LazyKt.lazy(new Q5.a(12));

    /* renamed from: A, reason: collision with root package name */
    public final l0 f15714A;

    /* renamed from: B, reason: collision with root package name */
    public final W9.d f15715B;

    /* renamed from: C, reason: collision with root package name */
    public final long f15716C;

    /* renamed from: y, reason: collision with root package name */
    public final List f15717y;

    /* renamed from: z, reason: collision with root package name */
    public final l0 f15718z;

    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [Z9.c, Z9.e] */
    public d(L8.a inputFieldStateMapper, L8.a inputFieldStyleMapper, L8.a textLabelStyleMapper, h textLabelStateMapper, W9.c cVar, boolean z5, List allCountries) {
        q qVar;
        ?? r6;
        Intrinsics.d(inputFieldStateMapper, "inputFieldStateMapper");
        Intrinsics.d(inputFieldStyleMapper, "inputFieldStyleMapper");
        Intrinsics.d(textLabelStyleMapper, "textLabelStyleMapper");
        Intrinsics.d(textLabelStateMapper, "textLabelStateMapper");
        q qVar2 = cVar.f17804q;
        g gVar = qVar2.f17851a;
        Intrinsics.d(allCountries, "allCountries");
        this.f15717y = allCountries;
        l0 c2 = a0.c(allCountries);
        this.f15718z = c2;
        f fVar = cVar.n;
        Z9.c cVar2 = fVar.f19214j;
        Z9.c cVar3 = null;
        if (cVar2 != null) {
            qVar = qVar2;
            r6 = 0;
            cVar3 = Z9.c.a(cVar2, null, null, null, null, new I(28, this), null, 191);
        } else {
            qVar = qVar2;
            r6 = 0;
        }
        f a2 = f.a(fVar, r6, r6, cVar3, 15871);
        Object obj = cVar.f17800k;
        Object obj2 = cVar.f17801l;
        Object obj3 = cVar.m;
        g gVar2 = cVar.f17802o;
        g gVar3 = cVar.f17803p;
        long j10 = cVar.f17805r;
        long j11 = cVar.f17806s;
        long j12 = cVar.f17807t;
        this.f15714A = c2;
        C1136b c1136b = (C1136b) inputFieldStyleMapper.a(a2);
        W9.g gVar4 = new W9.g((Y9.b) inputFieldStateMapper.a(a2), C1136b.a(c1136b, androidx.compose.foundation.layout.b.f(c1136b.f19864a, 16, 12), null, null, null, 32766));
        p pVar = new p((C1138d) textLabelStyleMapper.a(gVar), h.b(gVar));
        C1138d c1138d = (C1138d) textLabelStyleMapper.a(obj);
        C1138d c1138d2 = (C1138d) textLabelStyleMapper.a(obj2);
        C1138d c1138d3 = (C1138d) textLabelStyleMapper.a(obj3);
        p pVar2 = new p((C1138d) textLabelStyleMapper.a(gVar2), h.b(gVar2));
        p pVar3 = new p((C1138d) textLabelStyleMapper.a(gVar3), h.b(gVar3));
        Utils utils = Utils.INSTANCE;
        long m15toComposeColorvNxB06k = utils.m15toComposeColorvNxB06k(j10);
        this.f15715B = new W9.d(c1138d3, c1138d, c1138d2, z5, gVar4, pVar, pVar2, pVar3, qVar, m15toComposeColorvNxB06k, utils.m15toComposeColorvNxB06k(j11), utils.m15toComposeColorvNxB06k(j12));
        this.f15716C = m15toComposeColorvNxB06k;
    }

    public final void a(String query, CountryPickerType countryPickerType) {
        l0 l0Var;
        Object value;
        List list;
        ArrayList arrayList;
        Intrinsics.d(query, "query");
        this.f15715B.f17810p.f17832a.f18689a.setValue(query);
        do {
            l0Var = this.f15718z;
            value = l0Var.getValue();
            boolean G1 = StringsKt.G1(query);
            list = this.f15717y;
            if (!G1) {
                CountryPickerType countryPickerType2 = CountryPickerType.Phone;
                if (countryPickerType == countryPickerType2 && TextUtils.isDigitsOnly(query)) {
                    arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (kotlin.text.p.m1(((Country) obj).getDialingCode(), query, true)) {
                            arrayList.add(obj);
                        }
                    }
                } else if (countryPickerType == countryPickerType2 && kotlin.text.p.m1(query, "+", false)) {
                    arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        String dialingCode = ((Country) obj2).getDialingCode();
                        String substring = query.substring(1);
                        Intrinsics.c(substring, "substring(...)");
                        if (kotlin.text.p.m1(dialingCode, substring, true)) {
                            arrayList.add(obj2);
                        }
                    }
                } else {
                    arrayList = new ArrayList();
                    for (Object obj3 : list) {
                        if (kotlin.text.p.m1(((Country) obj3).displayName(), query, true)) {
                            arrayList.add(obj3);
                        }
                    }
                }
                list = arrayList;
            }
        } while (!l0Var.h(value, list));
    }
}
