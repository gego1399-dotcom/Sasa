package O5;

import com.braze.models.cards.Card;
import com.braze.ui.contentcards.adapters.ContentCardAdapter;
import com.braze.ui.widget.BaseCardView;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class a implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11169a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Card f11170b;

    public /* synthetic */ a(Card card, int i10) {
        this.f11169a = i10;
        this.f11170b = card;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String logClick$lambda$10;
        String logClick$lambda$11;
        String logClick$lambda$12;
        String logImpression$lambda$4;
        String logImpression$lambda$6;
        String logImpression$lambda$8;
        String logImpression$lambda$82;
        String logImpression$lambda$9;
        String handleCardClick$lambda$0;
        String handleCardClick$lambda$1;
        String handleCardClick$lambda$2;
        String handleCardClick$lambda$3;
        String handleCardClick$lambda$4;
        switch (this.f11169a) {
            case 0:
                logClick$lambda$10 = Card.logClick$lambda$10(this.f11170b);
                return logClick$lambda$10;
            case 1:
                logClick$lambda$11 = Card.logClick$lambda$11(this.f11170b);
                return logClick$lambda$11;
            case 2:
                logClick$lambda$12 = Card.logClick$lambda$12(this.f11170b);
                return logClick$lambda$12;
            case 3:
                logImpression$lambda$4 = Card.logImpression$lambda$4(this.f11170b);
                return logImpression$lambda$4;
            case 4:
                logImpression$lambda$6 = Card.logImpression$lambda$6(this.f11170b);
                return logImpression$lambda$6;
            case 5:
                logImpression$lambda$8 = Card.logImpression$lambda$8(this.f11170b);
                return logImpression$lambda$8;
            case 6:
                logImpression$lambda$82 = ContentCardAdapter.logImpression$lambda$8(this.f11170b);
                return logImpression$lambda$82;
            case 7:
                logImpression$lambda$9 = ContentCardAdapter.logImpression$lambda$9(this.f11170b);
                return logImpression$lambda$9;
            case 8:
                handleCardClick$lambda$0 = BaseCardView.handleCardClick$lambda$0(this.f11170b);
                return handleCardClick$lambda$0;
            case 9:
                handleCardClick$lambda$1 = BaseCardView.handleCardClick$lambda$1(this.f11170b);
                return handleCardClick$lambda$1;
            case 10:
                handleCardClick$lambda$2 = BaseCardView.handleCardClick$lambda$2(this.f11170b);
                return handleCardClick$lambda$2;
            case 11:
                handleCardClick$lambda$3 = BaseCardView.handleCardClick$lambda$3(this.f11170b);
                return handleCardClick$lambda$3;
            default:
                handleCardClick$lambda$4 = BaseCardView.handleCardClick$lambda$4(this.f11170b);
                return handleCardClick$lambda$4;
        }
    }
}
