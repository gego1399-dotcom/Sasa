package u0;

import a1.s;
import android.graphics.Rect;
import android.view.autofill.AutofillId;
import androidx.compose.ui.platform.AndroidComposeView;
import b1.C1427a;
import mi.AbstractC4307q;
import o2.C4479d;
import y.C5243A;

/* loaded from: classes3.dex */
public final class c extends h {

    /* renamed from: a, reason: collision with root package name */
    public final C4479d f55285a;

    /* renamed from: b, reason: collision with root package name */
    public final s f55286b;

    /* renamed from: c, reason: collision with root package name */
    public final AndroidComposeView f55287c;

    /* renamed from: d, reason: collision with root package name */
    public final C1427a f55288d;

    /* renamed from: e, reason: collision with root package name */
    public final String f55289e;

    /* renamed from: f, reason: collision with root package name */
    public final Rect f55290f = new Rect();

    /* renamed from: g, reason: collision with root package name */
    public final AutofillId f55291g;

    /* renamed from: h, reason: collision with root package name */
    public final C5243A f55292h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f55293i;

    public c(C4479d c4479d, s sVar, AndroidComposeView androidComposeView, C1427a c1427a, String str) {
        this.f55285a = c4479d;
        this.f55286b = sVar;
        this.f55287c = androidComposeView;
        this.f55288d = c1427a;
        this.f55289e = str;
        androidComposeView.setImportantForAutofill(1);
        AutofillId autofillId = androidComposeView.getAutofillId();
        if (autofillId == null) {
            throw AbstractC4307q.j("Required value was null.");
        }
        this.f55291g = autofillId;
        this.f55292h = new C5243A();
    }
}
