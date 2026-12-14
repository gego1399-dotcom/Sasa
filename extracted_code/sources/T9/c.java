package T9;

import D.C0230c;
import Kj.n;
import Ol.l;
import W9.m;
import android.content.Context;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.checkout.components.interfaces.model.contact.Country;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.paymentmethods.core.savedcard.model.SavedCardRowItem;
import com.checkout.components.ui.model.CountryPickerType;
import h0.C3474b;
import h0.InterfaceC3500o;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import n8.f;
import p0.C4557b;
import q1.t;

/* loaded from: classes3.dex */
public final /* synthetic */ class c implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15704a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15705b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15706c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f15707d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f15708e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f15709f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f15710g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f15711h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f15712i;

    public /* synthetic */ c(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, int i10, int i11) {
        this.f15704a = i11;
        this.f15710g = obj;
        this.f15705b = obj2;
        this.f15706c = obj3;
        this.f15708e = obj4;
        this.f15707d = obj5;
        this.f15711h = obj6;
        this.f15712i = obj7;
        this.f15709f = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f15704a) {
            case 0:
                ((Integer) obj2).intValue();
                l.a((Country) this.f15710g, (List) this.f15705b, (Function1) this.f15706c, (Function1) this.f15708e, (Function0) this.f15707d, (CountryPickerType) this.f15711h, (W9.d) this.f15712i, (InterfaceC3500o) obj, C3474b.t(this.f15709f | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                im.c.b(this.f15710g, (List) this.f15705b, (Function1) this.f15706c, (Function0) this.f15707d, (Function1) this.f15708e, (m) this.f15711h, (C4557b) this.f15712i, (InterfaceC3500o) obj, C3474b.t(this.f15709f | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                io.sentry.config.a.p((SnapshotStateList) this.f15710g, (p8.c) this.f15705b, (f) this.f15706c, (Context) this.f15708e, (t) this.f15707d, (Map) this.f15711h, (C0230c) this.f15712i, (InterfaceC3500o) obj, C3474b.t(this.f15709f | 1));
                break;
            default:
                ((Integer) obj2).intValue();
                im.c.e((SavedCardRowItem) this.f15710g, (String) this.f15705b, (DesignTokens) this.f15706c, (String) this.f15708e, (n) this.f15707d, (Function2) this.f15711h, (Function2) this.f15712i, (InterfaceC3500o) obj, C3474b.t(this.f15709f | 1));
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ c(Object obj, List list, Function1 function1, Function0 function0, Function1 function12, m mVar, C4557b c4557b, int i10) {
        this.f15704a = 1;
        this.f15710g = obj;
        this.f15705b = list;
        this.f15706c = function1;
        this.f15707d = function0;
        this.f15708e = function12;
        this.f15711h = mVar;
        this.f15712i = c4557b;
        this.f15709f = i10;
    }
}
