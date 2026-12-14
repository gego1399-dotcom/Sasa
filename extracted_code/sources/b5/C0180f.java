package B5;

import com.braze.Braze;
import com.braze.enums.CardKey;
import com.braze.managers.c1;
import com.braze.storage.w2;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* renamed from: B5.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0180f implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1563a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JSONObject f1564b;

    public /* synthetic */ C0180f(JSONObject jSONObject, int i10) {
        this.f1563a = i10;
        this.f1564b = jSONObject;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String deserializeContentCard$lambda$146;
        String cardTypeFromJson$lambda$0;
        switch (this.f1563a) {
            case 0:
                deserializeContentCard$lambda$146 = Braze.deserializeContentCard$lambda$146(this.f1564b);
                return deserializeContentCard$lambda$146;
            case 1:
                return com.braze.communication.dust.i.a(this.f1564b);
            case 2:
                cardTypeFromJson$lambda$0 = CardKey.Companion.getCardTypeFromJson$lambda$0(this.f1564b);
                return cardTypeFromJson$lambda$0;
            case 3:
                return c1.a(this.f1564b);
            case 4:
                return com.braze.models.a.b(this.f1564b);
            case 5:
                return com.braze.models.dust.e.b(this.f1564b);
            case 6:
                return com.braze.storage.p.b(this.f1564b);
            case 7:
                return com.braze.storage.p.c(this.f1564b);
            case 8:
                return com.braze.storage.p.d(this.f1564b);
            case 9:
                return com.braze.storage.p.e(this.f1564b);
            case 10:
                return w2.a("ab_install_attribution", this.f1564b);
            case 11:
                return com.braze.support.m.b(this.f1564b);
            case 12:
                return com.braze.support.n.b(this.f1564b);
            case 13:
                return com.braze.support.n.a(this.f1564b);
            case 14:
                return com.braze.support.r.a(this.f1564b);
            case 15:
                return com.braze.support.r.b(this.f1564b);
            case 16:
                return com.braze.support.r.c(this.f1564b);
            case 17:
                return com.braze.triggers.actions.c.a(this.f1564b);
            case 18:
                return com.braze.triggers.actions.f.a(this.f1564b);
            default:
                return com.braze.triggers.utils.c.b(this.f1564b);
        }
    }
}
