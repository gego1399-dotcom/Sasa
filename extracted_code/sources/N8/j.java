package n8;

import com.checkout.components.card.CardComponent;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class j implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52217a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f52218b;

    public /* synthetic */ j(k kVar, int i10) {
        this.f52217a = i10;
        this.f52218b = kVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f52217a) {
            case 0:
                CardComponent b7 = this.f52218b.b();
                if (b7 != null) {
                    return b7.getCurrentCardMetadata();
                }
                return null;
            case 1:
                CardComponent b8 = this.f52218b.b();
                return Boolean.valueOf(b8 != null ? b8.isTokenizationInProgress() : false);
            default:
                CardComponent b10 = this.f52218b.b();
                if (b10 != null) {
                    return b10.getCurrentCardMetadata();
                }
                return null;
        }
    }
}
