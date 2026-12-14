package Yf;

import Kf.l;
import android.text.TextUtils;
import java.util.Collections;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class c extends a {

    /* renamed from: c, reason: collision with root package name */
    public final HashSet f18833c;

    /* renamed from: d, reason: collision with root package name */
    public final JSONObject f18834d;

    /* renamed from: e, reason: collision with root package name */
    public final long f18835e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f18836f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Ve.a aVar, HashSet hashSet, JSONObject jSONObject, long j10, int i10) {
        super(aVar);
        this.f18836f = i10;
        this.f18833c = new HashSet(hashSet);
        this.f18834d = jSONObject;
        this.f18835e = j10;
    }

    @Override // Yf.a
    /* renamed from: a */
    public final void onPostExecute(String str) {
        Of.c cVar;
        switch (this.f18836f) {
            case 0:
                Of.c cVar2 = Of.c.f11405c;
                if (cVar2 != null) {
                    for (l lVar : Collections.unmodifiableCollection(cVar2.f11406a)) {
                        if (this.f18833c.contains(lVar.f9227h)) {
                            Vf.a aVar = lVar.f9224e;
                            if (this.f18835e >= aVar.f17042f && aVar.f17041e != 3) {
                                aVar.f17041e = 3;
                                Ol.l.h(aVar.f17040d, "setNativeViewHierarchy", str, aVar.f17037a);
                            }
                        }
                    }
                }
                super.onPostExecute(str);
                break;
            default:
                if (!TextUtils.isEmpty(str) && (cVar = Of.c.f11405c) != null) {
                    for (l lVar2 : Collections.unmodifiableCollection(cVar.f11406a)) {
                        if (this.f18833c.contains(lVar2.f9227h)) {
                            Vf.a aVar2 = lVar2.f9224e;
                            if (this.f18835e >= aVar2.f17042f) {
                                aVar2.f17041e = 2;
                                Ol.l.h(aVar2.f17040d, "setNativeViewHierarchy", str, aVar2.f17037a);
                            }
                        }
                    }
                }
                super.onPostExecute(str);
                break;
        }
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        switch (this.f18836f) {
            case 0:
                return this.f18834d.toString();
            default:
                Ve.a aVar = this.f18832b;
                JSONObject jSONObject = (JSONObject) aVar.f17033b;
                JSONObject jSONObject2 = this.f18834d;
                if (Wf.c.f(jSONObject2, jSONObject)) {
                    return null;
                }
                aVar.f17033b = jSONObject2;
                return jSONObject2.toString();
        }
    }

    @Override // Yf.a, android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        switch (this.f18836f) {
            case 0:
                onPostExecute((String) obj);
                break;
            default:
                onPostExecute((String) obj);
                break;
        }
    }
}
