package a0;

import B.C0124a;
import android.app.RemoteAction;
import android.content.Context;
import android.os.LocaleList;
import android.text.TextUtils;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import h0.H0;
import h0.InterfaceC3475b0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import k1.C4000a;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import nl.AbstractC4453d;
import nl.C4452c;

/* renamed from: a0.q, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1088q implements InterfaceC1084m {

    /* renamed from: a, reason: collision with root package name */
    public final Aj.k f19574a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f19575b;

    /* renamed from: c, reason: collision with root package name */
    public final EnumC1091t f19576c;

    /* renamed from: d, reason: collision with root package name */
    public final k1.b f19577d;

    /* renamed from: f, reason: collision with root package name */
    public TextClassifier f19579f;

    /* renamed from: e, reason: collision with root package name */
    public final C4452c f19578e = AbstractC4453d.a();

    /* renamed from: g, reason: collision with root package name */
    public final InterfaceC3475b0 f19580g = androidx.compose.runtime.d.j(null);

    /* renamed from: h, reason: collision with root package name */
    public final Object f19581h = new Object();

    public C1088q(Aj.k kVar, Context context, EnumC1091t enumC1091t, k1.b bVar) {
        this.f19574a = kVar;
        this.f19575b = context;
        this.f19576c = enumC1091t;
        this.f19577d = bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0085 A[Catch: all -> 0x00a2, TryCatch #1 {all -> 0x00a2, blocks: (B:24:0x007a, B:26:0x0085, B:28:0x008f, B:32:0x009c, B:36:0x00a4), top: B:23:0x007a }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(a0.C1088q r16, java.lang.CharSequence r17, long r18, android.view.textclassifier.TextClassifier r20, Cj.c r21) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a0.C1088q.a(a0.q, java.lang.CharSequence, long, android.view.textclassifier.TextClassifier, Cj.c):java.lang.Object");
    }

    public final void b(R.a aVar, String str, long j10, C0124a c0124a) {
        C4452c c4452c = this.f19578e;
        TextClassification textClassification = null;
        if (c4452c.tryLock()) {
            C1056J c1056j = (C1056J) ((H0) this.f19580g).getValue();
            TextClassification textClassification2 = (c1056j != null && d1.L.b(j10, c1056j.f19442b) && Intrinsics.areEqual(str, c1056j.f19441a)) ? c1056j.f19443c : null;
            c4452c.c(null);
            textClassification = textClassification2;
        }
        if (textClassification == null) {
            c0124a.invoke(aVar);
            return;
        }
        boolean isEmpty = textClassification.getActions().isEmpty();
        Object obj = this.f19581h;
        if (!isEmpty) {
            aVar.f13067a.g(new S.h(obj, textClassification, 0));
        } else if ((textClassification.getIcon() != null || !TextUtils.isEmpty(textClassification.getLabel())) && (textClassification.getIntent() != null || textClassification.getOnClickListener() != null)) {
            aVar.f13067a.g(new S.h(obj, textClassification, -1));
        }
        c0124a.invoke(aVar);
        List<RemoteAction> actions = textClassification.getActions();
        int size = actions.size();
        for (int i10 = 0; i10 < size; i10++) {
            actions.get(i10);
            if (i10 > 0) {
                aVar.f13067a.g(new S.h(obj, textClassification, i10));
            }
        }
    }

    public final LocaleList c() {
        int collectionSizeOrDefault;
        k1.b bVar = this.f19577d;
        if (bVar == null) {
            return new LocaleList(((C4000a) k1.c.f50310a.j().f50308a.get(0)).f50306a);
        }
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(bVar, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = bVar.f50308a.iterator();
        while (it.hasNext()) {
            arrayList.add(((C4000a) it.next()).f50306a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        return new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length));
    }
}
