package io.flutter.plugin.editing;

import android.view.textservice.SentenceSuggestionsInfo;
import android.view.textservice.SpellCheckerSession;
import android.view.textservice.SuggestionsInfo;
import android.view.textservice.TextInfo;
import android.view.textservice.TextServicesManager;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

/* loaded from: classes.dex */
public final class h implements SpellCheckerSession.SpellCheckerSessionListener {

    /* renamed from: a, reason: collision with root package name */
    public final C3.c f47377a;

    /* renamed from: b, reason: collision with root package name */
    public final TextServicesManager f47378b;

    /* renamed from: c, reason: collision with root package name */
    public SpellCheckerSession f47379c;

    /* renamed from: d, reason: collision with root package name */
    public io.flutter.plugin.common.a f47380d;

    public h(TextServicesManager textServicesManager, C3.c cVar) {
        this.f47378b = textServicesManager;
        this.f47377a = cVar;
        cVar.f2418a = this;
    }

    public final void a(String str, String str2, io.flutter.plugin.common.a aVar) {
        if (this.f47380d != null) {
            aVar.error(UiComponentContainer.RESULT_ERROR, "Previous spell check request still pending.", null);
            return;
        }
        this.f47380d = aVar;
        Locale a2 = Th.a.a(str);
        if (this.f47379c == null) {
            this.f47379c = this.f47378b.newSpellCheckerSession(null, a2, this, true);
        }
        this.f47379c.getSentenceSuggestions(new TextInfo[]{new TextInfo(str2)}, 5);
    }

    @Override // android.view.textservice.SpellCheckerSession.SpellCheckerSessionListener
    public final void onGetSentenceSuggestions(SentenceSuggestionsInfo[] sentenceSuggestionsInfoArr) {
        if (sentenceSuggestionsInfoArr.length == 0) {
            this.f47380d.success(new ArrayList());
            this.f47380d = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        SentenceSuggestionsInfo sentenceSuggestionsInfo = sentenceSuggestionsInfoArr[0];
        if (sentenceSuggestionsInfo == null) {
            this.f47380d.success(new ArrayList());
            this.f47380d = null;
            return;
        }
        for (int i10 = 0; i10 < sentenceSuggestionsInfo.getSuggestionsCount(); i10++) {
            SuggestionsInfo suggestionsInfoAt = sentenceSuggestionsInfo.getSuggestionsInfoAt(i10);
            int suggestionsCount = suggestionsInfoAt.getSuggestionsCount();
            if (suggestionsCount > 0) {
                HashMap hashMap = new HashMap();
                int offsetAt = sentenceSuggestionsInfo.getOffsetAt(i10);
                int lengthAt = sentenceSuggestionsInfo.getLengthAt(i10) + offsetAt;
                hashMap.put("startIndex", Integer.valueOf(offsetAt));
                hashMap.put("endIndex", Integer.valueOf(lengthAt));
                ArrayList arrayList2 = new ArrayList();
                boolean z5 = false;
                for (int i11 = 0; i11 < suggestionsCount; i11++) {
                    String suggestionAt = suggestionsInfoAt.getSuggestionAt(i11);
                    if (!suggestionAt.isEmpty()) {
                        arrayList2.add(suggestionAt);
                        z5 = true;
                    }
                }
                if (z5) {
                    hashMap.put("suggestions", arrayList2);
                    arrayList.add(hashMap);
                }
            }
        }
        this.f47380d.success(arrayList);
        this.f47380d = null;
    }

    @Override // android.view.textservice.SpellCheckerSession.SpellCheckerSessionListener
    public final void onGetSuggestions(SuggestionsInfo[] suggestionsInfoArr) {
    }
}
