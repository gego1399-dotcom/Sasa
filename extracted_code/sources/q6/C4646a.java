package q6;

import com.braze.ui.contentcards.adapters.ContentCardAdapter;
import kotlin.jvm.functions.Function0;

/* renamed from: q6.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4646a implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f54297a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f54298b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ContentCardAdapter f54299c;

    public /* synthetic */ C4646a(int i10, int i11, ContentCardAdapter contentCardAdapter) {
        this.f54297a = i11;
        this.f54298b = i10;
        this.f54299c = contentCardAdapter;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String onItemDismiss$lambda$0;
        String cardAtIndex$lambda$7;
        switch (this.f54297a) {
            case 0:
                onItemDismiss$lambda$0 = ContentCardAdapter.onItemDismiss$lambda$0(this.f54298b, this.f54299c);
                return onItemDismiss$lambda$0;
            default:
                cardAtIndex$lambda$7 = ContentCardAdapter.getCardAtIndex$lambda$7(this.f54298b, this.f54299c);
                return cardAtIndex$lambda$7;
        }
    }
}
