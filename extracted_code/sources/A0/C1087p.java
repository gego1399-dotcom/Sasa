package a0;

import android.os.Build;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import android.view.textclassifier.TextSelection;
import h0.H0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import nl.C4452c;

/* renamed from: a0.p, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1087p extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public C4452c f19567j;

    /* renamed from: k, reason: collision with root package name */
    public C1088q f19568k;

    /* renamed from: l, reason: collision with root package name */
    public CharSequence f19569l;
    public long m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f19570o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ CharSequence f19571p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ long f19572q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C1088q f19573r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1087p(long j10, C1088q c1088q, CharSequence charSequence, Continuation continuation) {
        super(2, continuation);
        this.f19571p = charSequence;
        this.f19572q = j10;
        this.f19573r = c1088q;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        C1087p c1087p = new C1087p(this.f19572q, this.f19573r, this.f19571p, continuation);
        c1087p.f19570o = obj;
        return c1087p;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C1087p) create((TextClassifier) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        long j10;
        C4452c c4452c;
        C1088q c1088q;
        CharSequence charSequence;
        TextSelection textSelection;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.n;
        if (i10 == 0) {
            ResultKt.a(obj);
            TextClassifier textClassifier = (TextClassifier) this.f19570o;
            long j11 = this.f19572q;
            int f6 = d1.L.f(j11);
            int e10 = d1.L.e(j11);
            CharSequence charSequence2 = this.f19571p;
            TextSelection.Request.Builder builder = new TextSelection.Request.Builder(charSequence2, f6, e10);
            C1088q c1088q2 = this.f19573r;
            TextSelection.Request.Builder defaultLocales = builder.setDefaultLocales(c1088q2.c());
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 31) {
                defaultLocales.setIncludeTextClassification(true);
            }
            TextSelection suggestSelection = textClassifier.suggestSelection(defaultLocales.build());
            long b7 = d1.D.b(suggestSelection.getSelectionStartIndex(), suggestSelection.getSelectionEndIndex());
            if (i11 < 31 || suggestSelection.getTextClassification() == null) {
                this.m = b7;
                this.n = 2;
                if (C1088q.a(this.f19573r, this.f19571p, b7, textClassifier, this) != coroutine_suspended) {
                    j10 = b7;
                }
            } else {
                c4452c = c1088q2.f19578e;
                this.f19570o = suggestSelection;
                this.f19567j = c4452c;
                this.f19568k = c1088q2;
                this.f19569l = charSequence2;
                this.m = b7;
                this.n = 1;
                if (c4452c.a(this) != coroutine_suspended) {
                    c1088q = c1088q2;
                    charSequence = charSequence2;
                    textSelection = suggestSelection;
                    j10 = b7;
                    TextClassification textClassification = textSelection.getTextClassification();
                    Intrinsics.checkNotNull(textClassification);
                    ((H0) c1088q.f19580g).setValue(new C1056J(charSequence, j10, textClassification));
                    Unit unit = Unit.INSTANCE;
                }
            }
            return coroutine_suspended;
        }
        if (i10 == 1) {
            j10 = this.m;
            charSequence = this.f19569l;
            c1088q = this.f19568k;
            c4452c = this.f19567j;
            textSelection = (TextSelection) this.f19570o;
            ResultKt.a(obj);
            try {
                TextClassification textClassification2 = textSelection.getTextClassification();
                Intrinsics.checkNotNull(textClassification2);
                ((H0) c1088q.f19580g).setValue(new C1056J(charSequence, j10, textClassification2));
                Unit unit2 = Unit.INSTANCE;
            } finally {
                c4452c.c(null);
            }
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = this.m;
            ResultKt.a(obj);
        }
        return new d1.L(j10);
    }
}
